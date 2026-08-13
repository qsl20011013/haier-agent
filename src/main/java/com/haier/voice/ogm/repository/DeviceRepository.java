package com.haier.voice.ogm.repository;

import com.haier.voice.ogm.model.DeviceNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

/**
 * 设备查询
 * Created by lishicheng on 2022/3/27.
 */
public interface DeviceRepository extends Neo4jRepository<DeviceNode, String> {
    /**
     * 查询所有设备的id
     * @param
     * @return java.util.List<java.lang.String>
     * @author lishicheng
     * @date 2025/7/23 15:26
     */
    @Query("MATCH (device:Device) RETURN device.typeId")
    List<String> findAllTypeId();

    /**
     * 根据typeId查找设备节点
     * @param typeId
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2024/8/5 10:19
     */
    DeviceNode findByTypeId(String typeId);

    /**
     * 根据筒位置、洗涤类型和程序名查询程序参数
     * @param typeId
     * @param washType
     * @param unitIndex
     * @param programNameList
     * @return java.util.List<com.haier.voice.ogm.model.IncludeRelationship>
     * @author lishicheng
     * @date 2025/1/11 15:13
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {washType:$washType, unitIndex:$unitIndex}]->(program:Program) " +
            "WHERE r.programName in $programNameList RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByTypeAndUnit(String typeId, String washType, String unitIndex, List<String> programNameList);

    /**
     * 根据筒位置和程序名查询程序参数
     * @param typeId
     * @param unitIndex
     * @param programNameList
     * @return java.util.List<com.haier.voice.ogm.model.IncludeRelationship>
     * @author lishicheng
     * @date 2025/1/11 15:16
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {unitIndex:$unitIndex}]->(program:Program) " +
            "WHERE r.programName in $programNameList RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByUnit(String typeId, String unitIndex, List<String> programNameList);

    /**
     * 根据程序名查询程序参数
     * @param typeId
     * @param programNameList
     * @return java.util.List<com.haier.voice.ogm.model.IncludeRelationship>
     * @author lishicheng
     * @date 2025/1/11 15:17
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include]->(program:Program) " +
            "WHERE r.programName in $programNameList RETURN device,collect(r),collect(program)")
    DeviceNode findInclude(String typeId, List<String> programNameList);

    /**
     * 根据typeId、程序名查询参数
     * @param typeId
     * @param programNameList   程序名
     * @return java.util.List<com.haier.voice.ogm.model.IncludeRelationship>
     * @author lishicheng
     * @date 2024/8/6 17:21
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {washType:$washType}]->(program:Program) " +
            "WHERE r.programName in $programNameList RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByType(String typeId, String washType, List<String> programNameList);

    /**
     * 根据typeId、程序上报代码、筒位置查询参数
     *
     * @param typeId
     * @param code      程序上报代码
     * @param unitIndex 筒位置
     * @return java.util.List<com.haier.voice.ogm.model.IncludeRelationship>
     * @author lishicheng
     * @date 2024/8/6 17:21
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {code:$code, unitIndex:$unitIndex}]->(program:Program) " +
            "RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByCode(String typeId, String code, String unitIndex);

    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {code:$code, unitIndex:$unitIndex, washType:$washType}]->(program:Program) " +
            "RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByCode(String typeId, String code, String unitIndex, String washType);

    /**
     * 查询设备支持多少程序,按照洗涤类型分组统计
     * @param typeId
     * @return java.util.List<java.util.List < java.lang.Integer>>
     * @author lishicheng
     * @date 2024/12/26 18:26
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {programType:'machine'}]->(program:Program) " +
            "RETURN device,collect(r),collect(program)")
    DeviceNode findPrograms(String typeId);

    /**
     * 根据参数值+ 洗涤类型 查询
     * @param typeId
     * @param washType
     * @param paramValue
     * @param paramScopeCode
     * @param defaultTimeCode
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2025/7/24 16:06
     */
    @Query("MATCH (device:Device {typeId:$typeId})-[r:Include {washType:$washType, programType:'machine'}]->(program:Program) " +
            "where $paramValue in r[$paramScopeCode] WITH device,r,program ORDER BY r[$defaultTimeCode] RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByParamValue(String typeId, String washType, int paramValue, String paramScopeCode, String defaultTimeCode);

    /**
     * 根据参数值查询
     * @param typeId
     * @param paramValue
     * @param paramScopeCode
     * @param defaultTimeCode
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2025/7/24 16:08
     */
    @Query("MATCH (device:Device {typeId:$typeId})-[r:Include {programType:'machine'}]->(program:Program) " +
            "where $paramValue in r[$paramScopeCode] WITH device,r,program ORDER BY r[$defaultTimeCode] RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByParamValue(String typeId, int paramValue, String paramScopeCode, String defaultTimeCode);

    /**
     * 根据参数值+ 洗涤类型+ 筒位置 查询
     * @param typeId
     * @param unitIndex
     * @param washType
     * @param paramValue
     * @param paramScopeCode
     * @param defaultTimeCode
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2025/7/24 16:08
     */
    @Query("MATCH (device:Device {typeId:$typeId})-[r:Include {unitIndex:$unitIndex, washType:$washType, programType:'machine'}]->(program:Program) " +
            "where $paramValue in r[$paramScopeCode] WITH device,r,program ORDER BY r[$defaultTimeCode] RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByParamValueAndUnit(String typeId, String unitIndex, String washType, int paramValue, String paramScopeCode, String defaultTimeCode);

    /**
     * 根据参数值+ 筒位置 查询
     * @param typeId
     * @param unitIndex
     * @param paramValue
     * @param paramScopeCode
     * @param defaultTimeCode
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2025/7/24 16:09
     */
    @Query("MATCH (device:Device {typeId:$typeId})-[r:Include {unitIndex:$unitIndex, programType:'machine'}]->(program:Program) " +
            "where $paramValue in r[$paramScopeCode] WITH device,r,program ORDER BY r[$defaultTimeCode] RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByParamValueAndUnit(String typeId, String unitIndex, int paramValue, String paramScopeCode, String defaultTimeCode);

    /**
     * 根据参数+洗涤类型 对程序排序
     * @param typeId
     * @param washType
     * @param paramDefaultCode
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2025/7/24 16:10
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {washType:$washType, programType:'machine'}]->(program:Program) " +
            "WHERE r[$paramDefaultCode] is not NULL WITH device,r,program ORDER BY r[$paramDefaultCode] RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByParamDefault(String typeId, String washType, String paramDefaultCode);

    /**
     * 根据参数 对程序排序
     * @param typeId
     * @param paramDefaultCode
     * @return com.haier.voice.ogm.model.DeviceNode
     * @author lishicheng
     * @date 2025/7/24 16:13
     */
    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {programType:'machine'}]->(program:Program) " +
            "WHERE size(r[$paramDefaultCode]) > 1 RETURN device,collect(r),collect(program)")
    DeviceNode findIncludeByParamDefault(String typeId, String paramDefaultCode);

    @Query(value = "MATCH (device:Device {typeId:$typeId})-[r:Include {washType:$washType, programType:'machine'}]->(program:Program) " +
            "RETURN device,collect(r),collect(program)")
    DeviceNode findProgramsByWashType(String typeId, String washType);

}
