package com.haier.voice.bean;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * NLP的参数
 * Created by lishicheng on 2025/7/30
 */
@Data
public class NlpParam {
    /**
     * 语音版本号
     */
    private String appVersion;
    /**
     * 语料
     */
    private String userQuery;
    /**
     * 意图
     */
    private String intention;
    /**
     * 单桶：0
     * 双子：0-上桶；1-下桶
     * 双波轮：1-大桶；0-小桶
     * 四筒：0上筒，1下筒，2左筒，3右筒"
     */
    private String unitIndex;
    /**
     * 场景标志 回复是-1；回复否-0；其他-空
     */
    private String sceneConfirm = "";
    /**
     * 是否只调参数 1是，0否
     */
    private String ifOnlyAdjustingParam = "0";
    /**
     * 衣服信息
     */
    private List<ClothesParam> clothesParameters = new ArrayList<>();
    /**
     * 洗衣机调节参数
     */
    private WashingParam washingParameters = new WashingParam();
    /**
     * 多意图参数
     */
    private List<IntentionParam> intentionParams;
}
