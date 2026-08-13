package com.haier.voice.component;

import cn.hutool.json.JSONObject;
import com.haier.voice.Enum.*;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.bean.dto.DeviceStatusDto;
import com.haier.voice.cache.DataCache;
import com.haier.voice.ogm.dto.DeviceInfoDto;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 数据整合处理
 * Created by lishicheng on 2025/5/22
 */
public class PreprocessMaker {

    public static void handler(WasherAgentParam washerAgentParam) {
        // 整理出可能用到的设备状态
        JSONObject deviceStatus = washerAgentParam.getDevStatus();
        DeviceStatusDto deviceStatusDto = new DeviceStatusDto();
        DeviceInfoDto deviceInfoDto = DataCache.allDeviceInfoMap.get(washerAgentParam.getTypeId());
        // 初始化状态定义
        Map<String, String> laundryCycle = new HashMap<>();
        Map<String, WashTypeEnum> serverMode = new HashMap<>();
        Map<String, Map<String, String>> deviceStatusDef = deviceInfoDto.getDeviceStatus();
        if (deviceStatusDef == null) {
            return;
        }
        for (String unitNumber : deviceStatusDef.keySet()) {
            Map<String, String> deviceStatusDefUnit = deviceStatusDef.get(unitNumber);
            // 开关机状态
            if (deviceStatusDto.getPowerOnOff() != StatusValueEnum.OPEN) {
                deviceStatusDto.setPowerOnOff(switchStatusHandler(DeviceStatusEnum.POWER_ON, deviceStatusDefUnit, deviceStatus));
            }
            // 程序选择状态
            String laundryCycleValue = statusHandler(DeviceStatusEnum.LAUNDRY_CYCLE, deviceStatusDefUnit, deviceStatus);
            if (StringUtils.isBlank(laundryCycleValue)) {
                laundryCycleValue = "0";
            }
            laundryCycle.put(unitNumber, laundryCycleValue);
            // 程序模式
            WashTypeEnum washTypeEnum;
            String programClassCode = statusHandler(DeviceStatusEnum.PROGRAM_CLASS, deviceStatusDefUnit, deviceStatus);
            washTypeEnum = WashTypeEnum.getWashTypeEnumByProgramClass(programClassCode);
            if (washTypeEnum == null) {
                String serverModeCode = statusHandler(DeviceStatusEnum.SERVER_MODE_STATUS2, deviceStatusDefUnit, deviceStatus);
                washTypeEnum = WashTypeEnum.getWashTypeEnumByServerMode(serverModeCode);
                if (washTypeEnum == null) {
                    serverModeCode = statusHandler(DeviceStatusEnum.SERVER_MODE_STATUS, deviceStatusDefUnit, deviceStatus);
                    washTypeEnum = WashTypeEnum.getWashTypeEnumByServerMode(serverModeCode);
                }
            }
            serverMode.put(unitNumber, washTypeEnum);
            // 筒位置选择
            if (deviceStatusDto.getDisplayInterface() == null) {
                String displayInterface = statusHandler(DeviceStatusEnum.DISPLAY_INTERFACE, deviceStatusDefUnit, deviceStatus);
                UnitIndexEnum unitIndexEnum = UnitIndexEnum.acquireEnumByStatus(displayInterface, deviceInfoDto.getType());
                if (unitIndexEnum == null && washTypeEnum != null) {
                    unitIndexEnum = UnitIndexEnum.acquireEnumByValue(unitNumber, deviceInfoDto.getType());
                }
                deviceStatusDto.setDisplayInterface(unitIndexEnum);
            }
        }
        deviceStatusDto.setLaundryCycle(laundryCycle);
        deviceStatusDto.setServerMode(serverMode);
        washerAgentParam.setParseDevStatus(deviceStatusDto);
    }

    /**
     * 解析设备状态的值
     * @param deviceStatusEnum
     * @param deviceStatusDefUnit
     * @param deviceStatus
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/5/24 13:20
     */
    private static String statusHandler(DeviceStatusEnum deviceStatusEnum, Map<String, String> deviceStatusDefUnit, JSONObject deviceStatus) {
        String statusNumber = deviceStatusEnum.getValue();
        String statusValue = "";
        if (deviceStatusDefUnit.containsKey(statusNumber)) {
            String statusCode = deviceStatusDefUnit.get(statusNumber);
            statusValue = deviceStatus.getStr(statusCode);
        }
        return statusValue;
    }

    /**
     * 分析开关状态
     * @param deviceStatusEnum
     * @param deviceStatusDefUnit
     * @param deviceStatus
     * @return com.haier.voice.Enum.SwitchEnum
     * @author lishicheng
     * @date 2025/5/23 16:37
     */
    private static StatusValueEnum switchStatusHandler(DeviceStatusEnum deviceStatusEnum, Map<String, String> deviceStatusDefUnit, JSONObject deviceStatus) {
        String statusValue = statusHandler(deviceStatusEnum, deviceStatusDefUnit, deviceStatus);
        return StatusValueEnum.acquireStatusValueByCode(statusValue);
    }
}
