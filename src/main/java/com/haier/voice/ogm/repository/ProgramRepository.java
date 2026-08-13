package com.haier.voice.ogm.repository;

import com.haier.voice.ogm.model.ProgramNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

public interface ProgramRepository extends Neo4jRepository<ProgramNode, String> {
    /**
     * 根据设备型号、筒位置、洗护类型和程序名查询程序节点
     * @param typeId
     * @param name 程序名
     * @param unitIndex 筒位置0|1
     * @return java.util.List<com.haier.voice.ogm.model.ProgramNode>
     * @author lishicheng
     * @date 2024/8/6 15:12
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {unitIndex:$unitIndex, washType:$washType, programType:'machine'}]->(program:Program) WHERE $name in program.alias RETURN program")
    List<ProgramNode> findProgram(String typeId, String unitIndex, String washType, String name);

    /**
     * 根据设备型号和程序名查询程序节点
     * @param typeId
     * @param washType 洗护类型 1
     * @param name 程序名
     * @return java.util.List<com.haier.voice.ogm.model.ProgramNode>
     * @author lishicheng
     * @date 2024/8/6 15:12
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {washType:$washType, programType:'machine'}]->(program:Program) where $name in program.alias RETURN program")
    List<ProgramNode> findProgram(String typeId, String washType, String name);

    /**
     * 根据洗涤类型、程序名和设备类型查询程序节点
     * @param washType
     * @param name 程序名
     * @return java.util.List<com.haier.voice.ogm.model.ProgramNode>
     * @author lishicheng
     * @date 2024/8/6 15:16
     */
    @Query(value = "MATCH (program:Program) WHERE $washType in program.supportWashType AND $name in program.alias RETURN program")
    List<ProgramNode> findProgramByWashType(String washType, String name);

    /**
     * 根据洗护类型、程序名、设备类型查找程序
     * @param washType
     * @param name 程序名
     * @param typeName 洗护类型的名字（洗加烘）
     * @return java.util.List<com.haier.voice.ogm.model.ProgramNode>
     * @author lishicheng
     * @date 2024/8/17 14:03
     */
    @Query(value = "MATCH (program:Program) WHERE $washType in program.supportWashType AND ($name in program.alias OR $typeName in program.alias) RETURN program")
    List<ProgramNode> findProgramByWashType(String washType, String name, String typeName);

    /**
     * 根据程序名查询
     * @param name
     * @return com.haier.voice.ogm.model.ProgramNode
     * @author lishicheng
     * @date 2024/8/5 17:10
     */
    ProgramNode findByName(String name);

    /**
     * 根据程序编号查找
     * @param number 程序编号
     * @return com.haier.voice.ogm.model.ProgramNode
     * @author lishicheng
     * @date 2024/8/5 17:11
     */
    ProgramNode findByNumber(String number);
}
