package com.haier.voice.component.tools;

import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.constants.WasherAgentConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 洗护智能体用到的工具
 * Created by lishicheng on 2025/7/25
 */
@Component
@Slf4j
public class FaqTools {
    @Autowired
    private ToolsMaker toolsMaker;

    @Tool(description = WasherAgentConstant.RECOMMEND_AND_PARAM_QUERY)
    public String recommend(@ToolParam(description = WasherAgentConstant.QUESTION) String question,
                                   @ToolParam(description = WasherAgentConstant.LABEL) List<String> labelList,
                                   @ToolParam(description = WasherAgentConstant.ALL_WASH_TYPE_DESC) List<String> washTypeList,
                                   @ToolParam(description = WasherAgentConstant.ALL_PARAM_DESC) List<String> paramList,
                                  ToolContext toolContext) {
        return toolsMaker.recommendFaq(
                question,
                true,
                labelList,
                washTypeList,
                paramList,
                (WasherAgentParam) toolContext.getContext().get(WasherAgentConstant.TOOL_CONTEXT_KEY));
    }

    @Tool(description = WasherAgentConstant.STATUS_DESC)
    public String queryStatus(@ToolParam(description = WasherAgentConstant.QUESTION) String question,
                              ToolContext toolContext) {
        return toolsMaker.queryStatus(
                question,
                (WasherAgentParam) toolContext.getContext().get(WasherAgentConstant.TOOL_CONTEXT_KEY));
    }

    @Tool(description = WasherAgentConstant.PROPERTY_DESC)
    public String queryDeviceInfo(@ToolParam(description = WasherAgentConstant.QUESTION) String question,
                              ToolContext toolContext) {
        return toolsMaker.queryDeviceInfo(
                question,
                (WasherAgentParam) toolContext.getContext().get(WasherAgentConstant.TOOL_CONTEXT_KEY));
    }

    @Tool(description = WasherAgentConstant.OTHER_DESC)
    public String other(@ToolParam(description = WasherAgentConstant.QUESTION) String question,
                        ToolContext toolContext) {
        return toolsMaker.search(
                question,
                (WasherAgentParam) toolContext.getContext().get(WasherAgentConstant.TOOL_CONTEXT_KEY));
    }
}
