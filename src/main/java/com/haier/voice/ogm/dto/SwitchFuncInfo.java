package com.haier.voice.ogm.dto;

import lombok.Data;

/**
 * 开关功能信息
 * Created by lishicheng on 2025/7/1
 */
@Data
public class SwitchFuncInfo {
    /**
     * 名称
     */
    private String name;
    /**
     * 编号
     */
    private Integer number;
    /**
     * 是否可调
     */
    private boolean changeable;
    /**
     * 默认值
     */
    private boolean defaultValue;
}
