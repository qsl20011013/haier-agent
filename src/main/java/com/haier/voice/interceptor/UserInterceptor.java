package com.haier.voice.interceptor;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.haier.voice.api.CommonResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.io.PrintWriter;


/**
 * 验证token是否有效
 * Created by lishicheng on 2024/7/12
 */
@Slf4j
public class UserInterceptor implements HandlerInterceptor {

    @Value("${url.iot.token-validation}")
    private String tokenUrl;

    @Value("${url.cloud-system-info.url}")
    private String authenticationUrl;

    @Value("${url.voice-manual.serviceId}")
    private String serviceId;

    @Resource
    private RestClient restClient;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getServletPath();
        String source = request.getHeader("Access-Source");
        long startT = System.currentTimeMillis();
        boolean result;
        if (StrUtil.isNotBlank(source) && StrUtil.equals(source, "cloudAuthentication")) {
            // 签名校验
            String systemId = request.getHeader("systemId");
            String timestamp = request.getHeader("timestamp");
            String sign = request.getHeader("sign");
            result = signFilter(systemId, timestamp, sign);
        } else {
            result = true;
//            result = checkToken(request, response);
        }
        long endT = System.currentTimeMillis();
        log.info("接口: {}, 校验耗时: {}ms", uri + "-" + request.getMethod(), endT - startT);
        return result;
    }

    private boolean checkToken(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // 获取token
        String accessToken = request.getHeader("accessToken");
        // token为空，无效
        if (StrUtil.isBlank(accessToken)) {
            log.error("The user's accessToken is NULL!");
            returnErrorInfo(response);
            return false;
        } else {
            // 发送请求验证token是否有效
            String realUrl = tokenUrl + "?access_token=" + accessToken;
            log.info(realUrl);
            try {
                JSONObject result = restClient.post()
                        .uri(realUrl)
                        .header("Content-Type", "application/json;charset=UTF-8")
                        .retrieve()
                        .body(JSONObject.class);
                // 判断token是否有效
                boolean checkResult = !result.containsKey("error") && StrUtil.isNotBlank(result.getStr("user_id"));
                if (checkResult) {
                    // 有效
                    return true;
                } else {
                    // 无效
                    log.error("验证用户accessToken无效, result: {}", result);
                    returnErrorInfo(response);
                    return false;
                }
            } catch (Exception e) {
                log.error("验证token出现异常: ", e);
            }
        }
        returnErrorInfo(response);
        return false;
    }

    private boolean signFilter(String systemId, String timestamp, String sign) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.putOnce("serviceId", serviceId);
        jsonObject.putOnce("systemId", systemId);
        jsonObject.putOnce("timestamp", timestamp);
        jsonObject.putOnce("sign", sign);
        JSONObject resultJson = restClient.post()
                .uri(authenticationUrl)
                .header("Content-Type", "application/json;charset=UTF-8")
                .body(jsonObject)
                .retrieve()
                .body(JSONObject.class);
        log.info("云云健全结果 {}", resultJson);
        return StrUtil.equals("00009", resultJson.getStr("retCode"));
    }

    /**
     * token验证失效时的返回信息
     * @param response servlet接口返回格式
     * @author lishicheng
     * @date 2024/7/12 11:21
     */
    private void returnErrorInfo(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setCharacterEncoding("utf-8");
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        PrintWriter responseWriter = response.getWriter();
        ObjectMapper objectMapper = new ObjectMapper();
        String responseBody = objectMapper.writeValueAsString(CommonResult.validateFailed());
        responseWriter.print(responseBody);
        responseWriter.flush();
        responseWriter.close();
    }
}
