package com.haier.voice.service;

import com.haier.voice.bean.WasherAgentParam;
import reactor.core.publisher.Flux;

/**
 * 洗护智能体的服务接口
 * Created by lishicheng on 2025/7/23
 */
public interface WasherAgentService {

    void agentHandler(WasherAgentParam washerAgentParam);

    Flux<String> agentStreamHandler(WasherAgentParam washerAgentParam);
}
