package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 参数枚举
 * Created by lishicheng on 2024/8/6
 */
@Getter
public enum ParamEnum {
    RINSE_TIMES("rinseTimes", "漂洗次数", "rinseTimesDefault", "rinseTimesScope","次"),
    SPIN_SPEED("spinSpeed", "脱水转速", "spinSpeedDefault", "spinSpeedScope", "转"),
    WASH_TEMP("washTemp", "洗涤温度", "washTempDefault", "washTempScope", "度"),
    RUN_TIME("runTime", "运行时间", "defaultRunTime", "", "分钟"),
    DRYER_TEMP_LEVEL("dryerTempLevel", "烘干温度等级", "dryerTempLevelDefault", "dryerTempLevelScope", "级"),
    DRYER_LEVEL("dryerLevel", "干燥度", "dryerLevelDefault", "dryerLevelScope", ""),
    DRYER_TIME("dryerTime", "烘干时间", "dryerTimeDefault", "dryerTimeScope", "分钟"),
    MAIN_WASH_TIME("mainWashTime", "主洗时间", "mainWashTimeDefault", "mainWashTimeScope", "分钟"),
    WATER_LEVEL("waterLevel", "水位", "waterLevelDefault", "waterLevelScope", "档"),
    WATER_FLOW_LEVEL("waterFlowLevel", "水流强度", "waterFlowLevelDefault", "waterFlowLevelScope", "档"),
    RESN_TIME("resnTime", "预约时间", "", "", ""),
    ;

    private final String code;
    private final String name;
    private final String defaultCode;
    private final String scopeCode;
    private final String term;

    ParamEnum(String code, String name, String defaultCode, String scopeCode, String term) {
        this.code = code;
        this.name = name;
        this.defaultCode = defaultCode;
        this.scopeCode = scopeCode;
        this.term = term;
    }

    /**
     * 根据参数code获取参数枚举
     * @param code
     * @return com.haier.voice.Enum.ParamEnum
     * @author lishicheng
     * @date 2024/8/6 20:39
     */
    public static ParamEnum acquireParamEnum(String code) {
        if (code != null) {
            for (ParamEnum paramEnum : ParamEnum.values()) {
                if (StrUtil.equals(code, paramEnum.getCode())) {
                    return paramEnum;
                }
            }
        }
        return null;
    }
}
