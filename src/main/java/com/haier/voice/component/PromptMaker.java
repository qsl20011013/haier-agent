package com.haier.voice.component;

import cn.hutool.core.util.StrUtil;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.cache.DataCache;
import com.haier.voice.constants.WasherAgentConstant;
import com.haier.voice.ogm.model.IncludeRelationship;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 组装提示词
 * Created by 21033494 on 2025/9/25
 */
@Slf4j
@Component
public class PromptMaker {
    @Autowired
    private CoreComponent coreComponent;

    /**
     * 系统提示词
     * @param promptCode 提示词标识
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:05
     */
    public String systemPromptHandler(String promptCode, WasherAgentParam washerAgentParam) {
        String productCode = washerAgentParam.getProductCode();
        return DataCache.allPromptMap.get(productCode).get(promptCode);
    }

    /**
     * 根据提示词模板组装提示词
     * @param includeList 支持的程序列表
     * @param paramList 大模型解析的参数列表
     * @param promptCode 提示词模板标识
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/26 10:45
     */
    public String userPromptHandler(List<IncludeRelationship> includeList, List<String> paramList, String promptCode, String userQuery, String format, WasherAgentParam washerAgentParam) {
        String productCode = washerAgentParam.getProductCode();
        String promptTemplate = DataCache.allPromptMap.get(productCode).get(promptCode);
        // 正则表达式，匹配花括号内的任意字符（非贪婪）
        Pattern pattern = Pattern.compile("\\{.*?\\}");
        Matcher matcher = pattern.matcher(promptTemplate);
        // 循环查找所有匹配项
        while (matcher.find()) {
            String template = matcher.group();
            String templateValue = switch (template) {
                case "{allVideoDesc}" ->
                    // 获取视频信息
                        coreComponent.getAllVideoInfo(washerAgentParam);
                case "{allFunctionDesc}" ->
                    // 获取程序信息
                        coreComponent.getAllFunctionDesc(includeList, paramList, washerAgentParam);
                case "{programParamDesc}" ->
                    // 程序参数
                        coreComponent.getAllParamDesc(includeList.get(0));
                case "{additionFuncAndParamDesc}" ->
                    // 程序参数
                        coreComponent.getAdditionFuncAndParam(includeList.get(0), washerAgentParam);
                case "{localTime}" ->
                    // 当前时间
                        coreComponent.getLocalTime();
                case "{deviceInfo}" ->
                    // 设备描述
                        coreComponent.getDeviceInfo(washerAgentParam);
                case "{deviceStatus}" ->
                    // 设备状态
                        coreComponent.getStatus(washerAgentParam);
                case "{question}" ->
                    // 用户问题
                        userQuery + WasherAgentConstant.THINK;
                case "{format}" ->
                    // 大模型生成格式
                        format;
                default -> "";
            };
            promptTemplate = StrUtil.replace(promptTemplate, template, templateValue);
        }
//        log.info("组装后的提示词 {}", promptTemplate);
        return promptTemplate;
    }



}
