package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 筒位置都枚举
 * Created by lishicheng on 2024/7/30
 */
@Getter
public enum UnitIndexEnum {
    UP("upTub", "上筒", "0", "1"),
    DOWN("downTub", "下筒", "1", "2"),
    SINGLE("", "", "0", "");

    private final String code;
    private final String name;
    private final String value;
    private final String statusValue;

    UnitIndexEnum(String code, String name, String value, String statusValue) {
        this.code = code;
        this.name = name;
        this.value = value;
        this.statusValue = statusValue;
    }

    /**
     * 根据code返回筒名称
     * @param code
     * @return com.haier.voice.Enum.UnitIndexEnum
     * @author lishicheng
     * @date 2024/7/30 9:53
     */
    public static UnitIndexEnum acquireEnumByCode(String code, DeviceTypeEnum deviceTypeEnum) {
        // 是否是双筒
        boolean isDoubleUnit = DeviceTypeEnum.classifyDoubleUnit(deviceTypeEnum);
        if (!isDoubleUnit) {
            return SINGLE;
        } else if (StrUtil.isNotBlank(code)) {
            for (UnitIndexEnum unitIndexEnum : values()) {
                if (StrUtil.equals(unitIndexEnum.getCode(), code)) {
                    return unitIndexEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据value获取
     * @param value
     * @param deviceTypeEnum
     * @return com.haier.voice.Enum.UnitIndexEnum
     * @author lishicheng
     * @date 2024/8/15 17:29
     */
    public static UnitIndexEnum acquireEnumByValue(String value, DeviceTypeEnum deviceTypeEnum) {
        // 是否是双筒
        boolean isDoubleUnit = DeviceTypeEnum.classifyDoubleUnit(deviceTypeEnum);
        if (!isDoubleUnit) {
            return SINGLE;
        } else if (StrUtil.isNotBlank(value)) {
            for (UnitIndexEnum unitIndexEnum : values()) {
                if (StrUtil.equals(unitIndexEnum.getValue(), value)) {
                    return unitIndexEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据上报状态获取
     * @param status
     * @param deviceTypeEnum
     * @return com.haier.voice.Enum.UnitIndexEnum
     * @author lishicheng
     * @date 2024/8/15 17:29
     */
    public static UnitIndexEnum acquireEnumByStatus(String status, DeviceTypeEnum deviceTypeEnum) {
        // 是否是双筒
        boolean isDoubleUnit = DeviceTypeEnum.classifyDoubleUnit(deviceTypeEnum);
        if (!isDoubleUnit) {
            return SINGLE;
        } else if (StrUtil.isNotBlank(status)) {
            for (UnitIndexEnum unitIndexEnum : values()) {
                if (StrUtil.equals(unitIndexEnum.getStatusValue(), status)) {
                    return unitIndexEnum;
                }
            }
        }
        return null;
    }
}
