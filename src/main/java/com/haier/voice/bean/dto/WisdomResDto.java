package com.haier.voice.bean.dto;

import lombok.Data;

import java.util.List;

/**
 * 智慧洗结果
 * Created by lishicheng on 2025/7/30
 */
@Data
public class WisdomResDto {
    /**
     * 程序名
     */
    private String program;
    /**
     * 是否开启多轮交互 1是，0否
     */
    private String openMultipleDialog;
    /**
     * 是否立即下发 1是，0否
     */
    private String sendCommandNow;
    /**
     * 是否准确推荐出程序
     */
    private String accuracyRecommendation;
    /**
     * 命令
     */
    private List<CommandsDto> commands;
    /**
     * 视频
     */
    private List<String> videoIdList;
    /**
     * 智慧洗回复语料
     */
    private String respInfo;
}
