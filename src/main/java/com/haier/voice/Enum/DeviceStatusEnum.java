package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 自适配中定义的数据列表
 * Created by lishicheng on 2024/7/13
 */
@Getter
public enum DeviceStatusEnum {
    POWER_ON("5", "开机"),
    SHUTDOWN("6", "关机"),
    ChILD_LOCK("7", "童锁"),
    REMAIN_STAND("13", "剩余待机时间"),
    RUNNING_MODE("20", "启动/暂停"),
    DOOR_LOCK("21", "门锁"),
    LAUNDRY_CYCLE("34", "程序选择"),
    CYCLE_PHASE("35", "程序运行阶段"),
    REMAIN_TIME_HH("36", "剩余时间-小时"),
    REMAIN_TIME_MM("37", "剩余时间-分钟"),
    MESSAGE("43", "提示信息"),
    WASH_TEMP("49", "洗涤温度"),
    RINSE_TIMES("50", "漂洗次数"),
    SPIN_SPEED("52", "脱水转速"),
    MAIN_WASH_TIME("53", "主洗时间"),
    AIR_DRY("55", "风干"),
    HIGH_WATER_LEVEL("56", "高水位"),
    NOT_IRON("57", "免熨烫"),
    STRONG("59", "超净洗"),
    SAVE_ENERGY("60", "节能洗"),
    SOAK_WASH("61", "浸泡洗"),
    SPEED("63", "加速洗"),
    NIGHT_WASH("64", "夜间洗"),
    SPECIAL_STAINS("65", "特渍"),
    AUTO_SOFTENER("66", "柔顺剂自动投放开启"),
    AUTO_DETERGENT("68", "洗涤剂自动投放开启"),
    AUTO_DISINFECTANT("70", "消毒剂自动投放开启"),
    STRONG2("72", "强力去污"),
    WATER_LEVEL("83", "波轮洗衣机水位参数设定"),
    WATER_KEEP("87", "留水"),
    DRYER_TEMP_LEVEL("138", "烘干温度等级"),
    DRYER_LEVEL("139", "干燥程度"),
    ANTI_ALLERGY("178", "防过敏"),
    UV("216", "紫外杀菌"),
    PROGRAM_CLASS("248", "程序类别"),
    WATER_FLOW_LEVEL("249", "波轮洗衣机水流强度或者洗涤强度的设定"),
    REMOTE_CONTROL("261", "远程控制"),
    DRY_TIME("268", "烘干时间"),
    DRY_TIME2("280", "烘干时间"),
    DISPLAY_INTERFACE("288", "当前筒显示位置"),
    REMAIN_SOFTENER("290", "柔顺剂余量状态"),
    REMAIN_DETERGENT("291", "洗涤剂余量状态"),
    REMOTE_CONTROL1("302", "远程控制"),
    REMOTE_CONTROL2("303", "远程控制"),
    SERVER_MODE_STATUS("314", "程序模式"),
    FRESH_AIR("321", "新风"),
    SERVER_MODE_STATUS2("324", "程序模式"),
    AROMA_CARE("325", "香护"),
    LIGHT_PLASMA("326", "光等离子"),
    REMAIN_STAND_DN("344", "下筒剩余待机时间"),
    ESSENCE_WASH("376", "精华洗"),
    DEEP_HAIR("382", "深度除毛"),
    PRE_WASHING("383", "预洗"),
    DUAL_SOURCE_FAST_HEAT("384", "双源速热"),
    IRON_REMIND("389", "熨烫提醒"),
    CHILD_LOCK_DN("397", "下筒童锁"),
    NIGHT_DRY("409", "夜间烘"),
    PRE_WASH_STAIN("411", "预洗去渍");

    private final String value;
    private final String name;

    DeviceStatusEnum(String value, String name) {
        this.value = value;
        this.name = name;
    }

    /**
     * 查找自适配中设备状态的枚举值
     * @param value 自适配中数据定义的编号值
     * @return com.haier.voice.Enum.DeviceStatusEnum
     * @author lishicheng
     * @date 2024/7/13 14:05
     */
    public static DeviceStatusEnum acquireDeviceStatusEnum(String value) {
        if (StrUtil.isNotBlank(value)) {
            for (DeviceStatusEnum deviceStatusEnum : values()) {
                if (StrUtil.equals(deviceStatusEnum.getValue(), value)) {
                    return deviceStatusEnum;
                }
            }
        }
        return null;
    }

    /**
     * 是否是常用参数
     * @param deviceStatusEnum
     * @return boolean
     * @author lishicheng
     * @date 2025/6/30 15:27
     */
    public static boolean isCommonParam(DeviceStatusEnum deviceStatusEnum) {
        if (deviceStatusEnum != null) {
            return deviceStatusEnum == DeviceStatusEnum.SPIN_SPEED ||
                    deviceStatusEnum == DeviceStatusEnum.WASH_TEMP ||
                    deviceStatusEnum == DeviceStatusEnum.RINSE_TIMES ||
                    deviceStatusEnum == DeviceStatusEnum.DRYER_TEMP_LEVEL ||
                    deviceStatusEnum == DeviceStatusEnum.DRYER_LEVEL ||
                    deviceStatusEnum == DeviceStatusEnum.DRY_TIME ||
                    deviceStatusEnum == DeviceStatusEnum.DRY_TIME2 ||
                    deviceStatusEnum == DeviceStatusEnum.MAIN_WASH_TIME ||
                    deviceStatusEnum == DeviceStatusEnum.WATER_LEVEL ||
                    deviceStatusEnum == DeviceStatusEnum.WATER_FLOW_LEVEL;
        }
        return false;
    }

    /**
     * 是否是程序的功能开关
     * @param deviceStatusEnum
     * @return boolean
     * @author lishicheng
     * @date 2025/7/1 13:44
     */
    public static boolean isImportant(DeviceStatusEnum deviceStatusEnum) {
        if (deviceStatusEnum != null) {
            return deviceStatusEnum == DeviceStatusEnum.POWER_ON ||
                    deviceStatusEnum == DeviceStatusEnum.RUNNING_MODE ||
                    deviceStatusEnum == DeviceStatusEnum.LAUNDRY_CYCLE ||
                    deviceStatusEnum == DeviceStatusEnum.CYCLE_PHASE ||
                    deviceStatusEnum == DeviceStatusEnum.PROGRAM_CLASS ||
                    deviceStatusEnum == DeviceStatusEnum.DISPLAY_INTERFACE ||
                    deviceStatusEnum == DeviceStatusEnum.SERVER_MODE_STATUS ||
                    deviceStatusEnum == DeviceStatusEnum.SERVER_MODE_STATUS2;
        }
        return false;
    }
}
