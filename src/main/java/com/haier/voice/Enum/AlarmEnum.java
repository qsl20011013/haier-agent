package com.haier.voice.Enum;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 告警信息枚举
 * Created by lishicheng on 2024/12/21
 */
@Getter
public enum AlarmEnum {
    /**
     * 设备报警代码、播报语料对应关系
     */
    E0("E0", "E0", "其他报警(E0)", Arrays.asList("otherAlarm", "otherAlarmUP", "otherAlarmDN")),

    E1("E1", "E1", "排水异常(E1)", Arrays.asList("drainErr", "drainErrUP", "drainErrDN")),

    E2_0("E2", "E2", "门锁锁门异常(E2)", Arrays.asList("doorLockFail", "doorLockFailUP", "doorLockFailDN")),
    E2_1("E2", "E2", "门锁解锁异常(E2)", Arrays.asList("doorUnlockFail", "doorUnlockFailUP", "doorUnlockFailDN")),

    E4_0("E4", "E4", "进水异常(E4)", Arrays.asList("inWaterErr", "inWaterErrUP", "inWaterErrDN")),
    E4_1("E4", "E4", "干烧（加热时水位偏低）(E4)", Arrays.asList("dryHeatingAlarm", "dryHeatingAlarmUP", "dryHeatingAlarmDN")),
    E4_2("E4", "E4", "洗涤时水位偏低(E4)", Arrays.asList("waterOverLowAlarm", "waterOverLowAlarmUP", "waterOverLowAlarmDN")),

    E5("E5", "E5", "排空筒内水异常(E5)", Collections.singletonList("innerDrainErr")),

    E8_0("E8", "E8", "异常高水位（洗涤、漂洗）(E8)", Arrays.asList("waterOverHighAlarm", "waterOverHighAlarmUP", "waterOverHighAlarmDN")),
    E8_1("E8", "E8", "水位异常（水位达到溢水水位）(E8)", Arrays.asList("waterLevelAlarm", "waterLevelAlarmUP", "waterLevelAlarmDN")),

    E12("E12", "E12", "烘干水位异常(E12)", Arrays.asList("dryWaterLevelAlarm", "dryWaterLevelAlarmUP", "dryWaterLevelAlarmDN")),

    EB("EB", "EB", "主继电器粘连(Eb)", Arrays.asList("mainRelayAdhesion", "mainRelayAdhesionUP", "mainRelayAdhesionDN")),
    EC("EC", "EC", "无上电信号(Ec)", Arrays.asList("noPowerOnSignal", "noPowerOnSignalUP", "noPowerOnSignalDN")),

    EE("EE", "EE", "主控板EEPROM读写错误(EE)", Arrays.asList("mainEEPROMErr", "mainEEPROMErrUP", "mainEEPROMErrDN")),

    E_L("E_L", "E_L", "称重数据错误(E_L)", Arrays.asList("weightErr", "weightErrUP", "weightErrDN")),
    AL_E("AL_E", "AL_E", "烘干超重(AL_E)", Arrays.asList("dryOverweightAlarm", "dryOverweightAlarmUP", "dryOverweightAlarmDN")),

    F0("F0", "F0", "自动投放流量计故障(F0)", Collections.singletonList("autoFlowmeterErr")),

    F3("F3", "F3", "温度传感器故障(F3)", Arrays.asList("tempSensorErr", "tempSensorErrUP", "tempSensorErrDN")),
    F4("F4", "F4", "水加热断开(F4)", Arrays.asList("waterHeatingErr", "waterHeatingErrUP", "waterHeatingErrDN")),

    F7_0("F7", "F7", "霍尔故障(F7)", Arrays.asList("hallErr", "hallErrUP", "hallErrDN")),
    F7_1("F7", "F7", "速度错误(F7)", Arrays.asList("rpmErr", "rpmErrUP", "rpmErrDN")),
    F7_2("F7", "F7", "电压过高(F7)", Arrays.asList("voltageHighAlarm", "voltageHighAlarmUP", "voltageHighAlarmDN")),
    F7_3("F7", "F7", "电压过低(F7)", Arrays.asList("voltageLowAlarm", "voltageLowAlarmUP", "voltageLowAlarmDN")),
    F7_4("F7", "F7", "DD电机NTC故障(F7)", Arrays.asList("ddMotorNTCErr", "ddMotorNTCErrUP", "ddMotorNTCErrDN")),
    F7_5("F7", "F7", "电机定子高温保护(F7)", Arrays.asList("motorStatorHighTempProtection", "motorStatorHighTempProtectionUP", "motorStatorHighTempProtectionDN")),
    F7_6("F7", "F7", "电流检测电路故障(F7)", Arrays.asList("currentSensingCircuitErr", "currentSensingCircuitErrUP", "currentSensingCircuitErrDN")),
    F7_7("F7", "F7", "过流(F7)", Arrays.asList("overcurrentAlarm", "overcurrentAlarmUP", "overcurrentAlarmDN")),
    F7_8("F7", "F7", "IPM故障(F7)", Arrays.asList("ipmErr", "ipmErrUP", "ipmErrDN")),
    F7_9("F7", "F7", "缺相保护(F7)", Arrays.asList("phaseBreakProtection", "phaseBreakProtectionUP", "phaseBreakProtectionDN")),
    F7_10("F7", "F7", "启动失败(F7)", Arrays.asList("launchFailed", "launchFailedUP", "launchFailedDN")),

    F9_0("F9", "F9", "进风口传感器故障(F9)", Arrays.asList("inAirSensorErr", "inAirSensorErrUP", "inAirSensorErrDN")),
    F9_1("F9", "F9", "冷凝传感器故障(F9)", Arrays.asList("condenserSensorErr", "condenserSensorErrUP", "condenserSensorErrDN")),

    FA("FA", "FA", "水位传感器异常(FA)", Arrays.asList("waterLevelSensorErr", "waterLevelSensorErrUP", "waterLevelSensorErrDN")),

    FB("FB", "FB", "漏水报警(Fb)", Arrays.asList("waterLeakageAlarm", "waterLeakageAlarmUP", "waterLeakageAlarmDN")),

    FC("FC", "FC", "与显示按键通讯故障(Fc)", Arrays.asList("displayBoardCommErr", "displayBoardCommErrUP", "displayBoardCommErrDN")),
    FC0("FC0", "FC", "总线通讯报警(FC0)", Collections.singletonList("busCommErr")),
    FC1("FC1", "FC", "与电机驱动模块通讯故障(FC1)", Arrays.asList("motorDriverCommErr", "driverCommErrUP", "driverCommErrDN")),
    FC1B("FC1B", "FC", "显示板与扩展板通讯异常(FC1B)", Collections.singletonList("expBoardCommErr")),
    FC2("FC2", "FC", "与电源驱动模块通讯故障(FC2)", Arrays.asList("driverCommErrDN", "powerDriverCommErr", "fcBoardCommErrUP", "fcBoardCommErrDN")),
    FC3("FC3", "FC", "烘干驱动模块通讯异常(FC3)", Arrays.asList("dryDriverCommErr", "dryDriverCommErrUP", "dryDriverCommErrDN")),
    FC4("FC4", "FC", "净水洗驱动板通讯故障(FC4)", Arrays.asList("purificationDriverCommErr", "purificationDriverCommErrUP", "purificationDriverCommErrDN")),
    FC5("FC5", "FC", "与MU模块通讯异常(FC5)", Arrays.asList("muCommErr", "wpCommErrUP", "wpCommErrDN")),
    FC6("FC6", "FC", "FU风机驱动板通信故障(FC6)", Arrays.asList("fanDriverCommErr", "subIdDuplicateAlarmUP", "subIdDuplicateAlarmDN")),
    FC7("FC7", "FC", "RFID模块通信故障(FC7)", Collections.singletonList("rfidCommErr")),
    FCU("FCU", "FC", "UI与WP通讯异常告警(FCU)", Collections.singletonList("wpCommErr")),

    FD_0("FD", "FD", "烘干继电器故障(Fd)", Arrays.asList("heaterRelayErr", "heaterRelayErrUP", "heaterRelayErrDN")),
    FD_1("FD", "FD", "烘干加热管故障(Fd)", Arrays.asList("heaterErr", "heaterErrUP", "heaterErrDN")),
    FE("FE", "FE", "风机故障(FE)", Arrays.asList("fanErr", "fanErrUP", "fanErrDN")),

    FH("FH", "FH", "无线模块配置失败(FH)", Collections.singletonList("wifiCfgFailed")),

    Unb("Unb", "Unb", "脱水时分布不平衡(Unb)", Arrays.asList("spinUnbalanceAlarm", "spinUnbalanceAlarmUP", "spinUnbalanceAlarmDN"));

    private final String alarmName;
    private final String alarmType;
    private final String alarmDesc;
    private final List<String> alarmCodeList;

    AlarmEnum(String alarmName, String alarmType, String alarmDesc, List<String> alarmCodeList) {
        this.alarmName = alarmName;
        this.alarmType = alarmType;
        this.alarmDesc = alarmDesc;
        this.alarmCodeList = alarmCodeList;
    }

    /**
     * 根据故障代码获取报警枚举
     *
     * @param alarmCode 故障报警代码
     * @return com.haier.master.enums.AlarmEnum
     * @author weihp
     * @date 2022/7/27 16:37
     **/
    public static AlarmEnum acquireAlarmEnum(String alarmCode) {
        if (StringUtils.isNotBlank(alarmCode)) {
            for (AlarmEnum alarmEnum : AlarmEnum.values()) {
                List<String> alarmCodeList = alarmEnum.getAlarmCodeList();
                if (alarmCodeList.contains(alarmCode)) {
                    return alarmEnum;
                }
            }
        }
        return null;
    }
}
