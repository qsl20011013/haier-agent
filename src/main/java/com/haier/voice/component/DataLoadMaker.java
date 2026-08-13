package com.haier.voice.component;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.haier.voice.Enum.BindTypeEnum;
import com.haier.voice.Enum.BrandEnum;
import com.haier.voice.Enum.DeviceTypeEnum;
import com.haier.voice.bean.dto.VideoInfoDto;
import com.haier.voice.bean.dto.WisdomCorpusDto;
import com.haier.voice.cache.DataCache;
import com.haier.voice.component.utils.GetWasherInfoMaker;
import com.haier.voice.constants.RedisKeyConstant;
import com.haier.voice.mbg.mapper.*;
import com.haier.voice.mbg.model.*;
import com.haier.voice.ogm.dto.DeviceInfoDto;
import com.haier.voice.ogm.model.DeviceNode;
import com.haier.voice.ogm.repository.DeviceRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 加载数据组件
 * Created by lishicheng on 2025/7/30
 */
@Component
@Slf4j
public class DataLoadMaker {
    @Autowired
    private FaqProgramInfoMapper faqProgramInfoMapper;

    @Autowired
    private FaqDeviceInfoMapper faqDeviceInfoMapper;

    @Autowired
    private FaqSwitchInfoMapper faqSwitchInfoMapper;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private GetWasherInfoMaker getWasherInfoMaker;

    @Autowired
    private AgentPromptMapper agentPromptMapper;

    @Autowired
    private AgentDeviceMapper agentDeviceMapper;

    @Autowired
    private AgentWhiteMacMapper agentWhiteMacMapper;

    @Autowired
    private AgentWhiteVersionMapper agentWhiteVersionMapper;

    /**
     * 项目启动时加载设备信息
     * @author lishicheng
     * @date 2024/7/26 17:16
     */
    public void loadAllDeviceInfo() {
        log.info("启动加载设备信息");
        long startT = System.currentTimeMillis();
        try {
            if (Boolean.TRUE.equals(stringRedisTemplate.hasKey(RedisKeyConstant.DEVICE_INFO))) {
                String content = stringRedisTemplate.opsForValue().get(RedisKeyConstant.DEVICE_INFO);
                ConcurrentHashMap<String, DeviceNode> allDeviceMap = JSONUtil.toBean(content, new TypeReference<>() {
                }, true);
                transferDeviceInfo(allDeviceMap);
            } else {
                timingLoadAllDeviceInfo();
            }
        } catch (Exception e) {
            timingLoadAllDeviceInfo();
        }
        log.info("加载设备信息完成，耗时 {}ms", System.currentTimeMillis() - startT);
    }

    /**
     * 定时加载设备信息
     * @param
     * @return void
     * @author lishicheng
     * @date 2025/7/30 11:15
     */
    public void timingLoadAllDeviceInfo() {
        log.info("定时加载设备信息");
        long startT = System.currentTimeMillis();
        Map<String, DeviceNode> allDeviceMap = new HashMap<>();
        for (String typeId : deviceRepository.findAllTypeId()) {
            DeviceNode deviceNode = deviceRepository.findByTypeId(typeId);
            deviceNode.setPrograms(List.of());
            allDeviceMap.put(deviceNode.getTypeId(), deviceNode);
        }
        transferDeviceInfo(allDeviceMap);
        try {
            stringRedisTemplate.delete(RedisKeyConstant.DEVICE_INFO);
            stringRedisTemplate.opsForValue().set(RedisKeyConstant.DEVICE_INFO, JSONUtil.toJsonStr(allDeviceMap));
        } catch (Exception e) {
            log.error("请求redis服务器出现错误", e);
        }
        log.info("定时加载设备信息完成，耗时 {}ms", System.currentTimeMillis() - startT);
    }

    public void transferDeviceInfo(Map<String, DeviceNode> allDeviceMap) {
        ConcurrentHashMap<String, DeviceInfoDto> allDeviceInfoMap = new ConcurrentHashMap<>();
        for (String typeId : allDeviceMap.keySet()) {
            DeviceNode deviceNode = allDeviceMap.get(typeId);
            DeviceInfoDto deviceInfoDto = new DeviceInfoDto();
            deviceInfoDto.setTypeId(deviceNode.getTypeId());
            deviceInfoDto.setType(DeviceTypeEnum.acquireEnumFromValue(deviceNode.getType()));
            deviceInfoDto.setModel(deviceNode.getModel());
            deviceInfoDto.setBrand(BrandEnum.acquireBrandEnumWithValue(deviceNode.getBrand()));
            deviceInfoDto.setSeries(deviceNode.getSeries());
            deviceInfoDto.setBindType(BindTypeEnum.acquireBindTypeEnumWithValue(deviceNode.getBindType()));
            deviceInfoDto.setProductCode(deviceNode.getProductCode());
            deviceInfoDto.setSupportLabel(deviceNode.getSupportLabel());
            deviceInfoDto.setCapacity(JSONUtil.toBean(deviceNode.getCapacity(),
                    new TypeReference<Map<String, Integer>>() {}, true));
            deviceInfoDto.setSpecialProgram(JSONUtil.toBean(deviceNode.getSpecialProgram(),
                    new TypeReference<Map<String, Map<String, String>>>() {}, true));
            deviceInfoDto.setDeviceStatus(JSONUtil.toBean(deviceNode.getDeviceStatus(),
                    new TypeReference<Map<String, Map<String, String>>>() {}, true));
            deviceInfoDto.setCyclePhase(JSONUtil.parseObj(deviceNode.getCyclePhase()));
            allDeviceInfoMap.put(deviceNode.getTypeId(), deviceInfoDto);
        }
        DataCache.allDeviceInfoMap = allDeviceInfoMap;
    }

    /**
     * 从数据库加载所有程序的描述
     * @author lishicheng
     * @date 2024/8/2 11:06
     */
    public void loadAllProgramDescription() {
        log.info("加载数据库中的程序描述信息");
        Map<String, FaqProgramInfo> allProgramMap = new HashMap<>();
        // 从数据库获取语料
        FaqProgramInfoExample faqProgramInfoExample = new FaqProgramInfoExample();
        List<FaqProgramInfo> faqProgramInfoList = faqProgramInfoMapper.selectByExample(faqProgramInfoExample);
        for (FaqProgramInfo faqProgramInfo : faqProgramInfoList) {
            List<String> programAlias = StrUtil.split(faqProgramInfo.getAlias(), ",");
            for (String programName : programAlias) {
                allProgramMap.put(programName, faqProgramInfo);
            }
        }
        DataCache.allProgramMap = new ConcurrentHashMap<>(allProgramMap);
        log.info("加载数据库中的程序描述信息完成");
    }

    /**
     * 从数据库加载所有设备的描述
     * @author lishicheng
     * @date 2024/8/2 11:06
     */
    public void loadAllDeviceDescription() {
        log.info("加载数据库中的设备描述信息");
        // 从数据库获取语料
        FaqDeviceInfoExample faqDeviceInfoExample = new FaqDeviceInfoExample();
        List<FaqDeviceInfo> faqDeviceInfoList = faqDeviceInfoMapper.selectByExample(faqDeviceInfoExample);
        // 将列表转成业务需要的Map格式
        Map<String, String> allDeviceDescriptionMap = faqDeviceInfoList.stream().collect(Collectors.toMap(FaqDeviceInfo::getTypeId, FaqDeviceInfo::getDescription));
        DataCache.allDeviceDescriptionMap = new ConcurrentHashMap<>(allDeviceDescriptionMap);
        log.info("加载数据库中的设备描述信息完成");
    }

    public void loadAllSwitch() {
        log.info("加载数据库中的程序功能开关信息");
        // 从数据库获取语料
        FaqSwitchInfoExample switchInfoExample = new FaqSwitchInfoExample();
        List<FaqSwitchInfo> switchInfoList = faqSwitchInfoMapper.selectByExample(switchInfoExample);
        // 将列表转成业务需要的Map格式
        Map<String, Map<String, String>> allSwitchMap = switchInfoList.stream().collect(Collectors.groupingBy(info -> String.valueOf(info.getNumber()), Collectors.toMap(FaqSwitchInfo::getName, FaqSwitchInfo::getDescription)));
        DataCache.allSwitchMap = new ConcurrentHashMap<>(allSwitchMap);
        log.info("加载数据库中的程序功能开关信息完成");
    }

    /**
     * 加载智慧洗的回复话术
     * @param
     * @return void
     * @author lishicheng
     * @date 2025/8/12 19:07
     */
    public void loadWisdomCorpus() {
        log.info("加载智慧洗话术");
        long startT = System.currentTimeMillis();
        Map<String, String> wisdomCorpus = new HashMap<>();
        List<WisdomCorpusDto> wisdomCorpusDtoList = getWasherInfoMaker.getWisdomCorpus();
        if (!CollectionUtils.isEmpty(wisdomCorpusDtoList)) {
            for (WisdomCorpusDto wisdomCorpusDto : wisdomCorpusDtoList) {
                wisdomCorpus.put(wisdomCorpusDto.getCorpusId(), wisdomCorpusDto.getCorpusInfo());
            }
            DataCache.allWisdomCorpusMap = new ConcurrentHashMap<>(wisdomCorpus);
        } else {
            log.error("加载智慧洗话术出现错误: {}", wisdomCorpusDtoList);
        }
        log.info("加载智慧洗话术完成，耗时{}ms", System.currentTimeMillis() - startT);
    }

    public void loadPrompt() {
        log.info("加载大模型提示词");
        long startT = System.currentTimeMillis();
        // 从数据库获取提示词
        AgentPromptExample agentPromptExample= new AgentPromptExample();
        List<AgentPrompt> agentPromptList = agentPromptMapper.selectByExample(agentPromptExample);
        // 将列表转成业务需要的Map格式
        Map<String, Map<String, String>> allPromptMap = agentPromptList.stream().collect(Collectors.groupingBy(AgentPrompt::getProductCode, Collectors.toMap(AgentPrompt::getCode, AgentPrompt::getPrompt)));
        DataCache.allPromptMap = new ConcurrentHashMap<>(allPromptMap);
        log.info("加载大模型提示词完成，耗时{}ms", System.currentTimeMillis() - startT);
    }

    public void loadAllDeviceNeedShow() {
        log.info("加载大模型表现形式");
        long startT = System.currentTimeMillis();
        AgentDeviceExample agentDeviceExample= new AgentDeviceExample();
        AgentDeviceExample.Criteria criteria = agentDeviceExample.createCriteria();
        criteria.andValidEqualTo(true);
        List<AgentDevice> agentDeviceList = agentDeviceMapper.selectByExample(agentDeviceExample);
        JSONObject needShowObject = new JSONObject();
        for (AgentDevice agentDevice : agentDeviceList) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.set("needShow", agentDevice.getNeedShow());
            // 获取版本号白名单
            AgentWhiteVersionExample agentWhiteVersionExample = new AgentWhiteVersionExample();
            AgentWhiteVersionExample.Criteria whiteVersionCriteria = agentWhiteVersionExample.createCriteria();
            whiteVersionCriteria.andProductCodeEqualTo(agentDevice.getProductCode());
            List<AgentWhiteVersion> agentWhiteVersionList = agentWhiteVersionMapper.selectByExample(agentWhiteVersionExample);
            JSONArray versionWhiteArray = new JSONArray();
            for (AgentWhiteVersion agentWhiteVersion : agentWhiteVersionList) {
                JSONObject versionWhiteItem = new JSONObject();
                versionWhiteItem.set("minimum", agentWhiteVersion.getMinimum());
                versionWhiteItem.set("maximum", agentWhiteVersion.getMaximum());
                versionWhiteItem.set("needShow", agentWhiteVersion.getNeedShow());
                versionWhiteArray.add(versionWhiteItem);
            }
            jsonObject.set("versionWhite", versionWhiteArray);
            // 获取设备mac白名单
            AgentWhiteMacExample agentWhiteMacExample = new AgentWhiteMacExample();
            AgentWhiteMacExample.Criteria whiteMacCriteria = agentWhiteMacExample.createCriteria();
            whiteMacCriteria.andProductCodeEqualTo(agentDevice.getProductCode());
            whiteMacCriteria.andValidEqualTo(true);
            List<AgentWhiteMac> agentWhiteMacList = agentWhiteMacMapper.selectByExample(agentWhiteMacExample);
            JSONObject macWhiteObject = new JSONObject();
            for (AgentWhiteMac agentWhiteMac : agentWhiteMacList) {
                macWhiteObject.set(agentWhiteMac.getDeviceId(), agentWhiteMac.getNeedShow());
            }
            jsonObject.set("macWhite", macWhiteObject);
            needShowObject.set(agentDevice.getProductCode(), jsonObject);
        }
        DataCache.needShowJsonObject = needShowObject;
        log.info("加载大模型表现形式完成，耗时{}ms", System.currentTimeMillis() - startT);
    }

    public void loadAllVideo() {
        log.info("加载所有型号的视频");
        long startT = System.currentTimeMillis();
        // 从数据库获取语料
        AgentDeviceExample agentDeviceExample = new AgentDeviceExample();
        AgentDeviceExample.Criteria criteria = agentDeviceExample.createCriteria();
        List<AgentDevice> agentDeviceList = agentDeviceMapper.selectByExample(agentDeviceExample);
        // 将列表转成业务需要的Map格式
        Map<String, Map<String, VideoInfoDto>> allVideoInfoMap = new HashMap<>();
        for (AgentDevice agentDevice : agentDeviceList) {
            String typeId = agentDevice.getTypeId();
            String productCode = agentDevice.getProductCode();
            if (!allVideoInfoMap.containsKey(typeId + productCode)) {
                List<VideoInfoDto> videoInfoDtoList = getWasherInfoMaker.getVideoInfo(typeId, productCode);
                Map<String, VideoInfoDto> videoMap = new HashMap<>();
                for (VideoInfoDto videoInfoDto : videoInfoDtoList) {
                    int id = videoInfoDto.getId();
                    videoMap.put(String.valueOf(id), videoInfoDto);
                }
                allVideoInfoMap.put(typeId + productCode, videoMap);
            }
        }
        DataCache.allVideoInfoMap = new ConcurrentHashMap<>(allVideoInfoMap);
        log.info("加载所有型号的视频完成，耗时{}ms", System.currentTimeMillis() - startT);
    }

}
