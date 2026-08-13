package com.haier.voice.constants;

/**
 * milvus检索库的常量
 * Created by 21033494 on 2025/11/4
 */
public class MilvusConstants {
    public static final int DATA_DIM = 768;
    public static final int TOP_K = 10;
    public static final String EMBEDDING_NAME = "embeddings";
    public static final String INDEX_TYPE = "IVF_FLAT";
    public static final String METRIC_TYPE = "L2";
    public static final int N_LIST = 1024;
    /**
     * 问答的集合
     */
    public static final String COLLECTION_FAQ_NAME = "VOICE_FAQ";
    public static final String COLLECTION_FAQ_DESC = "FAQ_KB";
    /**
     * 智能体的集合
     */
    public static final String COLLECTION_AGENT_NAME = "AGENT";
    public static final String COLLECTION_AGENT_DESC = "AGENT_KB";
    /**
     * 问答的人工录入
     */
    public static final String PARTITION_FAQ_ART = "ART";
    /**
     * 问答的缓存
     */
    public static final String PARTITION_FAQ_CACHE = "CACHE";
    /**
     * 智能体的人工录入
     */
    public static final String PARTITION_AGENT_ART = "ART";
    /**
     * 智能体的电子说明书
     */
    public static final String PARTITION_AGENT_ELEC = "ELEC";
}
