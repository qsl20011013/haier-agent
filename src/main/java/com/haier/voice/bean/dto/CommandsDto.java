package com.haier.voice.bean.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

/**
 * 控制指令
 * Created by lishicheng on 2025/7/30
 */
@Data
public class CommandsDto {
    /**
     * 错误播报
     */
    @JsonIgnore
    private String errorInfo;
    /**
     * 命令类型
     */
    private String commandType;
    /**
     * 组命令
     */
    private String groupCommand;
    /**
     * 单命令
     */
    private String singleCommand;
    /**
     * 主控命令
     */
    private String privateCommand;
}
