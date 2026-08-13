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
 * 设备节点
 * Created by lishicheng on 2022/3/27.
 */
@Node("Device")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceNode {
    @Id
    private String typeId;
    /**
     * 型号名
     */
    private String model;
    /**
     * 设备类型：1-> 波轮；2-> 双波轮；3->滚筒；4-> 双滚筒；5-> 干衣机；6-> 融合；7-> 叠拼；
     */
    private String type;
    /**
     * 系列
     */
    private String series;
    /**
     * 品牌：1海尔，2卡萨帝，3统帅，4GE
     */
    private String brand;
    /**
     * 绑定类型：1按键式 2触屏式 3智能互联
     */
    private String bindType;
    /**
     * 成品编码
     */
    private String productCode;
    /**
     * 设备支持的标签列表
     */
    private List<String> supportLabel;
    /**
     * 筒容量
     */
    private String capacity;
    /**
     * 自适配中的特殊程序，多个程序公用一个code 比如云程序
     */
    private String specialProgram;
    /**
     * 设备状态定义
     */
    private String deviceStatus;
    /**
     * 运行阶段
     */
    private String cyclePhase;

    @Relationship(type = "Include", direction = Relationship.Direction.OUTGOING)
    private List<IncludeRelationship> programs = new ArrayList<>();

}
