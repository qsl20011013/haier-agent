package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 附加功能开关枚举
 * Created by lishicheng on 2025/7/30
 */
@Getter
public enum AdditionSwitchEnum {
    AIR_DRY("55", "风干", WisdomIntentionEnum.OPEN_DRYING),
    HIGH_WATER_LEVEL("56", "高水位", WisdomIntentionEnum.OPEN_HIGH_WATER_LEVEL),
    NOT_IRON("57", "免熨烫", WisdomIntentionEnum.OPEN_NOT_IRON),
    STRONG("59", "超净洗", WisdomIntentionEnum.OPEN_STRONG),
    SAVE_ENERGY("60", "节能洗", WisdomIntentionEnum.OPEN_SAVE_ENERGY),
    SOAK_WASH("61", "浸泡洗", WisdomIntentionEnum.OPEN_SOAK),
    SPEED("63", "加速洗", WisdomIntentionEnum.OPEN_QUICKEN),
    NIGHT_WASH("64", "夜间洗", WisdomIntentionEnum.OPEN_NIGHT_WASH),
    SPECIAL_STAINS("65", "特渍", WisdomIntentionEnum.OPEN_STAIN),
    STRONG2("72", "强力去污", WisdomIntentionEnum.OPEN_STRONG),
    WATER_KEEP("87", "留水", WisdomIntentionEnum.OPEN_WATER_RETAIN),
    ANTI_ALLERGY("178", "防过敏", WisdomIntentionEnum.OPEN_ANTI_ALLERGY),
    UV("216", "紫外杀菌", WisdomIntentionEnum.OPEN_UV),
    FRESH_AIR("321", "新风", WisdomIntentionEnum.OPEN_NOT_IRON),
    AROMA_CARE("325", "香护", WisdomIntentionEnum.OPEN_AROMA),
    LIGHT_PLASMA("326", "光等离子", WisdomIntentionEnum.OPEN_LIGHT_PLASMA),
    ESSENCE_WASH("376", "精华洗", WisdomIntentionEnum.OPEN_ESSENCE),
    DEEP_HAIR("382", "深度除毛", WisdomIntentionEnum.OPEN_DEEP_REMOVE),
    PRE_WASHING("383", "预洗", WisdomIntentionEnum.OPEN_PRE_WASH),
    DUAL_SOURCE_FAST_HEAT("384", "双源速热", WisdomIntentionEnum.OPEN_DUAL_SOURCE),
    IRON_REMIND("389", "熨烫提醒", WisdomIntentionEnum.OPEN_IRON_REMIND),
    NIGHT_DRY("409", "夜间烘", WisdomIntentionEnum.OPEN_NIGHT_DRY),
    PRE_WASH_STAIN("411", "预洗去渍", WisdomIntentionEnum.OPEN_PRE_STAIN);
    ;
    private final String number;
    private final String name;
    private final WisdomIntentionEnum wisdomIntentionEnum;


    AdditionSwitchEnum(String number, String name, WisdomIntentionEnum wisdomIntentionEnum) {
        this.number = number;
        this.name = name;
        this.wisdomIntentionEnum = wisdomIntentionEnum;
    }

    /**
     * 根据附加功能开关编号获取枚举
     * @param number
     * @return com.haier.voice.Enum.AdditionSwitchEnum
     * @author lishicheng
     * @date 2025/7/30 19:38
     */
    public static AdditionSwitchEnum getAdditionSwitchByNumber(String number) {
        if (StrUtil.isNotBlank(number)) {
            for (AdditionSwitchEnum additionSwitchEnum : values()) {
                if (StrUtil.equals(number, additionSwitchEnum.getNumber())) {
                    return additionSwitchEnum;
                }
            }
        }
        return null;
    }
}
