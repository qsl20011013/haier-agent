package com.haier.voice.bean;

import cn.hutool.json.JSONObject;
import com.haier.voice.bean.dto.DeviceStatusDto;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 洗护智能体入参
 * Created by lishicheng on 2025/7/25
 */
@Data
public class WasherAgentParam {
    /**
     * 客户端ID，不一定是deviceId，和accessToken相对应
     */
    private String clientId;
    /**
     * 优家token，用于做用户验证，和clientId相对应
     */
    private String accessToken;
    /**
     * 流水号
     */
    @NotEmpty
    private String sn;
    /**
     * ASR之后的用户语料
     */
    @NotEmpty
    private String userQuery;
    /**
     * 用户ID
     */
    @NotEmpty
    private String userId;
    /**
     * 设备的typeID，用来确定型号、品类
     */
    @NotEmpty
    private String typeId;
    /**
     * 设备ID
     */
    @NotEmpty
    private String deviceId;
    /**
     * 设备的中文型号名
     */
    private String productName;
    /**
     * 设备的产品编码
     */
    private String productCode;
    /**
     * appVersion
     */
    private String appVersion;
    /**
     * 交互入口：1-音箱等非洗衣机入口设备|2-app|3-洗衣机主控
     */
    @NotEmpty
    private String reqFrom;
    /**
     * 设备状态
     */
    private JSONObject devStatus;
    /**
     * 解析的设备状态
     */
    private DeviceStatusDto parseDevStatus;
    /**
     * 告警信息
     */
    private JSONObject alarm;
    /**
     * 历史信息
     */
    private List<Map<String, String>> history;
}
