package com.haier.voice.service.impl;

import cn.hutool.core.util.StrUtil;
import com.haier.voice.Enum.NeedShowEnum;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.component.PreprocessMaker;
import com.haier.voice.component.agents.CommandAgent;
import com.haier.voice.component.agents.FaqAgent;
import com.haier.voice.service.WasherAgentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * washerAgent的实现类
 * Created by lishicheng on 2025/7/25
 */
@Slf4j
@Service
public class WasherAgentServiceImpl implements WasherAgentService {
    @Autowired
    private CommandAgent commandAgent;

    @Autowired
    private FaqAgent faqAgent;

    @Async("taskExecutor")
    @Override
    public void agentHandler(WasherAgentParam washerAgentParam) {
        NeedShowEnum needShowEnum = NeedShowEnum.getNeedShowByDevice(washerAgentParam.getProductCode(), washerAgentParam.getAppVersion(), washerAgentParam.getDeviceId());
        log.info("大模型表现形式 {}", needShowEnum.getDesc());
        if (needShowEnum == NeedShowEnum.NO) {
            return;
        }
        // 解析设备状态
        PreprocessMaker.handler(washerAgentParam);
        // 根据来源判定使用哪些工具
        if (StrUtil.equals(washerAgentParam.getReqFrom(), "1")) {
            commandAgent.handler(washerAgentParam, needShowEnum);
        } else {
            faqAgent.handler(washerAgentParam, needShowEnum);
        }
    }

    @Override
    public Flux<String> agentStreamHandler(WasherAgentParam washerAgentParam) {
        NeedShowEnum needShowEnum = NeedShowEnum.getNeedShowByDevice(washerAgentParam.getProductCode(), washerAgentParam.getAppVersion(), washerAgentParam.getDeviceId());
        log.info("大模型表现形式 {}", needShowEnum.getDesc());
        // 解析设备状态
        PreprocessMaker.handler(washerAgentParam);
        // 根据来源判定使用哪些工具
        if (StrUtil.equals(washerAgentParam.getReqFrom(), "1")) {
            return commandAgent.streamHandler(washerAgentParam, needShowEnum);
        } else {
            return faqAgent.streamHandler(washerAgentParam, needShowEnum);
        }
    }
}
