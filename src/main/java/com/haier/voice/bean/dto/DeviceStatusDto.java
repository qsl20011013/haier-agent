package com.haier.voice.bean.dto;

import com.haier.voice.Enum.*;
import lombok.Data;

import java.util.Map;

/**
 * 设备状态
 * Created by lishicheng on 2025/5/23
 */
@Data
public class DeviceStatusDto {
    /**
     * 开关机状态 1:开 0：关
     */
    private StatusValueEnum powerOnOff;
    /**
     * 筒位置选择
     */
    private UnitIndexEnum displayInterface;
    /**
     * 程序选择 unitIndex, code
     */
    private Map<String, String> laundryCycle;
    /**
     * 程序模式 unitIndex: value
     */
    private Map<String, WashTypeEnum> serverMode;
}
