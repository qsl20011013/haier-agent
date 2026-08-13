package com.haier.voice.component.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.bean.vo.WasherAgentVo;
import com.haier.voice.utils.HeaderUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * 智能体结果回调给平台
 * Created by lishicheng on 2025/7/30
 */
@Slf4j
@Component
public class AgentCallBackMaker {
    @Value("${url.ai-access.laundryCareCallback}")
    private String callBackUrl;

    @Value("${url.ai-access.appId}")
    private String appId;

    @Value("${url.ai-access.appKey}")
    private String appKey;

    @Autowired
    private RestClient restClient;

    /**
     * 将智能结果回调给平台
     * @param washerAgentParam 平台入参
     * @param washerAgentVo 回调参数
     * @author lishicheng
     * @date 2025/8/4 13:44
     */
    @Async("taskExecutor")
    public void handler(WasherAgentParam washerAgentParam, WasherAgentVo washerAgentVo) {
        JSONObject response = new JSONObject();
        try {
            String userId = washerAgentParam.getUserId();
            String accessToken = washerAgentParam.getAccessToken();
            String clientId = washerAgentParam.getClientId();
            String deviceId = washerAgentParam.getDeviceId();
            String sn = washerAgentParam.getSn();
            String appVersion = washerAgentParam.getAppVersion();
            // 添加流式消息常用的信息
            washerAgentVo.setUserId(userId);
            washerAgentVo.setClientId(clientId);
            washerAgentVo.setSessionId(sn);
            washerAgentVo.setDeviceId(deviceId);
            // ai-access的请求头
            HttpHeaders httpHeaders = HeaderUtils.acquireAIAccessHttpHeaders(appId, appKey, accessToken, clientId, deviceId, appVersion);
            log.info("AI access httpHeaders {}", httpHeaders);
            // 回调的请求体
            JSONObject body = new JSONObject();
            body.putOnce("sn", sn);
            body.putOnce("retCode", "00000");
            body.putOnce("retData", JSONUtil.parseObj(washerAgentVo));
            body.putOnce("retInfo", "");
            log.info("AI access body {}", body);
            response = restClient.post()
                    .uri(callBackUrl)
                    .headers(headers -> headers.addAll(httpHeaders))
                    .body(body)
                    .retrieve()
                    .body(JSONObject.class);
            if (!StrUtil.equals("00000", response.getStr("retCode"))) {
                log.error("回调请求的结果，返回结果：{}", response);
            }
        } catch (Exception e) {
            log.error("回调请求的结果，返回结果：{}", response, e);
        }
    }
}
