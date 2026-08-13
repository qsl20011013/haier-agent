package com.haier.voice.Enum;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * 智能投放的余量状态 code 状态上报的值 | value 自适配系统中定义额值
 * Created by lishicheng on 2024/7/13
 */
@Getter
public enum AutoPutRemainEnum {
    UNKNOWN("0", "未知"),
    EXIST("1", "有"),
    NOTHING("2", "无");

    private final String value;
    private final String name;

    AutoPutRemainEnum(String value, String name) {
        this.value = value;
        this.name = name;
    }

    /**
     * 根据智能投放剩余状态的值查找剩余状态枚举
     * @param value 智能投放剩余状态的值
     * @return com.haier.voice.Enum.AutoPutRemainEnum
     * @author lishicheng
     * @date 2024/7/13 13:29
     */
    public static AutoPutRemainEnum acquireAutoPutRemainEnum(String value) {
        if (StringUtils.isNotBlank(value)) {
            for (AutoPutRemainEnum autoPutRemainEnum : AutoPutRemainEnum.values()) {
                if (StringUtils.equals(autoPutRemainEnum.getValue(), value)) {
                    return autoPutRemainEnum;
                }
            }
        }
        return UNKNOWN;
    }
}
