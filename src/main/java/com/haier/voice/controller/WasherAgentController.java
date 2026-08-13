package com.haier.voice.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.haier.voice.api.CommonResult;
import com.haier.voice.bean.AgentParam;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.cache.DataCache;
import com.haier.voice.component.utils.StreamPushMaker;
import com.haier.voice.service.WasherAgentService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 洗衣机智能体
 * Created by lishicheng on 2025/7/10
 */
@Slf4j
@RestController
public class WasherAgentController {

    @Resource
    private WasherAgentService washerAgentService;

    @RequestMapping(value = "/washerAgent/stream", method = RequestMethod.POST, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> stream(HttpServletRequest request, @Valid @RequestBody AgentParam agentParam) {
        // 获取头部信息中 accessToken、clientId
        String accessToken = request.getHeader("accessToken");
        String clientId = request.getHeader("clientId");
        // 整合入参信息
        WasherAgentParam washerAgentParam = new WasherAgentParam();
        BeanUtil.copyProperties(agentParam, washerAgentParam);
        washerAgentParam.setClientId(clientId);
        washerAgentParam.setAccessToken(accessToken);
        washerAgentParam.setDevStatus(JSONUtil.parseObj(agentParam.getDevStatus()));
        washerAgentParam.setAlarm(JSONUtil.parseObj(agentParam.getAlarm()));
        log.info(washerAgentParam.toString());
        // 业务逻辑
        Flux<String> contentFlux = washerAgentService.agentStreamHandler(washerAgentParam);
//        Flux<String> contentStream = contentFlux
//                .map(contentFragment -> {
//                    String jsonData = "{\"content\":\"" + contentFragment + "\"}";
//                    return "event: message\ndata: " + jsonData + "\n\n";
//                });
//        // 2. 创建一个只包含 close 事件的 Mono
//        Mono<String> closeEvent = Mono.just("event: close\ndata: closed\n\n");

//        Flux<ServerSentEvent<String>> contentStream = contentFlux.map(contentFragment ->
//                ServerSentEvent.<String>builder()
//                        .event("message") // 设置 event 字段
//                        .data("{\"content\":\"" + contentFragment + "\"}") // 设置 data 字段
//                        .build()
//        );
        Flux<ServerSentEvent<String>> contentStream = contentFlux.map(contentFragment -> {
            try {
                // 1. 创建一个 Map 并放入数据
                Map<String, String> payload = new HashMap<>();
                payload.put("content", contentFragment);
                // 3. 构建 ServerSentEvent
                return ServerSentEvent.<String>builder()
                        .event("message")
                        .data(JSONUtil.toJsonStr(payload)) // 只调用一次 .data()
                        .build();
            } catch (Exception e) {
                // 可以返回一个错误事件，或者将错误抛出让上游处理
                Map<String, String> payload = new HashMap<>();
                payload.put("error", "Failed to serialize content");
                return ServerSentEvent.<String>builder()
                        .event("error")
                        .data(JSONUtil.toJsonStr(payload))
                        .build();
            }
        });
        // 2. 创建一个只包含 close 事件的 Mono<ServerSentEvent>
        Mono<ServerSentEvent<String>> closeEvent = Mono.just(
                ServerSentEvent.<String>builder()
                        .event("close")
                        .data("closed")
                        .build()
        );
        return contentStream.concatWith(closeEvent);
    }

    @RequestMapping(value = "/washerAgent/new", method = RequestMethod.POST)
    public CommonResult<Object> newWasherAgent(HttpServletRequest request, @Valid @RequestBody WasherAgentParam washerAgentParam) {
        try {
            // 获取头部信息中 accessToken、clientId
            String accessToken = request.getHeader("accessToken");
            String clientId = request.getHeader("clientId");
            // 整合入参信息
            washerAgentParam.setClientId(clientId);
            washerAgentParam.setAccessToken(accessToken);
            // 业务逻辑
            Flux<String> contentFlux = washerAgentService.agentStreamHandler(washerAgentParam);
            List<String> contentList = contentFlux.collectList().block();
            // 将列表中的所有字符串片段拼接成一个完整的字符串
            assert contentList != null;
            String fullContent = String.join("", contentList);
            // 现在你可以使用 fullContent 了
            System.out.println("完整内容: " + fullContent);
//            contentFlux
//                    .bufferUntil(chunk -> chunk.matches(".*[。？！.?!]"))
//                    .map(list -> String.join("", list))
//                    .index()
//                    .doOnNext(sentence -> {
//                        log.info("{}", sentence);
//                    })
//                    .doOnError(error -> log.error("处理流式消息时发生错误", error))
//                    // 使用你自定义的线程池来执行回调操作
//                    .subscribe();
            return CommonResult.success(fullContent);
        } catch (Exception e) {
            log.error("系统异常", e);
            return CommonResult.failed();
        }
    }

    @RequestMapping(value = "/washerAgent", method = RequestMethod.POST)
    public CommonResult<Object> washerAgent(HttpServletRequest request, @Valid @RequestBody WasherAgentParam washerAgentParam) {
        try {
            // 获取头部信息中 accessToken、clientId
            String accessToken = request.getHeader("accessToken");
            String clientId = request.getHeader("clientId");
            // 整合入参信息
            washerAgentParam.setClientId(clientId);
            washerAgentParam.setAccessToken(accessToken);
            log.info(washerAgentParam.toString());
            // 业务逻辑
            washerAgentService.agentHandler(washerAgentParam);
            return CommonResult.success(null);
        } catch (Exception e) {
            log.error("系统异常", e);
            return CommonResult.failed();
        }
    }

    @RequestMapping(value = "/washerAgent/devices", method = RequestMethod.GET)
    public CommonResult<Object> getTypeIdList(HttpServletRequest request) {
        try {
            // 业务逻辑
            return CommonResult.success(DataCache.needShowJsonObject);
        } catch (Exception e) {
            log.error("系统异常", e);
            return CommonResult.failed();
        }
    }

}
