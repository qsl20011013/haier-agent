package com.haier.voice.bean.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 智慧洗话术
 * Created by lishicheng on 2025/8/12
 */
@Data
public class WisdomCorpusDto {
    private Long id;
    /**
     * 优家语料Id
     */
    private String corpusId;
    /**
     * 语料编码
     */
    private String code;
    /**
     * 设备类型：roller-滚筒
     */
    private String deviceType;
    /**
     * 语料内容
     */
    private String corpusInfo;
}
