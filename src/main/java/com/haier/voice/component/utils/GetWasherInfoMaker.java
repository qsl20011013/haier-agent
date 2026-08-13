package com.haier.voice.component.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.bean.WisdomParam;
import com.haier.voice.bean.dto.CommandsDto;
import com.haier.voice.bean.dto.VideoInfoDto;
import com.haier.voice.bean.dto.WisdomCorpusDto;
import com.haier.voice.bean.dto.WisdomResDto;
import com.haier.voice.cache.DataCache;
import com.haier.voice.utils.HeaderUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

/**
 * 从洗涤产业其他接口获取数据
 * Created by lishicheng on 2025/7/30
 */
@Component
@Slf4j
public class GetWasherInfoMaker {

    @Value("${url.voice-manual-faq.systemId}")
    private String systemId;

    @Value("${url.voice-manual-faq.systemKey}")
    private String systemKey;

    @Value("${url.voice-master.master}")
    private String wisdomMasterUrl;

    @Value("${url.operation-rest.video}")
    private String getVideoUrl;

    @Value("${url.voice-master.getCorpus}")
    private String getCorpusUrl;

    @Autowired
    private RestClient restClient;

    /**
     * 请求智慧洗接口获取控制指令
     * @param wisdomParam
     * @return com.haier.voice.bean.dto.WisdomResDto
     * @author lishicheng
     * @date 2025/7/30 16:38
     */
    public WisdomResDto getCommand(WasherAgentParam washerAgentParam, WisdomParam wisdomParam) {
        WisdomResDto wisdomResDto = null;
        JSONObject wisdomRes = null;
        try {
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add("accessToken", washerAgentParam.getAccessToken());
            httpHeaders.add("appId", systemId);
            httpHeaders.add("clientId", washerAgentParam.getClientId());
            httpHeaders.add("userId", washerAgentParam.getUserId());
            httpHeaders.add("Content-Type", "application/json;charset=UTF-8");
            wisdomRes = restClient.post()
                    .uri(wisdomMasterUrl)
                    .headers(headers -> headers.addAll(httpHeaders))
                    .body(JSONUtil.toJsonStr(wisdomParam))
                    .retrieve()
                    .body(JSONObject.class);
            if (StrUtil.equals("0", wisdomRes.getStr("retCode"))) {
                log.info("智慧洗返回结果：{}", wisdomRes);
                wisdomResDto = wisdomRes.getBean("retData", WisdomResDto.class);
                JSONObject retData = wisdomRes.getJSONObject("retData");
                wisdomResDto.setProgram(retData.getStr("program"));
                wisdomResDto.setSendCommandNow(retData.getStr("sendCommandNow"));
                wisdomResDto.setAccuracyRecommendation(retData.getStr("accuracyRecommendation"));
                wisdomResDto.setCommands(retData.getBeanList("commands", CommandsDto.class));
                wisdomResDto.setOpenMultipleDialog(retData.getStr("openMultipleDialog"));
                JSONObject respInfo = retData.getJSONObject("respInfo");
                JSONArray params = respInfo.getJSONArray("params");
                StringBuilder respInfoStr = new StringBuilder();
                for (Object o : params) {
                    JSONObject corpusParam = (JSONObject) o;
                    String errCode = corpusParam.getStr("errCode");
                    List<String> errMsg = corpusParam.getBeanList("errMsg", String.class);
                    String corpusTemplate = DataCache.allWisdomCorpusMap.get(errCode);
                    for (String parameter : errMsg) {
                        corpusTemplate = StrUtil.replaceFirst(corpusTemplate, "*", parameter);
                    }
                    respInfoStr.append(corpusTemplate).append("。");
                }
                wisdomResDto.setRespInfo(respInfoStr.toString());
            } else {
                log.error("请求智慧洗出现错误，返回结果：{}", wisdomRes);
            }
        } catch (Exception e) {
            log.error("请求智慧洗出现错误，返回结果：{}", wisdomRes, e);
        }
        return wisdomResDto;
    }
    
    /**
     * 获取型号的视频的列表
     * @param typeId
     * @param productCode
     * @return java.util.List<com.haier.voice.bean.dto.VideoInfoDto>
     * @author 21033494
     * @date 2025/9/28 16:12
     */
    public List<VideoInfoDto> getVideoInfo(String typeId, String productCode) {
        List<VideoInfoDto> videoInfoDtoList = new ArrayList<>();
        JSONObject response = new JSONObject();
        try {
            HttpHeaders httpHeaders = HeaderUtils.acquireWasherHttpHeaders(systemId, systemKey);
            String url = String.format(getVideoUrl + "?typeId=%s&productCode=%s", typeId, productCode);
            response = restClient.get()
                    .uri(url)
                    .headers(headers -> headers.addAll(httpHeaders))
                    .retrieve()
                    .body(JSONObject.class);
            if (!StrUtil.equals("00000", response.getStr("retCode"))) {
                log.error("获取视频列表失败: {}", response);
                return videoInfoDtoList;
            }
            JSONObject retData = response.getJSONObject("retData");
            if (retData == null || retData.isNull("hotProblemList")) {
                log.info("该型号没有视频数据: {}", response);
                return videoInfoDtoList;
            }
            JSONArray hotProblemList = retData.getJSONArray("hotProblemList");
            for (Object o : hotProblemList) {
                JSONObject problem = (JSONObject) o;
                int id = problem.getInt("id");
                String title = problem.getStr("title");
                JSONArray videos = problem.getJSONArray("videos");
                if (videos == null || videos.isEmpty()) {
                    continue;
                }
                List<Integer> videoIdList = new ArrayList<>();
                for (Object video : videos) {
                    JSONObject videoItem = (JSONObject) video;
                    videoIdList.add(videoItem.getInt("videoId"));
                }
                VideoInfoDto videoInfoDto = new VideoInfoDto();
                videoInfoDto.setId(id);
                videoInfoDto.setTitle(title);
                videoInfoDto.setVideoIdList(videoIdList);
                videoInfoDtoList.add(videoInfoDto);
            }
        } catch (Exception e) {
            log.error("获取视频列表失败: {}", response, e);
        }
        return videoInfoDtoList;
    }

    /**
     * 获取智慧洗语料
     * @param
     * @return java.util.List<com.haier.voice.bean.dto.WisdomCorpusDto>
     * @author lishicheng
     * @date 2025/8/14 15:42
     */
    public List<WisdomCorpusDto> getWisdomCorpus() {
        List<WisdomCorpusDto> wisdomCorpusDtoList = new ArrayList<>();
        JSONObject response = null;
        try {
            HttpHeaders httpHeaders = HeaderUtils.acquireVoiceHttpHeaders(systemId, systemKey);
            response = restClient.get()
                    .uri(getCorpusUrl)
                    .headers(headers -> headers.addAll(httpHeaders))
                    .retrieve()
                    .body(JSONObject.class);
            if (StrUtil.equals(response.getStr("retCode"), "00000")) {
                wisdomCorpusDtoList = response.getBeanList("retData", WisdomCorpusDto.class);
            } else {
                log.error("加载智慧洗话术出现错误: {}", response);
            }
        } catch (Exception e) {
            log.error("加载智慧洗话术出现错误: {}", response, e);
        }
        return wisdomCorpusDtoList;
    }
}
