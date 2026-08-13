package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * 预约时间参数
 * Created by lishicheng on 2025/8/28
 */
@Data
@JsonPropertyOrder({"startOrEnd", "intervalDay", "hour", "minute"})
public class ResnTime {
    @JsonPropertyDescription(value = "{0: 完成的时间, 1: 开始的时间}")
    private int startOrEnd;
    @JsonPropertyDescription(value = "0:今天 1:明天 -1:昨天 2:后天")
    private int intervalDay = 0;
    @JsonPropertyDescription(value = "开始或完成的时间：小时")
    private int hour;
    @JsonPropertyDescription(value = "开始或完成的时间：分钟")
    private int minute;
}
