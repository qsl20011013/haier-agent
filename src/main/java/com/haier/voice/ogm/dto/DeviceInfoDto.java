package com.haier.voice.ogm.dto;

import cn.hutool.json.JSONObject;
import com.haier.voice.Enum.BindTypeEnum;
import com.haier.voice.Enum.BrandEnum;
import com.haier.voice.Enum.DeviceTypeEnum;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 设备信息
 * Created by lishicheng on 2025/5/22
 */
@Data
public class DeviceInfoDto {
    private String typeId;
    /**
     * 型号名
     */
    private String model;
    /**
     * 设备类型：1-> 波轮；2-> 双波轮；3->滚筒；4-> 双滚筒；5-> 干衣机；6-> 融合；7-> 叠拼；
     */
    private DeviceTypeEnum type;
    /**
     * 系列
     */
    private String series;
    /**
     * 品牌：1海尔，2卡萨帝，3统帅，4GE
     */
    private BrandEnum brand;
    /**
     * APP绑定类型：1按键式 2触屏式 3智能互联
     */
    private BindTypeEnum bindType;
    /**
     * 成品编码
     */
    private String productCode;
    /**
     * 设备支持的标签列表
     */
    private List<String> supportLabel;
    /**
     * 筒容量 {unitIndex: value}
     */
    private Map<String, Integer> capacity;
    /**
     * 自适配中的特殊程序，多个程序公用一个code 比如云程序 {unitIndex: {code:name}}
     */
    private Map<String, Map<String, String>> specialProgram;
    /**
     * 设备状态定义 {unitIndex: {value:code}}
     */
    private Map<String, Map<String, String>> deviceStatus;
    /**
     * 运行阶段 {unitIndex: {code:"", value: Object}}
     */
    private JSONObject cyclePhase;
}
