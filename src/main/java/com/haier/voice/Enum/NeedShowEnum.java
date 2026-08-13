package com.haier.voice.Enum;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.haier.voice.cache.DataCache;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

/**
 * Created by 21033494 on 2025/11/13
 */
@Slf4j
@Getter
public enum NeedShowEnum {
    NO("-1", "不支持"),
    ZERO("0", "只播报"),
    ONE("1", "显示标签+控制"),
    TWO("2", "不显示标签+控制"),
    ;
    private final String code;
    private final String desc;

    NeedShowEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static NeedShowEnum getNeedShowEnumByCode(String code) {
        if (StrUtil.isNotBlank(code)) {
            for (NeedShowEnum needShowEnum : values()) {
                if (StrUtil.equals(code, needShowEnum.getCode())) {
                    return needShowEnum;
                }
            }
        }
        return NO;
    }

    public static NeedShowEnum getNeedShowByDevice(String productCode, String appVersion, String deviceId) {
        // 参数校验
        if (StrUtil.isBlank(productCode) || StrUtil.isBlank(appVersion) || StrUtil.isBlank(deviceId)) {
            log.warn("设备参数为空, productCode: {}, appVersion: {}, deviceId: {}", productCode, appVersion, deviceId);
            return NO;
        }
        if (!DataCache.needShowJsonObject.containsKey(productCode)) {
            return NO;
        }
        String needShow = DataCache.needShowJsonObject.getJSONObject(productCode).getStr("needShow");
        JSONObject macWhite = DataCache.needShowJsonObject.getJSONObject(productCode).getJSONObject("macWhite");
        JSONArray versionWhiteList = DataCache.needShowJsonObject.getJSONObject(productCode).getJSONArray("versionWhite");
        if (macWhite != null && !macWhite.isEmpty()) {
            if (macWhite.containsKey(deviceId)) {
                return getNeedShowEnumByCode(macWhite.getStr(deviceId));
            } else {
                return NO;
            }
        }
        if (!versionWhiteList.isEmpty()) {
            // 判断版本号是否在配置范围
            for (Object o : versionWhiteList) {
                JSONObject versionWhite = (JSONObject) o;
                boolean haveMinVersion = versionWhite.containsKey("minimum") && StrUtil.isNotBlank(versionWhite.getStr("minimum"));
                boolean haveMaxVersion = versionWhite.containsKey("maximum") && StrUtil.isNotBlank(versionWhite.getStr("maximum"));
                boolean greaterMin = StrUtil.compareVersion(appVersion, versionWhite.getStr("minimum")) >= 0;
                boolean lessMax = StrUtil.compareVersion(appVersion, versionWhite.getStr("maximum")) <= 0;
                if (haveMinVersion && haveMaxVersion) {
                    if (greaterMin && lessMax) {
                        return getNeedShowEnumByCode(versionWhite.getStr("needShow"));
                    }
                } else if (haveMinVersion) {
                    if (greaterMin) {
                        return getNeedShowEnumByCode(versionWhite.getStr("needShow"));
                    }
                } else if (haveMaxVersion) {
                    if (lessMax) {
                        return getNeedShowEnumByCode(versionWhite.getStr("needShow"));
                    }
                }
            }
            return NO;
        }
        return getNeedShowEnumByCode(needShow);
    }
}
