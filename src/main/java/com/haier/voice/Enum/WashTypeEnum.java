package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 洗涤类型枚举
 * Created by lishicheng on 2024/8/7
 */
@Getter
public enum WashTypeEnum {
    WASH("wash", "洗涤", "1", "洗涤", "1", ""),
    DRY("dry", "烘干", "2", "烘干", "2", ""),
    WASH_DRY("washDry", "洗加烘", "3", "洗加烘", "4", ""),
    AIR_WASH("airWash", "空气洗", "4", "空气洗/护理", "3", "2"),
    NURSING("nursing", "护理", "4", "空气洗/护理", "3", "2"),
    SELF_CLEAN("selfClean", "筒自洁", "5", "自清洁", "", ""),
    UPKEEP("upkeep", "保养", "6", "保养", "", "4"),
    WASH_NURSE("washNurse", "洗加护", "7", "洗加护", "5", ""),
    WET_WASH("wetwash", "湿洗", "8", "湿洗", "", ""),
    DIAGNOSIS("diagnosis", "智诊断", "9", "智诊断", "", "");

    private final String code;
    private final String name;
    private final String value;
    private final String description;
    private final String serverModeValue;
    private final String programClass;

    WashTypeEnum(String code, String name, String value, String description, String serverModeValue, String programClass) {
        this.code = code;
        this.name = name;
        this.value = value;
        this.description = description;
        this.serverModeValue = serverModeValue;
        this.programClass = programClass;
    }

    /**
     * 获取洗涤类型
     * @param code
     * @return com.haier.voice.Enum.WashTypeEnum
     * @author lishicheng
     * @date 2024/8/7 14:13
     */
    public static WashTypeEnum acquireWashTypeEnum(String code) {
        if (StrUtil.isNotBlank(code)) {
            for (WashTypeEnum washTypeEnum : WashTypeEnum.values()) {
                if (StrUtil.equals(washTypeEnum.getCode(), code)) {
                    return washTypeEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据编号获取洗涤类型
     * @param value
     * @return com.haier.voice.Enum.WashTypeEnum
     * @author lishicheng
     * @date 2024/8/22 14:59
     */
    public static WashTypeEnum getWashTypeEnum(String value) {
        if (StrUtil.isNotBlank(value)) {
            for (WashTypeEnum washTypeEnum : WashTypeEnum.values()) {
                if (StrUtil.equals(washTypeEnum.getValue(), value)) {
                    return washTypeEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据洗护类型的名字查找洗护类型枚举
     * @param name
     * @return com.haier.voice.Enum.WashTypeEnum
     * @author lishicheng
     * @date 2025/4/18 15:54
     */
    public static WashTypeEnum getWashTypeEnumByName(String name) {
        if (StrUtil.isNotBlank(name)) {
            for (WashTypeEnum washTypeEnum : WashTypeEnum.values()) {
                if (StrUtil.equals(washTypeEnum.getName(), name)) {
                    return washTypeEnum;
                }
            }
        }
        return null;
    }

    /**
     * 根据参数判断洗涤类型
     * @param code
     * @param paramEnum
     * @return com.haier.voice.Enum.WashTypeEnum
     * @author lishicheng
     * @date 2025/1/9 19:03
     */
    public static WashTypeEnum getWashTypeEnumByParam(String code, ParamEnum paramEnum) {
        if (StrUtil.isNotBlank(code)) {
            return acquireWashTypeEnum(code);
        }
        if (paramEnum == null) {
            return null;
        }
        if (paramEnum != ParamEnum.DRYER_TIME &&
                paramEnum != ParamEnum.DRYER_TEMP_LEVEL && paramEnum != ParamEnum.RUN_TIME) {
            return WASH;
        } else {
            return null;
        }
    }

    /**
     * 通过上报的serverModeStatus获取洗护类型
     * @param serverModeValue
     * @return com.haier.voice.Enum.WashTypeEnum
     * @author lishicheng
     * @date 2025/4/9 14:22
     */
    public static WashTypeEnum getWashTypeEnumByServerMode(String serverModeValue) {
        if (StrUtil.isNotBlank(serverModeValue)) {
            for (WashTypeEnum washTypeEnum : WashTypeEnum.values()) {
                if (StrUtil.equals(washTypeEnum.getServerModeValue(), serverModeValue)) {
                    return washTypeEnum;
                }
            }
        }
        return null;
    }

    /**
     * 通过上报的programClass获取洗护类型
     * @param programClassValue
     * @return com.haier.voice.Enum.WashTypeEnum
     * @author lishicheng
     * @date 2025/4/9 14:10
     */
    public static WashTypeEnum getWashTypeEnumByProgramClass(String programClassValue) {
        if (StrUtil.equals(programClassValue, "1") || StrUtil.equals(programClassValue, "3")) {
            return DRY;
        } else {
            for (WashTypeEnum washTypeEnum : WashTypeEnum.values()) {
                if (StrUtil.equals(washTypeEnum.getProgramClass(), programClassValue)) {
                    return washTypeEnum;
                }
            }
            return null;
        }
    }
}
