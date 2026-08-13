package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.List;

/**
 * 调节参数
 * Created by lishicheng on 2025/9/1
 */
@Data
@JsonPropertyOrder({"thought", "haveSuitableSwitch", "switchNumber", "adjustParams"})
public class AdjustSwitchOrParam {
//    @JsonPropertyDescription(value = "进行简单思考，过程要简洁")
//    private String thought;
    @JsonPropertyDescription(value = "是否有合适的附加功能")
    private boolean haveSuitableSwitch;
    @JsonPropertyDescription(value = "推荐使用的附加功能开关编号；没有推荐的返回-1")
    private Integer switchNumber;
    @JsonPropertyDescription(value = "需要调整的参数")
    private List<AdjustParam> adjustParams;
}
