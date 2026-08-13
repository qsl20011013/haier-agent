package com.haier.voice.bean.vo;

import com.haier.voice.bean.dto.CommandsDto;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 智能体返回的扩展字段
 * Created by lishicheng on 2025/8/4
 */
@Data
public class WasherAgentExtsVo {
    /**
     * devWasher 洗护大大模型（复杂意图和FAQ)
     */
    private String extType = "devWasher";
    /**
     * 标签列表
     */
    private List<String> labelList = new ArrayList<>();
    /**
     * 推荐程序列表
     */
    private List<CommandsDto> programCardList = new ArrayList<>();
    /**
     * 是否立即下发
     */
    private boolean sendCommandNow = false;
    /**
     * 是否显示卡片
     */
    private boolean showCards = false;
    /**
     * 视频列表
     */
    private List<Integer> videoIdList = new ArrayList<>();
}
