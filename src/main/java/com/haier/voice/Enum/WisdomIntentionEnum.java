package com.haier.voice.Enum;

import lombok.Getter;

/**
 * 智慧洗的意图枚举
 * Created by lishicheng on 2025/7/30
 */
@Getter
public enum WisdomIntentionEnum {
    MULTI_PURPOSE("MultiPurpose", "多意图"),
    OPEN_DEVICE("openDevice", "开机"),
    CLOSE_DEVICE("closeDevice", "关机"),
    STARTUP("startup", "启动"),
    SUSPEND("suspend", "暂停"),
    WASH_CANCEL("washCancel", "取消洗衣"),
    DRY_CANCEL("dryCancel", "取消烘干"),
    ADD_CLOTHES("addClothes", "中途添衣"),
    TUB_UP("tubChooseUp", "上筒"),
    TUB_LEFT("tubChooseLeft", "左筒"),
    TUB_RIGHT("tubChooseRight", "右筒"),
    TUB_DOWN("tubChooseDown", "下筒"),
    SET_CLOTHES("setCloths", "程序推荐"),
    SET_CLOTHES_STARTUP("setClothsStartUp", "程序推荐并启动"),
    ADJUST_PARAM("adjustParameter", "参数调整"),
    OPEN_STAIN("specialStainsOpen", "打开特渍"),
    OPEN_WATER_RETAIN("waterRetainOpen", "打开留水"),
    OPEN_DRYING("dryingOpen", "打开风干"),
    OPEN_PRE_WASH("preWashOpen", "打开预洗"),
    OPEN_SAVE_ENERGY("saveEnergyOpen", "打开节能"),
    OPEN_SOAK("soakOpen", "打开浸泡"),
    OPEN_LIQUID("liquidWashOpen", "打开液洗"),
    OPEN_NOT_IRON("notIroningOpen", "打开免熨"),
    OPEN_LIGHT_PLASMA("LightPlasmaOpen", "打开光等离子"),
    OPEN_PHOTO_PLASMA("photoPlasmaOpen", "打开阳光净护"),
    OPEN_DEEP_REMOVE("deepHairRemovalOpen", "打开深度除毛"),
    OPEN_ANTI_ALLERGY("antiAllergyOpen", "打开防过敏"),
    OPEN_QUICKEN("quickenOpen", "打开加速"),
    OPEN_UV("UVsterilizationOpen", "打开紫外杀菌"),
    OPEN_DRY("dryOn", "打开烘干"),
    OPEN_ESSENCE("essenceWashOpen", "打开精华洗"),
    OPEN_HIGH_WATER_LEVEL("highWaterLevelOpen", "打开高水位"),
    OPEN_STRONG("strongOpen", "打开超净洗"),
    OPEN_NIGHT_WASH("nightWashOpen", "打开夜间洗"),
    OPEN_DUAL_SOURCE("dualSourceFastHeatingSettingOpen", "打开双源速热"),
    OPEN_NIGHT_DRY("nightDryOpen", "打开夜间烘"),
    OPEN_IRON_REMIND("ironRemindStatusOpen", "打开熨烫提醒"),
    OPEN_FAST_CLEAN("fastCleaningOpen", "打开快洗"),
    OPEN_PRE_STAIN("prewashStainOpen", "打开预洗去渍"),
    OPEN_AROMA("aromaCareStatusOpen", "打开香护"),
    OPEN_KILL_MT("killmtOpen", "打开除菌螨"),
    ;
    private final String code;
    private final String name;

    WisdomIntentionEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
}
