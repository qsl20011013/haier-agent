package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 绑定方式枚举
 * Created by lishicheng on 2024/10/14
 */
@Getter
public enum BindTypeEnum {
    TOUCH("1", "按键式"),
    SCREEN("2", "触屏式"),
    INTERCONNECTION("3", "智能互联");
    private final String value;
    private final String name;

    BindTypeEnum(String value, String name) {
        this.value = value;
        this.name = name;
    }

    /**
     * 根据code获取枚举
     * @param value
     * @return com.haier.voice.Enum.BindTypeEnum
     * @author lishicheng
     * @date 2024/10/14 16:49
     */
    public static BindTypeEnum acquireBindTypeEnumWithValue(String value) {
        if (StrUtil.isNotBlank(value)) {
            for (BindTypeEnum bindTypeEnum : values()) {
                if (StrUtil.equals(bindTypeEnum.getValue(), value)) {
                    return bindTypeEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据value获取枚举
     * @param name
     * @return com.haier.voice.Enum.BindTypeEnum
     * @author lishicheng
     * @date 2024/10/14 16:54
     */
    public static BindTypeEnum acquireBindTypeEnumWithName(String name) {
        if (StrUtil.isNotBlank(name)) {
            for (BindTypeEnum bindTypeEnum : values()) {
                if (StrUtil.equals(bindTypeEnum.getName(), name)) {
                    return bindTypeEnum;
                }
            }
        }
        return null;
    }
}
