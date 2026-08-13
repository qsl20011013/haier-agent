package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 设备类型枚举
 * Created by lishicheng on 2024/7/12
 */
@Getter
public enum DeviceTypeEnum {
    PULSATOR("pulsator", "1", "04", "洗衣机", "单波轮洗衣机"),
    DOUBLE_PULSATOR("pulsator", "2", "04", "洗衣机", "双波轮洗衣机"),
    ROLLER("roller", "3", "05", "洗衣机", "单滚筒洗衣机"),
    DOUBLE_ROLLER("roller", "4", "05", "洗衣机", "双滚筒洗衣机"),
    DRYER("dryer", "5", "31", "干衣机", "干衣机"),
    NEUTRON_ROLLER("FoldSpeller", "6", "05", "洗衣机", "中子型号洗衣机"),
    FOLD_SPELLER("FoldSpeller", "7", "05", "洗衣机", "叠拼型号滚筒洗衣机"),
    DISH("", "9", "0a", "洗碗机", "洗碗机");

    private final String code;
    private final String value;
    private final String symbol;
    private final String name;
    private final String description;

    DeviceTypeEnum(String code, String value, String symbol, String name, String description) {
        this.code = code;
        this.value = value;
        this.symbol = symbol;
        this.name = name;
        this.description = description;
    }

    /**
     * 根据typeId的第17-18位字符判断类型
     * @param typeId
     * @return com.haier.voice.Enum.DeviceTypeEnum
     * @author lishicheng
     * @date 2024/8/9 11:12
     */
    public static DeviceTypeEnum acquireDeviceTypeFromSymbol(String typeId) {
        String symbol = StrUtil.sub(typeId, 16, 18);
        for (DeviceTypeEnum deviceTypeEnum : values()) {
            if (StrUtil.equals(deviceTypeEnum.getSymbol(), symbol)) {
                return deviceTypeEnum;
            }
        }
        return null;
    }

    /**
     * 判断这个型号是否是双筒设备
     * @param deviceTypeEnum 设备类型标识
     * @return boolean
     * @author lishicheng
     * @date 2024/7/12 10:53
     */
    public static boolean classifyDoubleUnit(DeviceTypeEnum deviceTypeEnum) {
        // 判断设备是否为双筒设备
        boolean ifDoubleUnit = false;
        if (deviceTypeEnum != null) {
            if (deviceTypeEnum == DOUBLE_PULSATOR || deviceTypeEnum == DOUBLE_ROLLER
                    || deviceTypeEnum == NEUTRON_ROLLER || deviceTypeEnum == FOLD_SPELLER) {
                ifDoubleUnit = true;
            }
        }
        return ifDoubleUnit;
    }

    /**
     * 根据value获取枚举
     * @param value 设备类型标识
     * @return com.haier.voice.Enum.DeviceTypeEnum
     * @author lishicheng
     * @date 2024/10/14 17:10
     */
    public static DeviceTypeEnum acquireEnumFromValue(String value) {
        if (StrUtil.isNotBlank(value)) {
            for (DeviceTypeEnum deviceTypeEnum : values()) {
                if (StrUtil.equals(deviceTypeEnum.getValue(), value)) {
                    return deviceTypeEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据描述获取枚举
     * @param desc 设备类型描述
     * @return com.haier.voice.Enum.DeviceTypeEnum
     * @author lishicheng
     * @date 2024/10/16 9:44
     */
    public static DeviceTypeEnum acquireEnumFromDesc(String desc) {
        if (StrUtil.isNotBlank(desc)) {
            for (DeviceTypeEnum deviceTypeEnum : values()) {
                if (StrUtil.equals(deviceTypeEnum.getDescription(), desc)) {
                    return deviceTypeEnum;
                }
            }
        }
        return null;
    }
}
