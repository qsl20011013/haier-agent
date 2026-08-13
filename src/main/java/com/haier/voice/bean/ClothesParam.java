package com.haier.voice.bean;

import lombok.Data;

/**
 * 衣物信息
 * Created by lishicheng on 2025/7/30
 */
@Data
public class ClothesParam {
    /**
     * 洗烘类型
     */
    private String washOrDry;
    /**
     * 材质
     */
    private String cloMaterial;
    /**
     * 衣物类型
     */
    private String cloType;
    /**
     * 所选程序
     */
    private String alias;
    /**
     * 颜色
     */
    private String cloColor;
    /**
     * 数量
     */
    private String number;
    /**
     * 污渍种类
     */
    private String stain;
    /**
     * 脏污度 不脏、脏、很脏
     */
    private String dirtyDegree;
}
