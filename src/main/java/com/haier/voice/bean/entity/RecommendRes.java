package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * 衣物信息及推荐的程序
 * Created by lishicheng on 2025/8/14
 */
@Data
@JsonPropertyOrder({"programNumber", "switchNumber"})
public class RecommendRes {
    @JsonPropertyDescription(value = "推荐程序的编号；若没有推荐的程序返回-1")
    private Integer programNumber;
    @JsonPropertyDescription(value = "推荐使用的附加功能开关编号；没有推荐的返回-1")
    private Integer switchNumber;
    @JsonPropertyDescription(value = "用户是否需要调整参数，默认：false")
    private boolean adjustParam = false;
}
