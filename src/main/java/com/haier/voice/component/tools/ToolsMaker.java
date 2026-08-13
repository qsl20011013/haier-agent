package com.haier.voice.component.tools;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.haier.voice.Enum.*;
import com.haier.voice.bean.*;
import com.haier.voice.bean.dto.VideoInfoDto;
import com.haier.voice.bean.dto.WisdomResDto;
import com.haier.voice.bean.entity.*;
import com.haier.voice.cache.DataCache;
import com.haier.voice.component.CoreComponent;
import com.haier.voice.component.PromptMaker;
import com.haier.voice.component.utils.StreamPushMaker;
import com.haier.voice.component.utils.GetWasherInfoMaker;
import com.haier.voice.constants.WasherAgentConstant;
import com.haier.voice.ogm.model.IncludeRelationship;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/**
 * 所有的工具
 * Created by 21033494 on 2025/9/28
 */
@Slf4j
@Component
public class ToolsMaker {
    @Autowired
    private CoreComponent coreComponent;

    @Autowired
    private PromptMaker promptMaker;

    @Autowired
    private GetWasherInfoMaker getWasherInfoMaker;

    @Autowired
    private StreamPushMaker streamPushMaker;

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private Executor taskExecutor;

    /**
     * 搜索知识库
     * @param question 大模型解析的用户问题
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:31
     */
    public String search(String question, WasherAgentParam washerAgentParam) {
        return WasherAgentConstant.RAG_PREFIX + "\n" +
                coreComponent.search(question, washerAgentParam) + "\n" +
                WasherAgentConstant.RAG_SUFFIX;
    }

    /**
     * 查询设备属性
     * @param question 大模型解析的用户问题
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:16
     */
    public String queryDeviceInfo(String question, WasherAgentParam washerAgentParam) {
        // 组合成最终结果
        return WasherAgentConstant.RAG_PREFIX + "\n" +
                coreComponent.getDeviceInfo(washerAgentParam) + "\n" +
                // 知识库的检索内容
                coreComponent.search(question, washerAgentParam) + "\n" +
                WasherAgentConstant.RAG_SUFFIX;
    }

    /**
     * 查询设备状态
     * @param question 大模型解析的用户问题
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:15
     */
    public String queryStatus(String question, WasherAgentParam washerAgentParam) {
        // 检索相关信息
        return WasherAgentConstant.RAG_PREFIX + "\n" +
                coreComponent.getStatus(washerAgentParam) + "\n" +
                // 知识库的检索内容
                coreComponent.search(question, washerAgentParam) + "\n" +
                WasherAgentConstant.RAG_SUFFIX;
    }

    public String recommend(String question, boolean showLabel, List<String> labelList, List<String> washTypeList, List<String> paramList, WasherAgentParam washerAgentParam) {
        StringBuilder recommendRes = new StringBuilder();
        recommendRes.append(WasherAgentConstant.RAG_PREFIX).append("\n");
        // 下发标签
        if (showLabel) {
            streamPushMaker.pushLabels(washerAgentParam, labelList);
        }
        // 根据洗护类型查询程序
        String typeId = washerAgentParam.getTypeId();
        DeviceTypeEnum deviceTypeEnum = DataCache.allDeviceInfoMap.get(typeId).getType();
        List<IncludeRelationship> includeList = coreComponent.getPrograms(washTypeList, washerAgentParam);
        // 如果没查到程序，去查询知识库，做rag
        if (CollectionUtils.isEmpty(includeList)) {
            return search(question, washerAgentParam);
        }
        // 并行推荐视频
        CompletableFuture<VideoInfoDto> recommendVideoFuture = null;
        if (showLabel) {
            recommendVideoFuture = CompletableFuture.supplyAsync(() -> {
                // 将判断逻辑也放在异步任务里，保证线程安全
                return recommendVideo(question, washerAgentParam);
            }, taskExecutor);
        }
        // 组装提示词
        BeanOutputConverter<Recommend> outputConverter = new BeanOutputConverter<>(Recommend.class);
        String systemText = promptMaker.systemPromptHandler(PromptEnum.C00001.getCode(), washerAgentParam);
        String userText = promptMaker.userPromptHandler(includeList, paramList, PromptEnum.C00002.getCode(), question, outputConverter.getFormat(), washerAgentParam);
//        log.info("程序推荐 {}", userText);
        // 请求大模型，并解析大模型结果
        long startT = System.currentTimeMillis();
        String llmRes = chatClient.prompt()
                .options(OpenAiChatOptions.builder()
                        .temperature(0.1).build())
                .system(systemText)
                .user(userText)
                .call()
                .content();
        Recommend recommend = outputConverter.convert(llmRes);
        log.info("程序推荐耗时：{}ms", System.currentTimeMillis() - startT);
        log.info("程序推荐结果：{}", recommend);
        // 并行执行污渍预处理
        CompletableFuture<String> preprocessFuture = CompletableFuture.supplyAsync(() -> {
            // 将判断逻辑也放在异步任务里，保证线程安全
            if (StrUtil.isNotBlank(recommend.getStain())) {
                // 这个耗时的操作会在新线程里执行
                return stainPreprocess(question, recommend.getStain(), washerAgentParam);
            }
            return ""; // 如果不符合条件，返回空字符串
        }, taskExecutor);
        // 整理成智慧洗的请求参数，并请求智慧洗
        if (CollectionUtils.isEmpty(recommend.getRecommendProgramList())) {
//            recommendRes.put(WasherAgentConstant.RES_THINK, recommend.getThought());
            recommendRes.append(recommend.getThought()).append("\n");
            return recommendRes.toString();
        }
        // 筛选推荐结果，每个桶位置只能推荐一个程序
        List<ProgramRes> selectPrograms = new ArrayList<>();
        for (ProgramRes program : recommend.getRecommendProgramList()) {
            if (program.getProgramNumber() == null || program.getProgramNumber() == -1) {
                continue;
            }
            IncludeRelationship includeRelationship = includeList.get(program.getProgramNumber());
            boolean isSelected = false;
            for (ProgramRes selectProgram : selectPrograms) {
                IncludeRelationship selectInclude = includeList.get(selectProgram.getProgramNumber());
                if (StrUtil.equals(selectInclude.getUnitIndex(), includeRelationship.getUnitIndex())) {
                    isSelected = true;
                    break;
                }
            }
            if (!isSelected) {
                selectPrograms.add(program);
            }
        }
        NlpParam nlpParam = new NlpParam();
        nlpParam.setAppVersion(washerAgentParam.getAppVersion());
        nlpParam.setUserQuery(question);
        ClothesParam clothes = new ClothesParam();
        clothes.setWashOrDry(WashTypeEnum.WASH.getCode());
        nlpParam.setClothesParameters(List.of(clothes));
        int intentionCount = 0;
        if (StrUtil.isNotBlank(recommend.getStain())) {
            intentionCount += 1;
        }
        for (ProgramRes recommendProgram : selectPrograms) {
            if (recommendProgram.getProgramNumber() != null && recommendProgram.getProgramNumber() != -1) {
                intentionCount += 1;
            }
            if (recommendProgram.isNeedResn() && recommendProgram.getResnTime() != null) {
                intentionCount += 1;
            }
            if (recommendProgram.isNeedAdjustParam()) {
                intentionCount += 1;
            }
        }
        WisdomIntentionEnum wisdomIntentionEnum;
        if (intentionCount == 0) {
            // 没有推荐程序
            return recommendRes.toString();
        } else if (intentionCount > 1) {
            wisdomIntentionEnum = WisdomIntentionEnum.MULTI_PURPOSE;
        } else {
            wisdomIntentionEnum = WisdomIntentionEnum.SET_CLOTHES;
        }
        List<IntentionParam> intentionParamList = new ArrayList<>();
        // 如果设备处于关机状态，需要增加开机意图
        StatusValueEnum statusValueEnum = washerAgentParam.getParseDevStatus().getPowerOnOff();
        if (statusValueEnum == StatusValueEnum.CLOSE) {
            wisdomIntentionEnum = WisdomIntentionEnum.MULTI_PURPOSE;
            IntentionParam intentionParam = getIntentionParam(
                    WisdomIntentionEnum.OPEN_DEVICE.getCode(),
                    null,
                    new ClothesParam(),
                    null
            );
            intentionParamList.add(intentionParam);
        }
        nlpParam.setIntention(wisdomIntentionEnum.getCode());
        for (ProgramRes recommendProgram : selectPrograms) {
            IncludeRelationship includeRelationship = includeList.get(recommendProgram.getProgramNumber());
            UnitIndexEnum unitIndexEnum = UnitIndexEnum.acquireEnumByValue(includeRelationship.getUnitIndex(), deviceTypeEnum);
            assert unitIndexEnum != null;
            WashTypeEnum washTypeEnum = WashTypeEnum.getWashTypeEnum(includeRelationship.getWashType());
            assert washTypeEnum != null;
            if (wisdomIntentionEnum == WisdomIntentionEnum.MULTI_PURPOSE) {
                // 设置程序
                ClothesParam clothesParam = new ClothesParam();
                BeanUtil.copyProperties(recommendProgram, clothesParam);
                clothesParam.setAlias(includeRelationship.getProgramName());
                clothesParam.setWashOrDry(washTypeEnum.getCode());
                if (StrUtil.isNotBlank(recommendProgram.getDirtyDegree())) {
                    clothesParam.setDirtyDegree(recommendProgram.getDirtyDegree());
                }
                IntentionParam intentionParam = getIntentionParam(
                        WisdomIntentionEnum.SET_CLOTHES.getCode(),
                        unitIndexEnum,
                        clothesParam,
                        null);
                intentionParamList.add(intentionParam);
                // 预约
                if (recommendProgram.isNeedResn() && recommendProgram.getResnTime() != null) {
                    WashingParam washingParam = new WashingParam();
                    ResnTimeParam resnTimeParam = new ResnTimeParam();
                    BeanUtil.copyProperties(recommendProgram.getResnTime(), resnTimeParam);
                    resnTimeParam.setStartOrEnd(recommendProgram.getResnTime().getStartOrEnd());
                    if (resnTimeParam.getStartOrEnd() == 1) {
                        resnTimeParam.setTimemark("after");
                    } else {
                        resnTimeParam.setTimemark("front");
                    }
                    washingParam.setWashTimeLimit(JSONUtil.toJsonStr(resnTimeParam));
                    ClothesParam clothesParam1 = new ClothesParam();
                    clothesParam1.setWashOrDry(washTypeEnum.getCode());
                    IntentionParam intentionParam1 = getIntentionParam(
                            WisdomIntentionEnum.ADJUST_PARAM.getCode(),
                            unitIndexEnum,
                            clothesParam1,
                            washingParam
                    );
                    intentionParam1.setIfOnlyAdjustingParam("1");
                    intentionParamList.add(intentionParam1);
                }
                // 调整参数
                if (recommendProgram.isNeedAdjustParam()) {
                    List<WashingParam> washingParamList = new ArrayList<>();
                    AdditionSwitchEnum additionSwitchEnum = adjustParam(includeRelationship, question, washerAgentParam, washingParamList);
                    if (additionSwitchEnum != null) {
                        ClothesParam clothesParam1 = new ClothesParam();
                        clothesParam1.setWashOrDry(washTypeEnum.getCode());
                        WashingParam washingParam = null;
                        if (additionSwitchEnum == AdditionSwitchEnum.SPECIAL_STAINS) {
                            washingParam = new WashingParam();
                            String stain = StrUtil.isNotBlank(recommend.getStain()) ? recommend.getStain() : WasherAgentConstant.DEFAULT_PARAM;
                            washingParam.setStain(stain);
                        }
                        IntentionParam intentionParam1 = getIntentionParam(
                                additionSwitchEnum.getWisdomIntentionEnum().getCode(),
                                unitIndexEnum,
                                clothesParam1,
                                washingParam
                        );
                        intentionParamList.add(intentionParam1);
                    }
                    if (!CollectionUtils.isEmpty(washingParamList)) {
                        for (WashingParam washingParam : washingParamList) {
                            ClothesParam clothesParam1 = new ClothesParam();
                            clothesParam1.setWashOrDry(washTypeEnum.getCode());
                            IntentionParam intentionParam1 = getIntentionParam(
                                    WisdomIntentionEnum.ADJUST_PARAM.getCode(),
                                    unitIndexEnum,
                                    clothesParam1,
                                    washingParam);
                            intentionParamList.add(intentionParam1);
                        }
                    }
                }
            } else {
                nlpParam.setUnitIndex(unitIndexEnum.getValue());
                ClothesParam clothesParam = new ClothesParam();
                BeanUtil.copyProperties(recommendProgram, clothesParam);
                clothesParam.setAlias(includeRelationship.getProgramName());
                clothesParam.setWashOrDry(washTypeEnum.getCode());
                nlpParam.setClothesParameters(List.of(clothesParam));
                nlpParam.setWashingParameters(new WashingParam());
            }
        }
        nlpParam.setIntentionParams(intentionParamList);
        WisdomParam wisdomParam = new WisdomParam();
        BeanUtil.copyProperties(washerAgentParam, wisdomParam);
        wisdomParam.setDevFault(washerAgentParam.getAlarm());
        wisdomParam.setMac(washerAgentParam.getDeviceId());
        wisdomParam.setReqFrom("3");
        wisdomParam.setNlpParam(nlpParam);
        log.info("智慧洗入参：{}", JSONUtil.toJsonStr(wisdomParam));
        WisdomResDto wisdomResDto = getWasherInfoMaker.getCommand(washerAgentParam, wisdomParam);
        log.info("智慧洗结果：{}", JSONUtil.toJsonStr(wisdomResDto));
        // 获取视频推荐结果
        List<Integer> videoIdList = new ArrayList<>();
        if (showLabel) {
            try {
                VideoInfoDto videoInfoDto = recommendVideoFuture.get();
                if (videoInfoDto != null) {
                    videoIdList = videoInfoDto.getVideoIdList();
                    recommendRes.append(WasherAgentConstant.RES_VIDEO_PREFIX).append(videoInfoDto.getTitle()).append("\n");
                }
            } catch (ExecutionException | InterruptedException e) {
                // 异常处理：如果异步任务执行失败，可以在这里处理
                Thread.currentThread().interrupt(); // 恢复中断状态
                log.error("推荐视频出现错误", e);
            }
        }
        // 下发指令
        streamPushMaker.pushCommand(washerAgentParam, wisdomResDto, videoIdList);
        // 智慧洗回复话术
        recommendRes.append(WasherAgentConstant.RES_WISDOM_PREFIX).append(wisdomResDto.getRespInfo());
        try {
            String preprocess = preprocessFuture.get();
            if (StrUtil.isNotBlank(preprocess)) {
                recommendRes.append(preprocess).append("\n");
            }
        } catch (ExecutionException | InterruptedException e) {
            // 异常处理：如果异步任务执行失败，可以在这里处理
            Thread.currentThread().interrupt(); // 恢复中断状态
            log.error("获取污渍预处理出现错误", e);
        }
        if (StrUtil.equals(wisdomResDto.getSendCommandNow(), "1")) {
            recommendRes.append(WasherAgentConstant.RES_GUIDE_SUFFIX);
        }
        return recommendRes.toString();
    }

    /**
     * 问答的程序推荐
     * @param question 大模型解析的用户问题
     * @param labelList 大模型标签列表
     * @param washTypeList 洗护类型
     * @param paramList 参数列表
     * @param washerAgentParam 系统入参
     * @return
     */
    public String recommendFaq(String question, boolean showLabel, List<String> labelList, List<String> washTypeList, List<String> paramList, WasherAgentParam washerAgentParam) {
        String recommendRes = "";
        // 下发标签
        if (showLabel) {
            streamPushMaker.pushLabels(washerAgentParam, labelList);
        }
        // 获取程序
        List<IncludeRelationship> includeList = coreComponent.getPrograms(washTypeList, washerAgentParam);
        // 如果没查到程序，直接返回
        if (CollectionUtils.isEmpty(includeList)) {
            return "";
        }
        // 并行推荐视频
        CompletableFuture<String> recommendVideoFuture = null;
        if (showLabel) {
            recommendVideoFuture = CompletableFuture.supplyAsync(() -> {
                // 将判断逻辑也放在异步任务里，保证线程安全
                VideoInfoDto videoInfoDto = recommendVideo(question, washerAgentParam);
                if (videoInfoDto != null) {
                    List<Integer> videoIdList = videoInfoDto.getVideoIdList();
                    // 下发指令
                    streamPushMaker.pushCommand(washerAgentParam, null, videoIdList);
                    return videoInfoDto.getTitle();
                }
                return "";
            }, taskExecutor);
        }
        // 组装提示词
//        BeanOutputConverter<RecommendFaq> outputConverter = new BeanOutputConverter<>(RecommendFaq.class);
//        String systemText = promptMaker.systemPromptHandler(PromptEnum.C00003.getCode(), washerAgentParam);
//        String userText = promptMaker.userPromptHandler(includeList, paramList, PromptEnum.C00004.getCode(), question, outputConverter.getFormat(), washerAgentParam);
        String userText = promptMaker.userPromptHandler(includeList, paramList, PromptEnum.C00004.getCode(), question, "", washerAgentParam);
        recommendRes = recommendRes + WasherAgentConstant.RAG_PREFIX  + "\n" + userText;
        // 获取视频推荐结果
        if (showLabel) {
            try {
                String videoTitle = recommendVideoFuture.get();
                if (StrUtil.isNotBlank(videoTitle)) {
                    recommendRes = recommendRes + "\n" + WasherAgentConstant.RES_VIDEO_PREFIX + videoTitle;
                }
            } catch (ExecutionException | InterruptedException e) {
                // 异常处理：如果异步任务执行失败，可以在这里处理
                Thread.currentThread().interrupt(); // 恢复中断状态
                log.error("推荐视频出现错误", e);
            }
        }
        recommendRes = recommendRes + WasherAgentConstant.RAG_SUFFIX;
        return recommendRes;
    }

    /**
     * 调整参数和附加功能
     * @param includeRelationship
     * @param question
     * @param washerAgentParam
     * @param washingParamList
     * @return com.haier.voice.Enum.AdditionSwitchEnum
     * @author 21033494
     * @date 2025/12/10 14:19
     */
    public AdditionSwitchEnum adjustParam(IncludeRelationship includeRelationship, String question, WasherAgentParam washerAgentParam, List<WashingParam> washingParamList) {
        AdditionSwitchEnum additionSwitchEnum = null;
        // 组装提示词
        BeanOutputConverter<AdjustSwitchOrParam> outputConverter = new BeanOutputConverter<>(AdjustSwitchOrParam.class);
        String systemText = promptMaker.systemPromptHandler(PromptEnum.C00005.getCode(), washerAgentParam);
        String userText = promptMaker.userPromptHandler(List.of(includeRelationship), null, PromptEnum.C00006.getCode(), question, outputConverter.getFormat(), washerAgentParam);
//        log.info("调整参数 {}", userText);
        // 请求大模型，并解析大模型结果
        long startT = System.currentTimeMillis();
        AdjustSwitchOrParam adjustSwitchOrParam = chatClient.prompt()
                .options(OpenAiChatOptions.builder()
                        .temperature(0.1).build())
                .system(systemText)
                .user(userText)
                .call()
                .entity(AdjustSwitchOrParam.class);
        log.info("调整参数耗时：{}ms", System.currentTimeMillis() - startT);
        log.info("调整参数结果：{}", adjustSwitchOrParam);
        // 是否调节了附加功能
        if (adjustSwitchOrParam.isHaveSuitableSwitch()) {
            additionSwitchEnum = AdditionSwitchEnum.getAdditionSwitchByNumber(String.valueOf(adjustSwitchOrParam.getSwitchNumber()));
        } else {
            // 筛选推荐的参数
            if (!CollectionUtils.isEmpty(adjustSwitchOrParam.getAdjustParams())) {
                for (AdjustParam adjustParam : adjustSwitchOrParam.getAdjustParams()) {
                    ParamEnum paramEnum = ParamEnum.acquireParamEnum(adjustParam.getParamCode());
                    if (paramEnum != null) {
                        WashingParam washingParam = new WashingParam();
                        switch (paramEnum) {
                            case RINSE_TIMES:
                                washingParam.setRinseTimes(adjustParam.getParamValue());
                                break;
                            case SPIN_SPEED:
                                washingParam.setSpinSpeed(adjustParam.getParamValue());
                                break;
                            case WASH_TEMP:
                                washingParam.setWashTemp(adjustParam.getParamValue());
                                break;
                            case DRYER_TEMP_LEVEL:
                                washingParam.setTempLevel(adjustParam.getParamValue());
                                break;
                            case DRYER_LEVEL:
                                washingParam.setDryLevel(adjustParam.getParamValue());
                                break;
                            case DRYER_TIME:
                                washingParam.setDryTime(adjustParam.getParamValue());
                                break;
                            case MAIN_WASH_TIME:
                                String mainWashTime = "";
                                if (StrUtil.isNumeric(adjustParam.getParamValue())) {
                                    int paramValue = Integer.parseInt(adjustParam.getParamValue());
                                    int defaultValue = includeRelationship.getMainWashTimeDefault();
                                    if (paramValue > defaultValue) {
                                        mainWashTime += String.format("more,{\"minute\":\"%s\"}", paramValue - defaultValue);
                                    } else if (paramValue < defaultValue) {
                                        mainWashTime += String.format("less,{\"minute\":\"%s\"}", defaultValue - paramValue);
                                    }
                                    washingParam.setWashTime(mainWashTime);
                                }
                                break;
                            case WATER_LEVEL:
                                washingParam.setWaterLevel(adjustParam.getParamValue());
                                break;
                            case WATER_FLOW_LEVEL:
                                washingParam.setStreamCompetence(adjustParam.getParamValue());
                                break;
                        }
                        washingParamList.add(washingParam);
                    }
                }
            }
        }
        return additionSwitchEnum;
    }

    /**
     * 生成污渍预处理方法
     * @param question
     * @param stain
     * @param washerAgentParam
     * @return java.lang.String
     * @author 21033494
     * @date 2025/12/8 14:19
     */
    public String stainPreprocess(String question, String stain, WasherAgentParam washerAgentParam) {
        // 请求大模型，并解析大模型结果
        long startT = System.currentTimeMillis();
        String stainPreprocess = chatClient.prompt()
                .options(OpenAiChatOptions.builder()
                        .temperature(0.1).build())
                .system("简洁的污渍预处理方法。不超过50个字。")
                .user(stain + WasherAgentConstant.THINK)
                .call()
                .content();
        log.info("污渍预处理耗时：{}ms", System.currentTimeMillis() - startT);
        log.info("污渍预处理结果：{}", stainPreprocess);
        // 筛选推荐的参数
        return stainPreprocess;
    }

    /**
     * 推荐指导视频
     * @param question
     * @param washerAgentParam
     * @return com.haier.voice.bean.dto.VideoInfoDto
     * @author 21033494
     * @date 2025/12/8 14:20
     */
    public VideoInfoDto recommendVideo(String question, WasherAgentParam washerAgentParam) {
        long startT = System.currentTimeMillis();
        Map<String, VideoInfoDto> allVideoInfo = DataCache.allVideoInfoMap.get(
                washerAgentParam.getTypeId() + washerAgentParam.getProductCode()
        );
        if (CollectionUtils.isEmpty(allVideoInfo)) {
            return null;
        }
        // 组装提示词
        BeanOutputConverter<RecommendVideo> outputConverter = new BeanOutputConverter<>(RecommendVideo.class);
        String systemText = promptMaker.systemPromptHandler(PromptEnum.C00007.getCode(), washerAgentParam);
        String userText = promptMaker.userPromptHandler(null, null, PromptEnum.C00008.getCode(), question, outputConverter.getFormat(), washerAgentParam);
        // 请求大模型，并解析大模型结果
        String llmRes = chatClient.prompt()
                .options(OpenAiChatOptions.builder()
                        .temperature(0.1).build())
                .system(systemText)
                .user(userText)
                .call()
                .content();

        RecommendVideo recommendVideo = outputConverter.convert(llmRes);
        log.info("视频推荐耗时：{}ms", System.currentTimeMillis() - startT);
        log.info("视频推荐结果：{}", recommendVideo);
        return allVideoInfo.get(recommendVideo.getVideoId().toString());
    }

    private static IntentionParam getIntentionParam(String intention, UnitIndexEnum unitIndexEnum, ClothesParam clothesParam, WashingParam washingParam) {
        IntentionParam intentionParam = new IntentionParam();
        if (unitIndexEnum != null) {
            intentionParam.setUnitIndex(unitIndexEnum.getValue());
        }
        intentionParam.setIntention(intention);
        if (StrUtil.isNotBlank(clothesParam.getWashOrDry())) {
            intentionParam.setClothesParameters(List.of(clothesParam));
        }
        intentionParam.setWashingParameters(washingParam);
        return intentionParam;
    }

}
