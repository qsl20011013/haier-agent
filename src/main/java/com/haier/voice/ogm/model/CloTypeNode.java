package com.haier.voice.ogm.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.ArrayList;
import java.util.List;

/**
 * 衣物类型节点
 * Created by lishicheng on 2022/3/27.
 */
@Node("CloType")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CloTypeNode {
    /**
     * 名称
     */
    @Id
    private String name;
    /**
     * 名称泛化
     */
    private List<String> alias;
    /**
     * 优先值
     */
    private Integer priority;
    /**
     * 洗涤程序列表
     */
    private List<String> washNums;
    /**
     * 烘干程序列表
     */
    private List<String> dryNums;
    /**
     * 护理程序列表
     */
    private List<String> nurseNums;
    /**
     * 湿洗程序列表
     */
    private List<String> wetwashNums;
    /**
     * 洗加烘程序列表
     */
    private List<String> washdryNums;

    @Relationship(type = "CloTypeRecommend", direction = Relationship.Direction.OUTGOING)
    private List<CloTypeRecommend> recommends = new ArrayList<>();
}
