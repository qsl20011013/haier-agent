package com.haier.voice.bean;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * 预约时间参数
 * Created by lishicheng on 2025/8/28
 */
@Data
public class ResnTimeParam {
    @JsonPropertyDescription(value = "{after: 在该时间段之后, front: 在该时间段之前, inside: 在该时间段之内}")
    private String timemark;
    @JsonPropertyDescription(value = "{0: 完成洗涤的时间, 1: 开始洗涤的时间}")
    private int StartOrEnd;
    @JsonPropertyDescription(value = "1: 换算成具体时间点")
    private int timeOrNumber = 1;
    @JsonPropertyDescription(value = "0:今天 1:明天 -1:昨天 2:后天")
    private int intervalDay = 0;
    private int hour;
    private int minute;
}
