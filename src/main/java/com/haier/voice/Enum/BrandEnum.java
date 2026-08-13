package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 设备品牌枚举
 * Created by lishicheng on 2024/10/14
 */
@Getter
public enum BrandEnum {
    HAIER("1", "海尔"),
    CASARTE("2", "卡萨帝"),
    LEADER("3", "统帅"),
    GE("4", "GE"),
    FPA("5", "FPA");

    private final String value;
    private final String name;

    BrandEnum(String value, String name) {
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
    public static BrandEnum acquireBrandEnumWithValue(String value) {
        if (StrUtil.isNotBlank(value)) {
            for (BrandEnum brandEnum : values()) {
                if (StrUtil.equals(brandEnum.getValue(), value)) {
                    return brandEnum;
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
    public static BrandEnum acquireBrandEnumWithName(String name) {
        if (StrUtil.isNotBlank(name)) {
            for (BrandEnum brandEnum : values()) {
                if (StrUtil.equals(brandEnum.getName(), name)) {
                    return brandEnum;
                }
            }
        }
        return null;
    }
}
