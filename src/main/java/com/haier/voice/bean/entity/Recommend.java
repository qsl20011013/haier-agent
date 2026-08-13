package com.haier.voice.bean.entity;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.List;

/**
 * 大模型程序推荐的输出结果
 * Created by lishicheng on 2025/7/28
 */
@Data
@JsonPropertyOrder({"thought", "stain", "needPreprocess", "recommendProgramList"})
public class Recommend {
    @JsonPropertyDescription(value = "进行简单思考，过程要简洁")
    private String thought;
//    @JsonPropertyDescription(value = "是否存在污渍")
//    private boolean existStain;
    @JsonPropertyDescription(value = "用户语料中的污渍类型，['','酒渍','草渍','泥土渍','血渍','奶渍','烹饪油','茶渍','咖啡','巧克力','唇彩','咖喱渍','奶茶','辣椒油','蓝墨水','水彩笔','鞋油','油画棒','蓝莓','汗渍','蛋渍','番茄酱','婴儿食物','酱油渍','豆瓣酱','辣椒酱','果渍'] 默认：''")
    private String stain;
//    @JsonPropertyDescription(value = "这个污渍类型是否需要预处理，默认：false")
//    private boolean needPreprocess = false;
    @JsonPropertyDescription(value = "衣物信息及推荐的程序")
    private List<ProgramRes> recommendProgramList;
}
