package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.List;

/**
 * 衣物信息及推荐的程序
 * Created by lishicheng on 2025/8/14
 */
@Data
@JsonPropertyOrder({"programNumber", "switchNumber", "needResn", "resnTime", "needAdjustParam"})
public class ProgramRes {
    @JsonPropertyDescription(value = "衣物的脏污程度：['','不脏','脏','很脏'], 默认：''")
    private String dirtyDegree;
    @JsonPropertyDescription(value = "推荐程序的编号；若没有推荐的程序返回-1")
    private Integer programNumber;
//    @JsonPropertyDescription(value = "推荐使用的附加功能开关编号；没有推荐的返回-1")
//    private Integer switchNumber;
    @JsonPropertyDescription(value = "是否需要指定洗涤时间")
    private boolean needResn = false;
    @JsonPropertyDescription(value = "预约时间，严格按照用户的要求，注意区分开始时间还是结束时间")
    private ResnTime resnTime;
    @JsonPropertyDescription(value = "是否需要调整附加功能或者参数，默认：false")
    private boolean needAdjustParam = false;
}
