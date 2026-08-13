package com.haier.voice.utils;

import com.google.gson.JsonObject;
import io.milvus.v2.client.MilvusClientV2;
import io.milvus.v2.common.ConsistencyLevel;
import io.milvus.v2.common.IndexParam;
import io.milvus.v2.service.collection.request.*;
import io.milvus.v2.service.collection.response.DescribeCollectionResp;
import io.milvus.v2.service.collection.response.ListCollectionsResp;
import io.milvus.v2.service.index.request.DropIndexReq;
import io.milvus.v2.service.partition.request.*;
import io.milvus.v2.service.vector.request.DeleteReq;
import io.milvus.v2.service.vector.request.InsertReq;
import io.milvus.v2.service.vector.request.QueryReq;
import io.milvus.v2.service.vector.request.SearchReq;
import io.milvus.v2.service.vector.request.data.BaseVector;
import io.milvus.v2.service.vector.response.DeleteResp;
import io.milvus.v2.service.vector.response.InsertResp;
import io.milvus.v2.service.vector.response.QueryResp;
import io.milvus.v2.service.vector.response.SearchResp;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

/**
 * milvus使用工具类
 * Created by lishicheng on 2024/10/22
 */
@Slf4j
public class MilvusUtils {

    /**
     * 库中的集合列表
     * @param milvusClient
     * @return void
     * @author lishicheng
     * @date 2025/3/5 15:35
     */
    public static List<String> listCollections(MilvusClientV2 milvusClient) {
        ListCollectionsResp response = milvusClient.listCollections();
        log.info("listCollections {}", response.getCollectionNames());
        return response.getCollectionNames();
    }

    /**
     * 删除collection
     * @param collectionName
     * @return Success
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static void dropCollection(MilvusClientV2 milvusClient, String collectionName) {
        milvusClient.dropCollection(DropCollectionReq.builder()
                .collectionName(collectionName)
                .build());
        log.info("drop collection {}", collectionName);
    }

    /**
     * 判断是否有这个collection
     * @param collectionName
     * @return
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static boolean hasCollection(MilvusClientV2 milvusClient, String collectionName) {
        return milvusClient.hasCollection(HasCollectionReq.builder()
                .collectionName(collectionName)
                .build());
    }

    /**
     * 加载collection，插入数据后要加载collection到内存中，否则无法查询数据
     * @param collectionName
     * @return Success
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static void loadCollection(MilvusClientV2 milvusClient, String collectionName) {
        milvusClient.loadCollection(LoadCollectionReq.builder()
                .collectionName(collectionName)
                .build());
        log.info("load collection {}", collectionName);
    }

    /**
     * 查询结束后释放collection
     * @param collectionName
     * @return Success
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static void releaseCollection(MilvusClientV2 milvusClient, String collectionName) {
        milvusClient.releaseCollection(ReleaseCollectionReq.builder()
                .collectionName(collectionName)
                .build());
        log.info("release collection {}", collectionName);
    }

    /**
     * 描述collection
     * @param collectionName
     * @return
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static DescribeCollectionResp describeCollection(MilvusClientV2 milvusClient, String collectionName) {
        DescribeCollectionResp response = milvusClient.describeCollection(DescribeCollectionReq.builder()
                .collectionName(collectionName)
                .build());
        log.info(response.toString());
        return response;
    }

    /**
     * 创建partition
     * @param collectionName
     * @param partitionName
     * @return Success
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static void createPartition(MilvusClientV2 milvusClient, String collectionName, String partitionName) {
        milvusClient.createPartition(CreatePartitionReq.builder()
                .collectionName(collectionName)
                .partitionName(partitionName)
                .build());
        log.info("{} create partition {}", collectionName, partitionName);
    }

    /**
     * 集合下的分区列表
     * @param milvusClient
     * @param collectionName
     * @return List<String>
     * @author lishicheng
     * @date 2025/3/5 15:42
     */
    public static List<String> listPartitions(MilvusClientV2 milvusClient, String collectionName) {
        List<String> partitions = milvusClient.listPartitions(ListPartitionsReq.builder()
                .collectionName(collectionName)
                .build());
        log.info("{} listPartitions {}", collectionName, partitions);
        return partitions;
    }

    /**
     * 删除partition
     * @param collectionName
     * @param partitionName
     * @return Success
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static void dropPartition(MilvusClientV2 milvusClient, String collectionName, String partitionName) {
        milvusClient.dropPartition(DropPartitionReq.builder()
                .collectionName(collectionName)
                .partitionName(partitionName)
                .build());
        log.info("drop partition {}", partitionName);
    }

    /**
     * 判断是否存在partition
     * @param collectionName
     * @param partitionName
     * @return
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static Boolean hasPartition(MilvusClientV2 milvusClient, String collectionName, String partitionName) {
        return milvusClient.hasPartition(HasPartitionReq.builder()
                .collectionName(collectionName)
                .partitionName(partitionName)
                .build());
    }

    /**
     * 删除向量索引
     * @param collectionName
     * @return Success
     * @author lishicheng
     * @date 2023/12/14 10:26
     */
    public static void dropIndex(MilvusClientV2 milvusClient, String collectionName, String indexName) {
        milvusClient.dropIndex(DropIndexReq.builder()
                .collectionName(collectionName)
                .indexName(indexName)
                .build());
        log.info("drop index {}", indexName);
    }

    /**
     * 删除partition中的数据
     * @param collectionName
     * @param ids
     * @return
     * @author lishicheng
     * @date 2023/12/14 13:35
     */
    public static void delete(MilvusClientV2 milvusClient, String collectionName, List<Object> ids) {
        DeleteResp response = milvusClient.delete(DeleteReq.builder()
                .collectionName(collectionName)
                .ids(ids)
                .build());
        log.info("delete Count: {}", response.getDeleteCnt());
    }

    /**
     * 插入数据
     * @param collectionName
     * @param partitionName
     * @param rows
     * @return
     * @author lishicheng
     * @date 2023/12/14 13:35
     */
    public static void insert(MilvusClientV2 milvusClient, String collectionName, String partitionName, List<JsonObject> rows) {
        InsertResp response = milvusClient.insert(InsertReq.builder()
                .collectionName(collectionName)
                .partitionName(partitionName)
                .data(rows)
                .build());
        log.info("insertCount: {}", response.getInsertCnt());
    }

    /**
     * 查询检索库
     * @param collectionName
     * @param partitionNames
     * @param vectors
     * @param outFields
     * @param expr
     * @return
     * @author lishicheng
     * @date 2023/12/14 13:35
     */
    public static List<List<SearchResp.SearchResult>> search(MilvusClientV2 milvusClient, String collectionName, List<String> partitionNames,
                                                             List<BaseVector> vectors, List<String> outFields, String expr, String vectorField,
                                                             IndexParam.MetricType metricType, Integer topK, Map<String, Object> searchParams,
                                                             ConsistencyLevel consistencyLevel) {
        long begin = System.currentTimeMillis();
        SearchResp response = milvusClient.search(SearchReq.builder()
                .collectionName(collectionName)
                .metricType(metricType)
                .outputFields(outFields)
                .topK(topK)
                .annsField(vectorField)
                .data(vectors)
                .filter(expr)
                .searchParams(searchParams)
                .consistencyLevel(consistencyLevel)
                .partitionNames(partitionNames)
                .build());
        long end = System.currentTimeMillis();
        long cost = (end - begin);
        log.info("Search time cost: " + cost + "ms");
        return response.getSearchResults();
    }

    /**
     * 更具表达式查询数据库，表达式不能为空
     * @param milvusClient
     * @param collectionName
     * @param partitionNames
     * @param expr
     * @param consistencyLevel
     * @param outFields
     * @return io.milvus.param.R<io.milvus.grpc.QueryResults>
     * @author lishicheng
     * @date 2024/11/30 10:39
     */
    public static List<QueryResp.QueryResult> query(MilvusClientV2 milvusClient, String collectionName, List<String> partitionNames, String expr,
                                                    ConsistencyLevel consistencyLevel, List<String> outFields) {
        QueryResp response = milvusClient.query(QueryReq.builder()
                .collectionName(collectionName)
                .consistencyLevel(consistencyLevel)
                .filter(expr)
                .outputFields(outFields)
                .partitionNames(partitionNames)
                .build());
        return response.getQueryResults();
    }
}
