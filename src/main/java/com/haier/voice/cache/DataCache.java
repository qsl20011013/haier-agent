package com.haier.voice.cache;

import cn.hutool.json.JSONObject;
import com.haier.voice.bean.dto.VideoInfoDto;
import com.haier.voice.mbg.model.FaqProgramInfo;
import com.haier.voice.ogm.dto.DeviceInfoDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 将自适配中的数据进行缓存
 * Created by lishicheng on 2024/7/10
 */
public class DataCache {
    /**
     * 设备信息
     */
    public static ConcurrentHashMap<String, DeviceInfoDto> allDeviceInfoMap = new ConcurrentHashMap<>();
    /**
     * 程序的描述 {number:message}
     */
    public static ConcurrentHashMap<String, FaqProgramInfo> allProgramMap = new ConcurrentHashMap<>();
    /**
     * 设备的描述 {typeId:message}
     */
    public static ConcurrentHashMap<String, String> allDeviceDescriptionMap = new ConcurrentHashMap<>();
    /**
     * 所有附加功能开关的描述 {number:{name:description}}
     */
    public static ConcurrentHashMap<String, Map<String, String>> allSwitchMap = new ConcurrentHashMap<>();
    /**
     * 智慧洗的回复语料 {话术id:话术}
     */
    public static ConcurrentHashMap<String, String> allWisdomCorpusMap = new ConcurrentHashMap<>();
    /**
     * 提示词模板 {typeid:{code:prompt}}
     */
    public static ConcurrentHashMap<String, Map<String, String>> allPromptMap = new ConcurrentHashMap<>();
    /**
     * 大模型的表现形式
     */
    public static JSONObject needShowJsonObject = new JSONObject();
    /**
     * 所有型号的视频信息 {typeid+productCode:{}}
     */
    public static ConcurrentHashMap<String, Map<String, VideoInfoDto>> allVideoInfoMap = new ConcurrentHashMap<>();
}
