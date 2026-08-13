package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * 调节参数
 * Created by lishicheng on 2025/9/1
 */
@Data
@JsonPropertyOrder({"paramCode", "paramValue"})
public class AdjustParam {
    @JsonPropertyDescription(value = "需要调整的参数code")
    private String paramCode;
    @JsonPropertyDescription(value = "调整后的参数值，不要带有单位")
    private String paramValue;
}
