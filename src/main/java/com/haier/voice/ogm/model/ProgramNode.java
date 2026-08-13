package com.haier.voice.ogm.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

import java.util.Set;

/**
 * 程序节点
 * Created by lishicheng on 2022/3/27.
 */
@Node("Program")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgramNode {
    /**
     * 程序编号
     */
    @Id
    private String number;
    /**
     * 程序名
     */
    private String name;
    /**
     * 别名
     */
    private Set<String> alias;
    /**
     * 支持的机器类型，1-> 波轮；2-> 双波轮；3->滚筒；4-> 双滚筒；5-> 干衣机；6-> 融合；7-> 叠拼
     */
    private Set<String> supportDeviceType;
    /**
     * 支持的洗护类型
     */
    private Set<String> supportWashType;
}
