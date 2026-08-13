package com.haier.voice.bean;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

/**
 * 程序参数
 * Created by lishicheng on 2025/7/30
 */
@Data
public class WashingParam {
    @JsonPropertyDescription(value = "水温，也称为洗涤温度，单位为：度")
    private String washTemp;
    @JsonPropertyDescription(value = "脱水转速，单位为：转/分钟")
    private String spinSpeed;
    @JsonPropertyDescription(value = "漂洗次数，单位为：次")
    private String rinseTimes;
    @JsonPropertyDescription(value = "洗涤时间，单位为：分钟")
    private String washTime;
    @JsonPropertyDescription(value = "时间洗，单位为：分钟")
    private String washTimeLimit;
    @JsonPropertyDescription(value = "烘干时间，单位为：分钟")
    private String dryTime;
    @JsonPropertyDescription(value = "脱水时间，单位为：分钟")
    private String spinTime;
    @JsonPropertyDescription(value = "水位高度，单位为：挡/级")
    private String waterLevel;
    @JsonPropertyDescription(value = "烘干温度，冷风|低温|中温|高温")
    private String tempLevel;
    @JsonPropertyDescription(value = "干燥程度，特低|较低|普通|较高|特高|即熨|即穿|储藏|特干")
    private String dryLevel;
//    @JsonPropertyDescription(value = "浸泡时间，单位为：分钟")
//    private String soakTime;
//    @JsonPropertyDescription(value = "调节语音音量")
//    private String voice;
    @JsonPropertyDescription(value = "水流强度")
    private String streamCompetence;
//    @JsonPropertyDescription(value = "烘干的风力等级，数值，默认为空")
//    private String windForceLevel;
    @JsonPropertyDescription(value = "污渍")
    private String stain;
}
