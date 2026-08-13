package com.haier.voice.ogm.repository;

import com.haier.voice.ogm.model.CloMaterialNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

public interface CloMaterialRepository extends Neo4jRepository<CloMaterialNode, String> {
    @Query(value = "MATCH (cloMaterial:CloMaterial {name:$name}) return cloMaterial")
    CloMaterialNode findByName(String name);

    @Query(value = "UNWIND $cloMaterialNameList as materialName MATCH (cloMaterial:CloMaterial) where materialName in cloMaterial.alias WITH cloMaterial ORDER BY cloMaterial.priority Desc with collect(cloMaterial) as cloMaterials return cloMaterials")
    List<CloMaterialNode> findCloMaterial(List<String> cloMaterialNameList);

}

