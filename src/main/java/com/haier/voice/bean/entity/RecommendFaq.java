package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.List;

/**
 * 大模型程序推荐的输出结果
 * Created by lishicheng on 2025/7/28
 */
@Data
@JsonPropertyOrder({"thought", "recommend"})
public class RecommendFaq {
    @JsonPropertyDescription(value = "进行思考，思考过程要简洁")
    private String thought;
    @JsonPropertyDescription(value = "推荐结果")
    private String recommend;
}
