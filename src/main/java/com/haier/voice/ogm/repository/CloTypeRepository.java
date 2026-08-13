package com.haier.voice.ogm.repository;

import com.haier.voice.ogm.model.CloTypeNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

public interface CloTypeRepository extends Neo4jRepository<CloTypeNode, String> {
    @Query(value = "MATCH (cloType:CloType {name:$name}) return cloType")
    CloTypeNode findByName(String name);

    @Query(value = "UNWIND $cloTypeNameList as type_name MATCH (cloType:CloType) where type_name in cloType.alias WITH cloType ORDER BY cloType.priority Desc with collect(cloType) as cloTypes return cloTypes")
    List<CloTypeNode> findCloType(List<String> cloTypeNameList);

}

