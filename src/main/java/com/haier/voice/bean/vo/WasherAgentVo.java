package com.haier.voice.bean.vo;

import lombok.Data;

/**
 * 智能体的输出
 * Created by lishicheng on 2025/8/4
 */
@Data
public class WasherAgentVo {
    /**
     * 用户id
     */
    private String userId;
    /**
     * 客户端id
     */
    private String clientId;
    /**
     * 会话id
     */
    private String sessionId;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 是否有思考内容
     */
    private boolean thinkBool = false;
    /**
     * 只显示、不播报的内容
     */
    private String thinkText;
    /**
     * 思考内容的序号 从1开始，1、2、 -10000标识空文本
     */
    private int thinkIndex;
    /**
     * 思考内容结束
     */
    private boolean thinkLast = false;
    /**
     * 是否有播报内容
     */
    private boolean reciteBool = false;
    /**
     * 播报内容
     */
    private String reciteText;
    /**
     * 播报内容的序号 从1开始，1、2、3 -10000标识空文本
     */
    private int reciteIndex;
    /**
     * 播报内容结束
     */
    private boolean reciteLast = false;
    /**
     * 扩展字段 控制指令等
     */
    private String exts;
}
