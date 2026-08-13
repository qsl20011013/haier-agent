package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * 开关枚举
 * Created by lishicheng on 2025/5/23
 */
@Getter
public enum StatusValueEnum {
    OPEN( "true", "开启"),
    CLOSE("false", "关闭"),
    START("1", "启动"),
    PAUSE("2", "暂停"),
    ;

    private final String code;
    private final String name;

    StatusValueEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
    
    /** 
     * 根据code获取开关枚举
     * @param code
     * @return com.haier.voice.Enum.SwitchEnum 
     * @author lishicheng
     * @date 2025/5/23 14:15
     */ 
    public static StatusValueEnum acquireStatusValueByCode(String code) {
        if (StrUtil.isNotBlank(code)) {
            for (StatusValueEnum switchEnum : values()) {
                if (StrUtil.equals(switchEnum.getCode(), code)) {
                    return switchEnum;
                }
            }
        }
        return null;
    }
}
