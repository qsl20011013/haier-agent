package com.haier.voice.api;

import lombok.Getter;

/**
 * 接口返回状态码
 * Created by lishicheng on 2021/12/27.
 */
@Getter
public enum ResultCode implements IErrorCode {
    SUCCESS("00000", "操作成功"),
    FAILED("00001", "操作失败"),
    VALIDATE_FAILED("00002", "参数检验失败"),
    FORBIDDEN("00003", "没有相关权限"),
    UNAUTHORIZED("401", "暂未登录或token已经过期");

    private final String retCode;
    private final String retInfo;

    ResultCode(String retCode, String retInfo) {
        this.retCode = retCode;
        this.retInfo = retInfo;
    }
}
