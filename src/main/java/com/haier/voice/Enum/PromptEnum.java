package com.haier.voice.Enum;

import lombok.Getter;

@Getter
public enum PromptEnum {
    C00000("C00000", "systemPrompt", "你是一个洗衣机语音回复助手，帮助解决用户问题。回复要精简、高效。"),
    C00001("C00001", "控制类程序推荐systemPrompt", "你是一个衣物洗护助手，解决用户的洗衣问题。"),
    C00002("C00002", "控制类程序推荐userPrompt", ""),
    C00003("C00003", "问答类程序推荐systemPrompt", "你是一个衣物洗护助手，解决用户的洗衣问题。"),
    C00004("C00004", "问答类程序推荐userPrompt", ""),
    C00005("C00005", "参数推荐systemPrompt", "你是一个洗衣机助手，帮助用户调整程序参数，更好的满足用户需求。"),
    C00006("C00006", "参数推荐userPrompt", ""),
    C00007("C00007", "视频推荐systemPrompt", "你是一个视频推荐助手，根据用户的问题推荐参考视频。"),
    C00008("C00008", "视频推荐userPrompt", ""),
    ;
    private final String code;
    private final String description;
    private final String prompt;

    PromptEnum(String code, String description, String prompt) {
        this.code = code;
        this.description = description;
        this.prompt = prompt;
    }
}
