package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 运行阶段枚举
 * Created by lishicheng on 2025/8/22
 */
@Getter
public enum CyclePhaseEnum {
    STANDBY("1", "待机中"),
    RESERVATION("2", "预约中"),
    WEIGHING("3", "称重中"),
    WEIGHT_REMINDER("4", "重量提示"),
    WATER_INTAKE("5", "洗涤中"),
    HEATING("6", "洗涤中"),
    SOAK("7", "浸泡中"),
    WASH("8", "洗涤中"),
    DRAINAGE("9", "洗涤中"),
    DEHYDRATION("10", "漂洗中"),
    RINSE_WITH_WATER("11", "漂洗中"),
    RINSE("12", "漂洗中"),
    RINSE_AND_DRAIN("13", "漂洗中"),
    DEHYDRATION2("14", "脱水中"),
    DRY("15", "烘干中"),
    AIR_DRY("16", "风干中"),
    AIR_END("17", "风干结束"),
    COOLING("18", "冷却中"),
    SHAKE_OFF("19", "抖散中"),
    WASH_AND_DRY("20", "烘干中"),
    WASH_DRY_END("21", "程序结束"),
    SHAKE_OFF_END("22", "程序结束"),
    KEEP_WATER("23", "留水中"),
    COLD_WIND("24", "冷风"),
    HEAT("25", "加热"),
    END("26", "程序结束"),
    COLD_WIND1("27", "烘干中"),
    HEAT1("28", "烘干中"),
    HEAT2("29", "烘干中"),
    COLD_WIND2("30", "冷却中"),
    CREASE_RESISTANCE("31", "防皱"),
    SHAKE_OFF2("32", "抖散中"),
    DETERMINE_LOAD("33", "烘干中"),
    NURSING("34", "烘干中/护理中"),
    PRE_DRU("35", "预烘中"),
    AIR_DRY2("36", "风干中"),
    MAINTENANCE("37", "保养中"),
    PRE_WASH_WATER("38", "洗涤中"),
    PRE_WASHING("39", "洗涤中"),
    PRE_WASH_HEATING("40", "洗涤中"),
    PRE_WASHING_DRAINAGE("41", "洗涤中"),
    CLAMP_DETECTION("42", "检测中"),
    FRESH_AIR("43", "新风"),
    FRESH_AIR_END("44", "新风结束"),
    DIRT_INSPECTION("45", "脏污度检查"),
    UNLOCK("46", "解锁"),
    CYLINDER_DRYING("47", "筒干燥"),
    ;

    CyclePhaseEnum(String number, String name) {
        this.number = number;
        this.name = name;
    }

    private final String number;
    private final String name;

    /**
     * 根据编号获取运行阶段名称
     * @param number 上报的运行阶段
     * @return com.haier.voice.Enum.CyclePhaseEnum
     * @author lishicheng
     * @date 2025/8/25 10:21
     */
    public static CyclePhaseEnum getCyclePhaseByNumber(String number) {
        if (StrUtil.isNotBlank(number)) {
            for (CyclePhaseEnum cyclePhaseEnum : values()) {
                if (StrUtil.equals(cyclePhaseEnum.getNumber(), number)) {
                    return cyclePhaseEnum;
                }
            }
        }
        return null;
    }
}
