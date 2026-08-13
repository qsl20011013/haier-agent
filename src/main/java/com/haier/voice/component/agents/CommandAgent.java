package com.haier.voice.component.agents;

import com.haier.voice.Enum.NeedShowEnum;
import com.haier.voice.Enum.PromptEnum;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.component.AgentMaker;
import com.haier.voice.component.PromptMaker;
import com.haier.voice.component.tools.CommandNotShowTools;
import com.haier.voice.component.tools.CommandTools;
import com.haier.voice.constants.WasherAgentConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

/**
 * 洗衣机控制智能体
 * Created by lishicheng on 2025/9/8
 */
@Slf4j
@Component
public class CommandAgent {
    @Autowired
    private CommandTools washerCommandTools;

    @Autowired
    private CommandNotShowTools washerCommandNotShowTools;

    @Autowired
    private PromptMaker promptMaker;

    @Autowired
    private AgentMaker agentMaker;

    public void handler(WasherAgentParam washerAgentParam, NeedShowEnum needShowEnum) {
        // 大模型配置
        ChatOptions chatOptions;
        if (needShowEnum == NeedShowEnum.ONE) {
            chatOptions = agentMaker.toolsConfig(ToolCallbacks.from(washerCommandTools), washerAgentParam);
        } else {
            chatOptions = agentMaker.toolsConfig(ToolCallbacks.from(washerCommandNotShowTools), washerAgentParam);
        }
//        ChatOptions chatOptions = agentMaker.toolsConfig(ToolCallbacks.from(washerCommandTools), washerAgentParam);
        List<Message> messageList = new ArrayList<>();
        SystemMessage systemMessage = new SystemMessage(promptMaker.systemPromptHandler(PromptEnum.C00000.getCode(), washerAgentParam));
        messageList.add(systemMessage);
        // 加入历史信息
        agentMaker.historyMessage(messageList, washerAgentParam);
        UserMessage userMessage = new UserMessage(washerAgentParam.getUserQuery() + WasherAgentConstant.THINK);
        messageList.add(userMessage);
        Prompt prompt = new Prompt(messageList, chatOptions);
        // 大模型落域和执行
        agentMaker.streamReply(prompt, chatOptions, washerAgentParam);
    }

    public Flux<String> streamHandler(WasherAgentParam washerAgentParam, NeedShowEnum needShowEnum) {
        // 大模型配置
        // 大模型配置
        ChatOptions chatOptions;
        if (needShowEnum == NeedShowEnum.ONE) {
            chatOptions = agentMaker.toolsConfig(ToolCallbacks.from(washerCommandTools), washerAgentParam);
        } else {
            chatOptions = agentMaker.toolsConfig(ToolCallbacks.from(washerCommandNotShowTools), washerAgentParam);
        }
//        ChatOptions chatOptions = agentMaker.toolsConfig(ToolCallbacks.from(washerCommandTools), washerAgentParam);
        List<Message> messageList = new ArrayList<>();
        SystemMessage systemMessage = new SystemMessage(promptMaker.systemPromptHandler(PromptEnum.C00000.getCode(), washerAgentParam));
        messageList.add(systemMessage);
        // 加入历史信息
        agentMaker.historyMessage(messageList, washerAgentParam);
        UserMessage userMessage = new UserMessage(washerAgentParam.getUserQuery() + WasherAgentConstant.THINK);
        messageList.add(userMessage);
        Prompt prompt = new Prompt(messageList, chatOptions);
        // 大模型落域和执行
        return agentMaker.streamHandler(prompt, chatOptions, washerAgentParam);
    }
}
