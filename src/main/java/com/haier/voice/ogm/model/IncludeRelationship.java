package com.haier.voice.ogm.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

import java.util.List;

/**
 * 设备和程序之间的关系节点
 * Created by lishicheng on 2024/8/5
 */
@RelationshipProperties
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IncludeRelationship {
    /**
     * 唯一标识，必须是Long类型
     */
    @RelationshipId
    private Long id;
    /**
     * 程序编号
     */
    private String number;
    /**
     * 程序代码：和上报状态相对应
     */
    private String code;
    /**
     * 程序名
     */
    private String programName;
    /**
     * 程序类型：本机machine 云程序shop
     */
    private String programType;
    /**
     * 洗护类型
     */
    private String washType;
    /**
     * 洗护类型名称
     */
    private String washTypeName;
    /**
     * 所在筒位置
     */
    private String unitIndex;
    /**
     * 洗涤温度-默认值
     */
    private Integer washTempDefault;
    /**
     * 洗涤温度-范围
     */
    private List<Integer> washTempScope;
    /**
     * 脱水转速-默认值
     */
    private Integer spinSpeedDefault;
    /**
     * 脱水转速-范围
     */
    private List<Integer> spinSpeedScope;
    /**
     * 漂洗次数-默认值
     */
    private Integer rinseTimesDefault;
    /**
     * 漂洗次数-范围
     */
    private List<Integer> rinseTimesScope;
    /**
     * 烘干温度等级-默认值
     */
    private Integer dryerTempLevelDefault;
    /**
     * 烘干温度等级-范围
     */
    private List<Integer> dryerTempLevelScope;
    /**
     * 干燥度等级-默认值
     */
    private Integer dryerLevelDefault;
    /**
     * 干燥度等级-范围
     */
    private List<Integer> dryerLevelScope;
    /**
     * 烘干时间-默认值
     */
    private Integer dryerTimeDefault;
    /**
     * 烘干时间-范围
     */
    private List<Integer> dryerTimeScope;
    /**
     * 主洗时间-默认值
     */
    private Integer mainWashTimeDefault;
    /**
     * 主洗时间-范围
     */
    private List<Integer> mainWashTimeScope;
    /**
     * 运行时间-默认值
     */
    private Integer defaultRunTime;
    /**
     * 水位-默认值
     */
    private Integer waterLevelDefault;
    /**
     * 水位-范围
     */
    private List<Integer> waterLevelScope;
    /**
     * 水流强度-默认值
     */
    private Integer waterFlowLevelDefault;
    /**
     * 水流强度-范围
     */
    private List<Integer> waterFlowLevelScope;
    /**
     * 支持的开关功能
     */
    private String switchFunc;

    @TargetNode
    private ProgramNode program;
}
