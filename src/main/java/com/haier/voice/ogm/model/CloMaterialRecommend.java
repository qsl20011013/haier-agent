package com.haier.voice.ogm.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;


/**
 * 衣物材质和程序之间的关系节点
 * Created by lishicheng on 2025/3/19
 */
@RelationshipProperties
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CloMaterialRecommend {
    @RelationshipId
    private Long id;
    /**
     * 优先值
     */
    private Integer priority;
    /**
     * 洗护类型
     */
    private String washType;

    @TargetNode
    private ProgramNode programNode;
}
