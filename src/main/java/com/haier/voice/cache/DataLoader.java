package com.haier.voice.cache;

import com.haier.voice.component.DataLoadMaker;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 自适配|数据库数据加载到redis和内存
 * Created by lishicheng on 2024/7/10
 */
@Slf4j
@EnableScheduling
@Component
public class DataLoader {

    @Autowired
    private DataLoadMaker dataLoadMaker;


    /**
     * 启动加载
     * @author lishicheng
     * @date 2024/7/11 15:03
     */
    @PostConstruct
    void dataLoader() {
        log.info("内存数据记载");
        dataLoadMaker.loadAllDeviceInfo();
        dataLoadMaker.loadAllProgramDescription();
        dataLoadMaker.loadAllDeviceDescription();
        dataLoadMaker.loadAllSwitch();
        dataLoadMaker.loadWisdomCorpus();
        dataLoadMaker.loadPrompt();
        dataLoadMaker.loadAllDeviceNeedShow();
        dataLoadMaker.loadAllVideo();
        log.info("内存数据加载完成");
    }

    /**
     * 定时加载
     * @author lishicheng
     * @date 2024/7/26 18:40
     */
    @Scheduled(cron = "0 0 3 * * ?")
    void timingDataLoader() {
        log.info("定时内存数据记载");
        dataLoadMaker.timingLoadAllDeviceInfo();
        dataLoadMaker.loadAllProgramDescription();
        dataLoadMaker.loadAllDeviceDescription();
        dataLoadMaker.loadAllSwitch();
        dataLoadMaker.loadWisdomCorpus();
        dataLoadMaker.loadPrompt();
        dataLoadMaker.loadAllDeviceNeedShow();
        dataLoadMaker.loadAllVideo();
        log.info("定时内存数据加载完成");
    }

    @Scheduled(cron = "0 0/10 6-22 * * ?")
    void timingDataLoader1() {
        log.info("工作时间内存数据记载");
        dataLoadMaker.loadAllProgramDescription();
        dataLoadMaker.loadAllDeviceDescription();
        dataLoadMaker.loadAllSwitch();
        dataLoadMaker.loadWisdomCorpus();
        dataLoadMaker.loadPrompt();
        dataLoadMaker.loadAllDeviceNeedShow();
        dataLoadMaker.loadAllVideo();
        log.info("工作时间内存数据加载完成");
    }

}
