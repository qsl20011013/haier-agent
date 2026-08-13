package com.haier.voice.component.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.bean.dto.WisdomResDto;
import com.haier.voice.bean.vo.WasherAgentExtsVo;
import com.haier.voice.bean.vo.WasherAgentVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 处理流式输出的文本，并回调给平台
 * Created by lishicheng on 2025/8/5
 */
@Slf4j
@Component
public class StreamPushMaker {
    @Autowired
    private AgentCallBackMaker agentCallBackMaker;

//    private final Scheduler callbackScheduler;

//    public StreamPushMaker(@Qualifier("taskExecutor") Executor taskExecutor) {
//        this.callbackScheduler = Schedulers.fromExecutor(taskExecutor);
//    }

    public void streamReplyHandler(Flux<String> response, WasherAgentParam washerAgentParam) {
        AtomicInteger lastIndex = new AtomicInteger(0);
        response
                .bufferUntil(chunk -> chunk.matches(".*[。？！.?!]"))
                .map(list -> String.join("", list))
                .index()
                .map(tuple -> new SentenceWithIndex(tuple.getT1(), tuple.getT2()))
                .doOnNext(sentenceWithIndex -> {
                    int index = (int) sentenceWithIndex.index + 1;
                    lastIndex.set(index);
                    pushMessageStream(washerAgentParam, sentenceWithIndex.content, index, false);
                })
                .doOnComplete(() -> {
                    int finalIndex = lastIndex.get() + 1; // 最后一个句子的index+1
                    pushMessageStream(washerAgentParam, "。", finalIndex, true);
                })
                .doOnError(error -> log.error("处理流式消息时发生错误", error))
                // 使用你自定义的线程池来执行回调操作
//                .publishOn(callbackScheduler)
                .subscribe();
    }

    /**
     * 推送单个流式消息
     * @param washerAgentParam 系统入参
     * @param content 文本
     * @param index 当前句子的索引 (从1开始)
     * @param isLast 是否是最后一句
     */
    public void pushMessageStream(WasherAgentParam washerAgentParam, String content, int index, boolean isLast) {
        // 如果内容为空且不是最后一句，则不推送
        if (StrUtil.isBlank(content) && !isLast) {
            return;
        }
        WasherAgentVo washerAgentVo = new WasherAgentVo();
        washerAgentVo.setThinkBool(false);
        washerAgentVo.setReciteBool(true);
        washerAgentVo.setReciteText(content);
        washerAgentVo.setReciteIndex(index);
        washerAgentVo.setReciteLast(isLast);
        agentCallBackMaker.handler(washerAgentParam, washerAgentVo);
    }

    /**
     * 推送一整条播报消息
     * @param washerAgentParam 系统入参
     * @param content 文本
     * @author lishicheng
     * @date 2025/8/15 13:43
     */
    public void pushMessage(WasherAgentParam washerAgentParam, String content) {
        WasherAgentVo washerAgentVo = new WasherAgentVo();
        washerAgentVo.setThinkBool(false);
        washerAgentVo.setReciteBool(true);
        washerAgentVo.setReciteText(content);
        washerAgentVo.setReciteIndex(1);
        washerAgentVo.setReciteLast(true);
        agentCallBackMaker.handler(washerAgentParam, washerAgentVo);
    }

    /**
     * 推送一整条思考消息
     * @param washerAgentParam 系统入参
     * @param content 思考内容
     */
    public void pushThinkMessage(WasherAgentParam washerAgentParam, String content) {
        WasherAgentVo washerAgentVo = new WasherAgentVo();
        washerAgentVo.setThinkBool(true);
        washerAgentVo.setThinkText(content);
        washerAgentVo.setThinkIndex(1);
        washerAgentVo.setThinkLast(true);
        agentCallBackMaker.handler(washerAgentParam, washerAgentVo);
    }

    /**
     * 推送控制指令、标签列表、视频ID列表
     * @param washerAgentParam 系统入参
     * @param washerAgentExtsVo 回调参数中的控制指令
     * @return void
     * @author lishicheng
     * @date 2025/8/15 13:43
     */
    public void pushLabelsOrCommand(WasherAgentParam washerAgentParam, WasherAgentExtsVo washerAgentExtsVo) {
        WasherAgentVo washerAgentVo = new WasherAgentVo();
        washerAgentVo.setExts(JSONUtil.toJsonStr(washerAgentExtsVo));
        agentCallBackMaker.handler(washerAgentParam, washerAgentVo);
    }

    public void pushLabels(WasherAgentParam washerAgentParam, List<String> labelList) {
        WasherAgentExtsVo washerAgentExtsVo = new WasherAgentExtsVo();
        if (!CollectionUtils.isEmpty(labelList)) {
            washerAgentExtsVo.setLabelList(labelList);
            pushLabelsOrCommand(washerAgentParam, washerAgentExtsVo);
        }
    }

    public void pushCommand(WasherAgentParam washerAgentParam, WisdomResDto wisdomResDto, List<Integer> videoIdList) {
        WasherAgentExtsVo washerAgentExtsVo = new WasherAgentExtsVo();
        washerAgentExtsVo.setVideoIdList(videoIdList);
        if (wisdomResDto != null) {
            washerAgentExtsVo.setProgramCardList(wisdomResDto.getCommands());
            washerAgentExtsVo.setSendCommandNow(StrUtil.equals(wisdomResDto.getSendCommandNow(), "1"));
        }
        pushLabelsOrCommand(washerAgentParam, washerAgentExtsVo);
    }

    private static class SentenceWithIndex {
        final long index;
        final String content;

        SentenceWithIndex(long index, String content) {
            this.index = index;
            this.content = content;
        }
    }
}
