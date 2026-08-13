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
@JsonPropertyOrder({"thought", "isExist", "videoId"})
public class RecommendVideo {
    @JsonPropertyDescription(value = "进行简单思考")
    private String thought;
    @JsonPropertyDescription(value = "是否有与用户问题相关的指导视频，默认：false")
    private boolean isExist = false;
    @JsonPropertyDescription(value = "视频编号，默认为-1")
    private Integer videoId;
}
