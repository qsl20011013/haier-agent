package com.haier.voice.bean.dto;

import lombok.Data;

import java.util.List;

/**
 * 视频信息
 * Created by lishicheng on 2025/8/14
 */
@Data
public class VideoInfoDto {
    /**
     * 问题ID
     */
    private int id;
    /**
     * 问题标题
     */
    private String title;
    /**
     * 问题的视频ID列表
     */
    private List<Integer> videoIdList;
}
