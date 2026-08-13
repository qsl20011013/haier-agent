package com.haier.voice.component.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.haier.voice.constants.MilvusConstants;
import com.haier.voice.utils.MilvusUtils;
import io.milvus.v2.client.ConnectConfig;
import io.milvus.v2.client.MilvusClientV2;
import io.milvus.v2.common.ConsistencyLevel;
import io.milvus.v2.common.DataType;
import io.milvus.v2.common.IndexParam;
import io.milvus.v2.service.collection.request.AddFieldReq;
import io.milvus.v2.service.collection.request.CreateCollectionReq;
import io.milvus.v2.service.vector.request.data.BaseVector;
import io.milvus.v2.service.vector.request.data.FloatVec;
import io.milvus.v2.service.vector.response.SearchResp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 知识问答检索库操作方案
 * Created by lishicheng on 2024/11/30
 */
@Slf4j
@Component
public class MilvusMaker {

    @Value("${milvus.uri}")
    private String uri;

    @Value("${milvus.username}")
    private String username;

    @Value("${milvus.password}")
    private String password;

    @Resource
    private EmbeddingMaker embeddingMaker;

    private static IndexParam.MetricType METRIC_TYPE;
    private static IndexParam.IndexType INDEX_TYPE;

    private static MilvusClientV2 milvusClient;

    /**
     * 在构造体初始化->变量注入以后自动调用
     */
    @PostConstruct
    public void init() {
        METRIC_TYPE = IndexParam.MetricType.valueOf(MilvusConstants.METRIC_TYPE);
        INDEX_TYPE = IndexParam.IndexType.valueOf(MilvusConstants.INDEX_TYPE);
        milvusClient = new MilvusClientV2(ConnectConfig.builder()
                .uri(uri)
                .build());
    }

    /**
     * 创建向量检索库
     * @param
     * @return void
     * @author lishicheng
     * @date 2024/11/30 13:42
     */
    public boolean createAgentCollection() {
        try {
            CreateCollectionReq.CollectionSchema collectionSchema = CreateCollectionReq.CollectionSchema.builder()
                    .build();
            // 定义id主键，非自动增长
            collectionSchema.addField(AddFieldReq.builder()
                    .fieldName("id")
                    .dataType(io.milvus.v2.common.DataType.VarChar)
                    .isPrimaryKey(Boolean.TRUE)
                    .maxLength(32)
                    .build());
            // category
            collectionSchema.addField(AddFieldReq.builder()
                    .fieldName("category")
                    .dataType(io.milvus.v2.common.DataType.VarChar)
                    .maxLength(32)
                    .build());
            // productCode 产品编码
            collectionSchema.addField(AddFieldReq.builder()
                    .fieldName("productCode")
                    .dataType(io.milvus.v2.common.DataType.VarChar)
                    .maxLength(64)
                    .build());
            // 标题
            collectionSchema.addField(AddFieldReq.builder()
                    .fieldName("title")
                    .dataType(io.milvus.v2.common.DataType.VarChar)
                    .maxLength(256)
                    .build());
            // 段落
            collectionSchema.addField(AddFieldReq.builder()
                    .fieldName("paragraph")
                    .dataType(io.milvus.v2.common.DataType.VarChar)
                    .maxLength(2048)
                    .build());
            // 向量
            collectionSchema.addField(AddFieldReq.builder()
                    .fieldName(MilvusConstants.EMBEDDING_NAME)
                    .dataType(io.milvus.v2.common.DataType.FloatVector)
                    .dimension(MilvusConstants.DATA_DIM)
                    .build());

            List<IndexParam> indexes = new ArrayList<>();
            Map<String,Object> extraParams = new HashMap<>();
            extraParams.put("nlist", MilvusConstants.N_LIST);
            indexes.add(IndexParam.builder()
                    .fieldName(MilvusConstants.EMBEDDING_NAME)
                    .indexName(MilvusConstants.EMBEDDING_NAME)
                    .indexType(INDEX_TYPE)
                    .metricType(METRIC_TYPE)
                    .extraParams(extraParams)
                    .build());

            CreateCollectionReq requestCreate = CreateCollectionReq.builder()
                    .collectionName(MilvusConstants.COLLECTION_AGENT_NAME)
                    .description(MilvusConstants.COLLECTION_AGENT_DESC)
                    .numShards(2)
                    .collectionSchema(collectionSchema)
                    .indexParams(indexes)
                    .consistencyLevel(ConsistencyLevel.EVENTUALLY)
                    .build();
            milvusClient.createCollection(requestCreate);
            // 一定要加载collection，否则无法在内存中查询数据
            MilvusUtils.loadCollection(milvusClient, MilvusConstants.COLLECTION_AGENT_NAME);
            return true;
        } catch (Exception e) {
            log.error("创建智能体检索库出现异常", e);
        }
        return false;
    }

    public List<List<SearchResp.SearchResult>> search(String text, String partitionName, String expr) {
        List<String> partitionNames;
        if (StrUtil.isNotBlank(partitionName)) {
            if (!checkPartition(MilvusConstants.COLLECTION_AGENT_NAME, partitionName)) {
                return new ArrayList<>();
            }
            partitionNames = Collections.singletonList(partitionName);
        } else {
            partitionNames = getPartitionNames(MilvusConstants.COLLECTION_AGENT_NAME);
        }
        // 文本转向量
        List<List<Float>> vectors = embeddingMaker.textToVector(Collections.singletonList(text));
        List<BaseVector> anns = vectors.stream()
                .map(FloatVec::new)
                .collect(Collectors.toList());
        List<String> outFields = Arrays.asList("id", "category", "productCode", "title", "paragraph");
        Map<String,Object> searchParams = new HashMap<>();
        searchParams.put("nprobe", MilvusConstants.TOP_K);
        return MilvusUtils.search(
                milvusClient,
                MilvusConstants.COLLECTION_AGENT_NAME,
                partitionNames,
                anns,
                outFields,
                expr,
                MilvusConstants.EMBEDDING_NAME,
                METRIC_TYPE,
                MilvusConstants.TOP_K,
                searchParams,
                ConsistencyLevel.EVENTUALLY
        );
    }

    /**
     * 获取collection下的所有partitionName
     * @param
     * @return java.util.List<java.lang.String>
     * @author lishicheng
     * @date 2024/11/30 13:40
     */
    public List<String> getPartitionNames(String collectionName) {
        return MilvusUtils.listPartitions(milvusClient, collectionName);
    }

    public boolean createPartition(String collectionName, String partitionName) {
        try {
            MilvusUtils.createPartition(milvusClient, collectionName, partitionName);
            return true;
        } catch (Exception e) {
            log.error("创建partition出现异常", e);
        }
        return false;
    }

    public boolean checkPartition(String collectionName, String partitionName) {
        if (!MilvusUtils.hasCollection(milvusClient, collectionName)) {
            return createAgentCollection() && createPartition(collectionName, partitionName);
        } else if (!MilvusUtils.hasPartition(milvusClient, collectionName, partitionName)) {
            return createPartition(collectionName, partitionName);
        } else {
            return true;
        }
    }

    /**
     * 查询QA，并整合为一个段落
     * @param query
     * @return java.lang.String
     * @author lishicheng
     * @date 2025/8/22 16:22
     */
    public String searchQAText(String query, String productCode) {
        Map<String, String> qaMap = new HashMap<>();
        String expr = String.format("productCode in [\"%s\", \"\"]", productCode);
        List<List<SearchResp.SearchResult>> searchResults = search(query, "", expr);
        for (SearchResp.SearchResult result : searchResults.get(0)) {
            String title = result.getEntity().get("title").toString();
            String paragraph = result.getEntity().get("paragraph").toString();
            if (StrUtil.isBlank(paragraph)) {
                continue;
            }
            qaMap.put(title, paragraph);
        }
        if (CollectionUtils.isEmpty(qaMap)) {
            return "";
        } else {
            return JSONUtil.toJsonStr(qaMap);
        }
    }
}
