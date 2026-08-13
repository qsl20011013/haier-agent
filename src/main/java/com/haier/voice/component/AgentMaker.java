package com.haier.voice.component;

import cn.hutool.core.util.StrUtil;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.component.tools.ToolsMaker;
import com.haier.voice.component.utils.StreamPushMaker;
import com.haier.voice.constants.WasherAgentConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.model.tool.ToolCallingManager;
import org.springframework.ai.model.tool.ToolExecutionResult;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

/**
 * 智能体所需组件
 * Created by 21033494 on 2025/9/30
 */
@Slf4j
@Component
public class AgentMaker {
    @Autowired
    private ChatClient chatClient;
    @Autowired
    private StreamPushMaker streamPushMaker;
    @Autowired
    private ToolsMaker toolsMaker;

    /**
     * 大模型工具信息的配置
     * @param toolCallbacks 工具回调函数
     * @param washerAgentParam 系统入参
     * @return org.springframework.ai.chat.prompt.ChatOptions
     * @author 21033494
     * @date 2025/9/30 13:44
     */
    public ChatOptions toolsConfig(ToolCallback[] toolCallbacks, WasherAgentParam washerAgentParam) {
        return ToolCallingChatOptions.builder()
                .toolCallbacks(toolCallbacks)
                .toolContext(Map.of("washerAgentParam", washerAgentParam))
                .internalToolExecutionEnabled(false)
                .build();
    }

    /**
     * 加入历史信息
     * @param messageList 提示词列表
     * @param washerAgentParam 系统入参
     * @return void
     * @author 21033494
     * @date 2025/9/30 13:45
     */
    public void historyMessage(List<Message> messageList, WasherAgentParam washerAgentParam) {
        if (!CollectionUtils.isEmpty(washerAgentParam.getHistory())) {
            for (Map<String, String> item : washerAgentParam.getHistory()) {
                if (CollectionUtils.isEmpty(item)) {
                    continue;
                }
                UserMessage userMessage = new UserMessage(item.getOrDefault("query", ""));
                messageList.add(userMessage);
                AssistantMessage assistantMessage = new AssistantMessage(item.getOrDefault("response", ""));
                messageList.add(assistantMessage);
            }
        }
    }

    /**
     * 智能体运行
     * @param prompt 提示词
     * @param chatOptions 可选参数
     * @param washerAgentParam 系统入参
     * @return void
     * @author 21033494
     * @date 2025/9/30 13:45
     */
    public void streamReply(Prompt prompt, ChatOptions chatOptions, WasherAgentParam washerAgentParam) {
        long startT = System.currentTimeMillis();
        ChatResponse llmRes = chatClient
                .prompt(prompt)
                .call()
                .chatResponse();
        log.info("落域消耗时间：{}", System.currentTimeMillis() - startT);
        log.info("落域结果：{}", llmRes);
        if (llmRes.hasToolCalls()) {
            ToolCallingManager toolCallingManager = ToolCallingManager.builder().build();
            ToolExecutionResult toolExecutionResult = toolCallingManager.executeToolCalls(prompt, llmRes);
            log.info("工具结果 {}", toolExecutionResult.conversationHistory());
            prompt = new Prompt(toolExecutionResult.conversationHistory(), chatOptions);
            Flux<String> streamRes = chatClient
                    .prompt(prompt)
                    .options(OpenAiChatOptions.builder()
                            .temperature(0.7).build())
                    .stream()
                    .content();
            streamPushMaker.streamReplyHandler(streamRes, washerAgentParam);
        } else {
            String searchRes = toolsMaker.queryDeviceInfo(washerAgentParam.getUserQuery(), washerAgentParam);
            Prompt newPrompt = prompt.augmentUserMessage(washerAgentParam.getUserQuery() + WasherAgentConstant.THINK + "\n" + searchRes);
            Flux<String> streamRes = chatClient
                    .prompt(newPrompt)
                    .options(OpenAiChatOptions.builder()
                            .temperature(0.7).build())
                    .stream()
                    .content();
            streamPushMaker.streamReplyHandler(streamRes, washerAgentParam);
        }
    }

    public Flux<String> streamHandler(Prompt prompt, ChatOptions chatOptions, WasherAgentParam washerAgentParam) {
        long startT = System.currentTimeMillis();
        ChatResponse llmRes = chatClient
                .prompt(prompt)
                .call()
                .chatResponse();
        log.info("落域消耗时间：{}", System.currentTimeMillis() - startT);
        if (llmRes.hasToolCalls()) {
            ToolCallingManager toolCallingManager = ToolCallingManager.builder().build();
            ToolExecutionResult toolExecutionResult = toolCallingManager.executeToolCalls(prompt, llmRes);
            log.info("工具结果 {}", toolExecutionResult.conversationHistory());
            prompt = new Prompt(toolExecutionResult.conversationHistory(), chatOptions);
            return chatClient
                    .prompt(prompt)
                    .options(OpenAiChatOptions.builder()
                            .temperature(0.7).build())
                    .stream()
                    .content();
        } else {
            return Flux.just(llmRes.getResult().getOutput().getText());
        }
    }

}

