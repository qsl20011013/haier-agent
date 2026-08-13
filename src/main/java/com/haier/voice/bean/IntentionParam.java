package com.haier.voice.bean;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 多意图参数
 * Created by lishicheng on 2025/7/30
 */
@Data
public class IntentionParam {
    /**
     * 意图
     */
    private String intention;
    /**
     * 桶位置
     */
    private String unitIndex;
    /**
     * 衣服信息
     */
    private List<ClothesParam> clothesParameters = new ArrayList<>();
    /**
     * 是否只调参数
     */
    private String ifOnlyAdjustingParam = "0";
    /**
     * 洗衣机调节参数
     */
    private WashingParam washingParameters;

}
