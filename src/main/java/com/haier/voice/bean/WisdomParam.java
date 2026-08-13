package com.haier.voice.bean;

import cn.hutool.json.JSONObject;
import lombok.Data;

/**
 * 智慧洗的请求参数
 * Created by lishicheng on 2025/7/30
 */
@Data
public class WisdomParam {
    /**
     * 流水号
     */
    private String sn;
    /**
     * 设备型号ID
     */
    private String typeId;
    /**
     * 设备ID
     */
    private String mac;
    /**
     * 成品编码
     */
    private String productCode;
    /**
     * 语音入口
     */
    private String reqFrom;
    /**
     * 当前设备状态
     */
    private JSONObject devStatus;
    /**
     * 报警状态
     */
    private JSONObject devFault;
    /**
     * NLP解析内容
     */
    private NlpParam nlpParam;
    /**
     * 大模型访问的标识
     */
    private Integer fromAgent = 1;
}
