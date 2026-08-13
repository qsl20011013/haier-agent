package com.haier.voice.Enum;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * 提示信息枚举
 * Created by lishicheng on 2025/5/24
 */
@Getter
public enum MessageEnum {
    ZERO("0", "无"),
    ONE("1", "衣服已洗完"),
    TWO("2", "衣服已洗干"),
    THREE("3", "液体洗涤剂用完"),
    FOUR("4", "柔顺剂用完"),
    FIVE("5", "架干燥使用说明"),
    SIX("6", "请关闭抽屉门"),
    SEVEN("7", "称重完成，请在分配器盒内加入适量洗衣粉"),
    EIGHT("8", "筒内温度过高，不能开门"),
    NINE("9", "筒内水位过高，不能开门"),
    TEN("10", "泡沫过多正进行消泡处理"),
    ELEVEN("11", "消毒剂用完"),
    TWELVE("12", "负离子已完成"),
    THIRTEEN("13", "液体洗涤剂、柔顺剂用完"),
    FOURTEEN("14", "排水过滤器需要清洗"),
    FIFTEEN("15", "烘干过滤器需要清洗"),
    SIXTEEN("16", "不满足开门条件，不能开门"),
    SEVENTEEN("17", "请使用筒自洁程序，进行筒内清洁"),
    EIGHTEEN("18", "门被打开，远程控制功能失效"),
    NINETEEN("19", "程序已运行达到指定周期,请清理排水过滤器"),
    TWENTY("20", "干洗叫单提醒"),
    TWENTY_ONE("21", "使用普通洗涤剂"),
    TWENTY_TWO("22", "使用浓缩洗涤剂"),
    ;

    private final String code;
    private final String desc;

    MessageEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 根据number获取提示信息枚举
     * @param code
     * @return com.haier.voice.Enum.MessageEnum
     * @author lishicheng
     * @date 2025/5/24 11:59
     */
    public static MessageEnum acquireMessageEnumByNumber(String code) {
        if (StringUtils.isNotBlank(code)) {
            for (MessageEnum messageEnum : values()) {
                if (StringUtils.equals(messageEnum.code, code)) {
                    return messageEnum;
                }
            }
        }
        return null;
    }
}
