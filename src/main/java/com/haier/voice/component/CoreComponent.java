package com.haier.voice.component;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.haier.voice.Enum.*;
import com.haier.voice.bean.WasherAgentParam;
import com.haier.voice.bean.dto.VideoInfoDto;
import com.haier.voice.cache.DataCache;
import com.haier.voice.component.utils.MilvusMaker;
import com.haier.voice.mbg.model.FaqProgramInfo;
import com.haier.voice.ogm.dto.DeviceInfoDto;
import com.haier.voice.ogm.dto.SwitchFuncInfo;
import com.haier.voice.ogm.model.DeviceNode;
import com.haier.voice.ogm.model.IncludeRelationship;
import com.haier.voice.ogm.repository.DeviceRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Stream;

/**
 * 关键组件
 * Created by 21033494 on 2025/9/26
 */
@Slf4j
@Component
public class CoreComponent {
    @Autowired
    private MilvusMaker milvusMaker;
    @Autowired
    private DeviceRepository deviceRepository;

    /**
     * 搜索知识库
     * @param question 大模型解析的用户问题
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:31
     */
    public String search(String question, WasherAgentParam washerAgentParam) {
        // 检索
        return milvusMaker.searchQAText(question, washerAgentParam.getProductCode());
    }

    /**
     * 根据洗护类型查询程序
     * @param washTypeList 大模型解析的洗护类型
     * @param washerAgentParam 系统入参
     * @return java.util.List<com.haier.voice.ogm.model.IncludeRelationship>
     * @author 21033494
     * @date 2025/9/26 14:32
     */
    public List<IncludeRelationship> getPrograms(List<String> washTypeList, WasherAgentParam washerAgentParam) {
        String typeId = washerAgentParam.getTypeId();
        List<IncludeRelationship> includeList = new ArrayList<>();
        if (CollectionUtils.isEmpty(washTypeList)) {
            DeviceNode deviceNode = deviceRepository.findPrograms(typeId);
            includeList.addAll(deviceNode.getPrograms());
        } else {
            for (String washType : washTypeList) {
                WashTypeEnum washTypeEnum = WashTypeEnum.getWashTypeEnum(washType);
                // 根据洗护类型 查询该型号的程序
                if (washTypeEnum == null) {
                    continue;
                }
                DeviceNode deviceNode = deviceRepository.findProgramsByWashType(typeId, washTypeEnum.getValue());
                if (deviceNode != null) {
                    includeList.addAll(deviceNode.getPrograms());
                }
            }
        }
        return includeList;
    }

    /**
     * 解析全部运行状态
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/8/22 15:11
     */
    public String allStatus(WasherAgentParam washerAgentParam) {
        Map<String, String> deviceStatusMap = new HashMap<>();
        String typeId = washerAgentParam.getTypeId();
        JSONObject devStatus = washerAgentParam.getDevStatus();
        DeviceInfoDto deviceInfoDto = DataCache.allDeviceInfoMap.get(typeId);
        Map<String, Map<String, String>> deviceStatusDef = deviceInfoDto.getDeviceStatus();
        for (DeviceStatusEnum deviceStatusEnum : DeviceStatusEnum.values()) {
            String deviceStatusNum = deviceStatusEnum.getValue();
            for (String unitIndex : deviceStatusDef.keySet()) {
                UnitIndexEnum unitIndexEnum = UnitIndexEnum.acquireEnumByValue(unitIndex, deviceInfoDto.getType());
                assert unitIndexEnum != null;
                Map<String, String> deviceStatusMapUnit = deviceStatusDef.get(unitIndex);
                if (deviceStatusMapUnit.containsKey(deviceStatusNum)) {
                    String statusCode = deviceStatusMapUnit.get(deviceStatusNum);
                    String statusValue = devStatus.getStr(statusCode);
                    if (deviceStatusEnum == DeviceStatusEnum.REMAIN_DETERGENT || deviceStatusEnum == DeviceStatusEnum.REMAIN_SOFTENER) {
                        // 洗涤剂、柔顺剂余量
                        AutoPutRemainEnum autoPutRemainEnum = AutoPutRemainEnum.acquireAutoPutRemainEnum(statusValue);
                        deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), autoPutRemainEnum.getName());
                    } else if (deviceStatusEnum == DeviceStatusEnum.LAUNDRY_CYCLE) {
                        // 程序选择状态
                        if (StrUtil.equals(statusValue, "0")) {
                            // 空流程
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), "未选择程序");
                        } else {
                            DeviceNode deviceNode = deviceRepository.findIncludeByCode(typeId, statusValue, unitIndexEnum.getValue());
                            List<IncludeRelationship> includeRelationships = deviceNode.getPrograms();
                            IncludeRelationship includeRelationship = includeRelationships.get(0);
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), includeRelationship.getProgramName());
                        }
                    } else if (deviceStatusEnum == DeviceStatusEnum.REMAIN_STAND) {
                        // 剩余待机时间
                        deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), statusValue+"分钟");
                    } else if (deviceStatusEnum == DeviceStatusEnum.REMAIN_STAND_DN) {
                        // 下筒剩余待机时间
                        deviceStatusMap.put(deviceStatusEnum.getName(), statusValue+"分钟");
                    } else if (deviceStatusEnum == DeviceStatusEnum.REMAIN_TIME_HH) {
                        // 剩余时间-小时
                        deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), statusValue+"小时");
                    } else if (deviceStatusEnum == DeviceStatusEnum.REMAIN_TIME_MM) {
                        // 剩余时间-分钟
                        deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), statusValue+"分钟");
                    } else if (deviceStatusEnum == DeviceStatusEnum.RUNNING_MODE) {
                        // 启动暂停状态
                        deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), StrUtil.equals(statusValue, "1") ? "启动" : "暂停");
                    } else if (deviceStatusEnum == DeviceStatusEnum.CYCLE_PHASE) {
                        // 运行阶段状态
                        JSONObject cyclePhaseDef = deviceInfoDto.getCyclePhase();
                        JSONObject cyclePhaseDefUnit = cyclePhaseDef.getJSONObject(unitIndex);
                        JSONObject cyclePhaseDefValue = cyclePhaseDefUnit.getJSONObject("value");
                        String cyclePhaseValue = cyclePhaseDefValue.getStr(statusValue);
                        CyclePhaseEnum cyclePhaseEnum = CyclePhaseEnum.getCyclePhaseByNumber(cyclePhaseValue);
                        if (cyclePhaseEnum != null) {
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), cyclePhaseEnum.getName());
                        }
                    } else if (deviceStatusEnum == DeviceStatusEnum.MESSAGE) {
                        // 提示信息
                        MessageEnum messageEnum = MessageEnum.acquireMessageEnumByNumber(statusValue);
                        if (messageEnum != null) {
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), messageEnum.getDesc());
                        }
                    } else {
                        if (StrUtil.equals(statusValue, Boolean.TRUE.toString())) {
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), "启用");
                        } else if (StrUtil.equals(statusValue, Boolean.FALSE.toString())) {
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), "未启用");
                        } else {
                            deviceStatusMap.put(unitIndexEnum.getName()+deviceStatusEnum.getName(), statusValue);
                        }
                    }
                }
            }
        }
        return JSONUtil.toJsonStr(deviceStatusMap);
    }

    /**
     * 解析告警信息
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/8/22 15:17
     */
    public String allAlarm(WasherAgentParam washerAgentParam) {
        StringBuilder alarmText = new StringBuilder();
        JSONObject events = washerAgentParam.getAlarm();
        if (events != null) {
            for (String key : events.keySet()) {
                String deviceAlarmCode = events.getStr(key);
                AlarmEnum alarmEnum = AlarmEnum.acquireAlarmEnum(deviceAlarmCode);
                if (alarmEnum != null) {
                    // 检索告警相关信息
                    String text = milvusMaker.searchQAText(alarmEnum.getAlarmName(), washerAgentParam.getProductCode());
                    if (StrUtil.isNotBlank(text)) {
                        alarmText.append(text);
                    }
                    break;
                }
            }
        }
        return alarmText.toString();
    }

    /**
     * 获取该型号的视频信息
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/26 9:35
     */
    public String getAllVideoInfo(WasherAgentParam washerAgentParam) {
        Map<String, VideoInfoDto> videoMap = new HashMap<>();
        if (StrUtil.isNotBlank(washerAgentParam.getProductCode())) {
            videoMap = DataCache.allVideoInfoMap.get(washerAgentParam.getTypeId() + washerAgentParam.getProductCode());
        } else {
            videoMap = DataCache.allVideoInfoMap.get(washerAgentParam.getTypeId());
        }
        if (!CollectionUtils.isEmpty(videoMap)) {
            Map<String, String> allVideoTitle = new LinkedHashMap<>();
            for (String id : videoMap.keySet()) {
                VideoInfoDto videoInfoDto = videoMap.get(id);
                String title = videoInfoDto.getTitle();
                allVideoTitle.put(String.valueOf(id), title);
            }
            return "这个设备支持播放以下视频：\n" + JSONUtil.toJsonStr(allVideoTitle);
        } else {
            return "";
        }
    }

    /**
     * 获取程序信息。包括附加功能和参数
     * @param includeList 程序列表
     * @param paramList 参数列表
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 16:15
     */
    public String getAllFunctionDesc(List<IncludeRelationship> includeList, List<String> paramList, WasherAgentParam washerAgentParam) {
        StringBuilder functionText = new StringBuilder();
        for (int i=0; i<includeList.size(); i++) {
            IncludeRelationship includeRelationship = includeList.get(i);
            StringBuilder programInfoText = new StringBuilder();
            String programDesc = getProgramInfo(includeRelationship, washerAgentParam);
            if (StrUtil.isNotBlank(programDesc)) {
                programInfoText.append(programDesc);
            }
            String paramInfoText = getParamInfo(includeRelationship, paramList);
            if (StrUtil.isNotBlank(paramInfoText)) {
                programInfoText.append("###参数：").append(paramInfoText);
            }
            functionText.append(i).append(":").append(programInfoText).append("\n");
        }
        return "设备支持以下程序：\n" + JSONUtil.toJsonStr(functionText);
    }

    /**
     * 某个程序的参数描述
     * @param includeRelationship 程序信息
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/26 16:28
     */
    public String getAllParamDesc(IncludeRelationship includeRelationship) {
        Map<String, String> paramMap = new HashMap<>();
        if (includeRelationship.getRinseTimesScope() != null && includeRelationship.getRinseTimesScope().size() > 1) {
            paramMap.put(ParamEnum.RINSE_TIMES.getCode(), ParamEnum.RINSE_TIMES.getName());
        }
        if (includeRelationship.getSpinSpeedScope() != null && includeRelationship.getSpinSpeedScope().size() > 1) {
            paramMap.put(ParamEnum.SPIN_SPEED.getCode(), ParamEnum.SPIN_SPEED.getName());
        }
        if (includeRelationship.getWashTempScope() != null && includeRelationship.getWashTempScope().size() > 1) {
            paramMap.put(ParamEnum.WASH_TEMP.getCode(), ParamEnum.WASH_TEMP.getName());
        }
        if (includeRelationship.getDryerTempLevelScope() != null && includeRelationship.getDryerTempLevelScope().size() > 1) {
            paramMap.put(ParamEnum.DRYER_TEMP_LEVEL.getCode(), ParamEnum.DRYER_TEMP_LEVEL.getName());
        }
        if (includeRelationship.getDryerLevelScope() != null && includeRelationship.getDryerLevelScope().size() > 1) {
            paramMap.put(ParamEnum.DRYER_LEVEL.getCode(), ParamEnum.DRYER_LEVEL.getName());
        }
        if (includeRelationship.getDryerTimeScope() != null && includeRelationship.getDryerTimeScope().size() > 1) {
            paramMap.put(ParamEnum.DRYER_TIME.getCode(), ParamEnum.DRYER_TIME.getName());
        }
        if (includeRelationship.getMainWashTimeScope() != null && includeRelationship.getMainWashTimeScope().size() > 1) {
            paramMap.put(ParamEnum.MAIN_WASH_TIME.getCode(), ParamEnum.MAIN_WASH_TIME.getName());
        }
        if (includeRelationship.getWaterLevelScope() != null && includeRelationship.getWaterLevelScope().size() > 1) {
            paramMap.put(ParamEnum.WATER_LEVEL.getCode(), ParamEnum.WATER_LEVEL.getName());
        }
        if (includeRelationship.getWaterFlowLevelScope() != null && includeRelationship.getWaterFlowLevelScope().size() > 1) {
            paramMap.put(ParamEnum.WATER_FLOW_LEVEL.getCode(), ParamEnum.WATER_FLOW_LEVEL.getName());
        }
        return getParamInfo(includeRelationship, paramMap.keySet().stream().toList());
    }

    /**
     * 获取程序描述
     * @param includeRelationship 程序属性
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/8/28 15:21
     */
    public String getProgramInfo(IncludeRelationship includeRelationship, WasherAgentParam washerAgentParam) {
        StringBuilder programDesc = new StringBuilder();
        WashTypeEnum washTypeEnum = WashTypeEnum.getWashTypeEnum(includeRelationship.getWashType());
        String typeId = washerAgentParam.getTypeId();
        DeviceTypeEnum deviceTypeEnum = DataCache.allDeviceInfoMap.get(typeId).getType();
        UnitIndexEnum unitIndexEnum = UnitIndexEnum.acquireEnumByValue(includeRelationship.getUnitIndex(), deviceTypeEnum);
        if (unitIndexEnum != null) {
            programDesc.append(unitIndexEnum.getName()).append("-");
        }
        String programName = includeRelationship.getProgramName();
        FaqProgramInfo programInfo = DataCache.allProgramMap.get(programName);
        programDesc.append(programName);
        if (programInfo == null) {
            return programDesc.toString();
        }
        String programDescTemp = getProgramDesc(programInfo, washTypeEnum);
        if (StrUtil.isNotBlank(programDescTemp)) {
            programDesc.append(":").append(StrUtil.replace(programDescTemp, "*", programName+"程序"));
        }
        return programDesc.toString();
    }

    /**
     * 获取开关信息
     * @param includeRelationship 程序属性
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/8/28 15:22
     */
    public String getSwitchInfo(IncludeRelationship includeRelationship) {
        List<SwitchFuncInfo> switchFuncInfoList = JSONUtil.toList(includeRelationship.getSwitchFunc(), SwitchFuncInfo.class);
        Map<String, String> switchMap = new HashMap<>();
        for (SwitchFuncInfo switchFuncInfo : switchFuncInfoList) {
            String switchNum = String.valueOf(switchFuncInfo.getNumber());
            AdditionSwitchEnum additionSwitchEnum = AdditionSwitchEnum.getAdditionSwitchByNumber(switchNum);
            if (additionSwitchEnum != null && switchFuncInfo.isChangeable() && !switchFuncInfo.isDefaultValue()) {
                Map<String, String> switchMapByNumber = DataCache.allSwitchMap.get(switchNum);
                if (!CollectionUtils.isEmpty(switchMapByNumber)) {
                    String switchDesc = switchMapByNumber.get(switchFuncInfo.getName());
                    if (StrUtil.isBlank(switchDesc)) {
                        switchDesc = switchMapByNumber.values().iterator().next();
                    }
                    switchMap.put(switchNum, switchDesc);
                } else {
                    switchMap.put(switchNum, switchFuncInfo.getName());
                }
            }
        }
        if (!CollectionUtils.isEmpty(switchMap)) {
            return JSONUtil.toJsonStr(JSONUtil.parse(switchMap));
        } else {
            return null;
        }
    }

    public String getAdditionFuncAndParam(IncludeRelationship includeRelationship, WasherAgentParam washerAgentParam) {
        Map<String, String> additionFuncAndParam = new LinkedHashMap<>();
        String switchInfoText = getSwitchInfo(includeRelationship);
        if (StrUtil.isNotBlank(switchInfoText)) {
            additionFuncAndParam.put("附加功能", switchInfoText);
        }
        String paramDesc = getAllParamDesc(includeRelationship);
        if (StrUtil.isNotBlank(paramDesc)) {
            additionFuncAndParam.put("参数", paramDesc);
        }
        return String.format("%s程序支持的附加功能和参数：\n", includeRelationship.getProgramName()) + JSONUtil.toJsonStr(JSONUtil.parse(additionFuncAndParam), 2) + "\n";
    }

    /**
     * 获取参数信息
     * @param includeRelationship 程序信息
     * @param paramList 大模型解析出来的参数列表
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/8/27 10:48
     */
    public String getParamInfo(IncludeRelationship includeRelationship, List<String> paramList) {
        if (CollectionUtils.isEmpty(paramList)) {
            return null;
        }
        JSONArray paramInfoArray = new JSONArray();
        for (String paramCode : paramList) {
            ParamEnum paramEnum = ParamEnum.acquireParamEnum(paramCode);
            if (paramEnum == null) {
                continue;
            }
            JSONObject paramInfo = new JSONObject();
            paramInfo.set("paramName", paramEnum.getName());
            paramInfo.set("paramCode", paramEnum.getCode());
            switch (paramEnum) {
                case RINSE_TIMES:
                    paramInfo.set("默认值", includeRelationship.getRinseTimesDefault());
                    paramInfo.set("范围", includeRelationship.getRinseTimesScope());
                    break;
                case SPIN_SPEED:
                    paramInfo.set("默认值", includeRelationship.getSpinSpeedDefault());
                    paramInfo.set("范围", includeRelationship.getSpinSpeedScope());
                    break;
                case WASH_TEMP:
                    paramInfo.set("默认值", includeRelationship.getWashTempDefault());
                    paramInfo.set("范围", includeRelationship.getWashTempScope());
                    break;
                case RUN_TIME:
                    paramInfo.set("默认值", includeRelationship.getDefaultRunTime());
                    break;
                case MAIN_WASH_TIME:
                    paramInfo.set("默认值", includeRelationship.getMainWashTimeDefault());
                    paramInfo.set("范围", includeRelationship.getMainWashTimeScope());
                    break;
                case DRYER_TEMP_LEVEL:
                    paramInfo.set("默认值", includeRelationship.getDryerTempLevelDefault());
                    paramInfo.set("范围", includeRelationship.getDryerTempLevelScope());
                    break;
                case DRYER_LEVEL:
                    paramInfo.set("默认值", includeRelationship.getDryerLevelDefault());
                    paramInfo.set("范围", includeRelationship.getDryerLevelScope());
                    break;
                case DRYER_TIME:
                    paramInfo.set("默认值", includeRelationship.getDryerTimeDefault());
                    paramInfo.set("范围", includeRelationship.getDryerTimeScope());
                    break;
                case WATER_LEVEL:
                    paramInfo.set("默认值", includeRelationship.getWaterLevelDefault());
                    paramInfo.set("范围", includeRelationship.getWaterLevelScope());
                    break;
                case WATER_FLOW_LEVEL:
                    paramInfo.set("默认值", includeRelationship.getWaterFlowLevelDefault());
                    paramInfo.set("范围", includeRelationship.getWaterFlowLevelScope());
                    break;
            }
            paramInfo.set("单位", paramEnum.getTerm());
            paramInfoArray.add(paramInfo);
        }
        return paramInfoArray.toString();
    }

    /**
     * 获取当前时间
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/26 10:37
     */
    public String getLocalTime() {
        Date date = new Date();
        SimpleDateFormat f1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss EE",Locale.CHINA);
        return f1.format(date);
    }

    /**
     * 查询设备属性
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:16
     */
    public String getDeviceInfo(WasherAgentParam washerAgentParam) {
        StringBuilder queryRes = new StringBuilder();
        // 获取型号信息
        String typeId = washerAgentParam.getTypeId();
        DeviceInfoDto deviceInfoDto = DataCache.allDeviceInfoMap.get(typeId);
        queryRes.append("型号名：").append(washerAgentParam.getProductName()).append("\n")
                .append("设备类型：").append(deviceInfoDto.getType().getDescription()).append("\n")
                .append("品牌").append(deviceInfoDto.getBrand().getName()).append("\n")
                .append("APP绑定类型").append(deviceInfoDto.getBindType().getName()).append("\n");
        // 筒容量
        Map<String, Integer> capacity = deviceInfoDto.getCapacity();
        for (String key : capacity.keySet()) {
            UnitIndexEnum unitIndexEnum = UnitIndexEnum.acquireEnumByValue(key, deviceInfoDto.getType());
            if (unitIndexEnum != null) {
                queryRes.append(unitIndexEnum.getName()).append("容量：").append(capacity.get(key)).append("公斤").append("\n");
            }
        }
        // 获取型号的描述
        String deviceDesc = DataCache.allDeviceDescriptionMap.get(typeId);
        if (StrUtil.isNotBlank(deviceDesc)) {
            queryRes.append("设备描述：").append(deviceDesc).append("\n");
        }
        // 组合成最终结果
        return queryRes.toString();
    }

    /**
     * 查询设备状态
     * @param washerAgentParam 系统入参
     * @return java.lang.String
     * @author 21033494
     * @date 2025/9/28 17:15
     */
    public String getStatus(WasherAgentParam washerAgentParam) {
        StringBuilder queryRes = new StringBuilder();
        // 获取设备状态信息，组合成文本
        String statusText = allStatus(washerAgentParam);
        queryRes.append("这台设备的运行状态信息：\n").append(statusText).append("\n");
        // 获取报警信息，将报警信息组合成文本
        String alarmText = allAlarm(washerAgentParam);
        if (StrUtil.isNotBlank(alarmText)) {
            queryRes.append("这台设备的告警信息：\n").append(statusText).append("\n");
        }
        return queryRes.toString();
    }

    public String getProgramDesc(FaqProgramInfo programInfo, WashTypeEnum washTypeEnum) {
        // 优先查找洗护类型的描述，若给定的洗护类型没有对应描述，哪个有描述就返回哪个
        String description = "";
        if (washTypeEnum == WashTypeEnum.WASH || washTypeEnum == WashTypeEnum.SELF_CLEAN || washTypeEnum == WashTypeEnum.DIAGNOSIS) {
            description = programInfo.getWashDesc();
        } else if (washTypeEnum == WashTypeEnum.DRY) {
            description = programInfo.getDryDesc();
        } else if (washTypeEnum == WashTypeEnum.WASH_DRY) {
            description = programInfo.getWashDryDesc();
        } else if (washTypeEnum == WashTypeEnum.NURSING || washTypeEnum == WashTypeEnum.AIR_WASH) {
            description = programInfo.getNurseDesc();
        } else if (washTypeEnum == WashTypeEnum.UPKEEP) {
            description = programInfo.getUpkeepDesc();
        } else if (washTypeEnum == WashTypeEnum.WET_WASH) {
            description = programInfo.getWetwashDesc();
        }
        if (StrUtil.isBlank(description)) {
            description = Stream.of(programInfo.getWashDesc(), programInfo.getDryDesc(), programInfo.getWashDryDesc(),
                            programInfo.getNurseDesc(), programInfo.getUpkeepDesc(), programInfo.getWetwashDesc())
                    .filter(StrUtil::isNotBlank)
                    .findFirst()
                    .orElse(null);
        }
        return description;
    }

}
