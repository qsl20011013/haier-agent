package com.haier.voice.constants;

/**
 * Created by lishicheng on 2025/7/26
 */
public class WasherAgentConstant {
    /**
     * 思考模型 不使用思考模式的标志
     */
    public static final String TOOL_CONTEXT_KEY = "washerAgentParam";
    /**
     * 智慧洗 参数默认值
     */
    public static final String DEFAULT_PARAM = "default";
    /**
     * 思考模型 不使用思考模式的标志
     */
    public static final String THINK = "/no_think";
    public static final String QUESTION = "根据历史信息明确用户的问题";
    public static final String ALL_WASH_TYPE_DESC = "衣物处理方式选项: {1=洗涤, 2=烘干, 3=洗涤加烘干, 4=空气洗，对衣物护理，非洗涤程序, 5=内筒自清洁，非洗涤程序, 6=对衣物进行保养，非洗涤程序, 8=湿洗} 默认: 1 ";
    public static final String LABEL = "用户问题及解决方法中涉及到衣物信息、污渍信息、环境信息等关键词";
    public static final String RESN_LABEL = "用户问题及解决方法中涉及到衣物信息、污渍信息、时间信息、环境信息等关键词";
    /**
     * 所有程序参数的描述
     */
    public static final String ALL_PARAM_DESC = "用户查询的程序参数选项: {rinseTimes=漂洗次数, washTemp=洗涤温度, mainWashTime=主洗(洗涤)时间, dryerLevel=干燥度, dryerTempLevel=烘干温度等级, runTime=总运行时间, waterLevel=水位, waterFlowLevel=水流强度, dryerTime=烘干时间, spinSpeed=脱水转速} 默认：runTime";
    public static final String RESN_PARAM_DESC = "用户查询的程序参数选项: {washTemp=洗涤温度, dryerLevel=干燥度, dryerTempLevel=烘干温度等级, runTime=运行时间, waterLevel=水位, waterFlowLevel=水流强度, dryerTime=烘干时间, spinSpeed=脱水转速} 默认：runTime";


    /**
     * 工具描述
     */
//    public static final String RECOMMEND_BY_CLOTH_DESC = "根据衣物类型、衣物材质、脏污程度、污渍、时间等信息推荐程序，帮助用户处理衣物。也可以根据用户需求，设置用户想要的程序。";
    public static final String RECOMMEND_BY_CLOTH_DESC = "根据衣物类型、衣物材质、脏污程度、污渍、预约时间等信息推荐程序。也可以根据用户需求，设置用户想要的程序。";
//    public static final String RECOMMEND_AND_PARAM_QUERY = "程序推荐和程序参数查询。";
    public static final String RECOMMEND_AND_PARAM_QUERY = "根据衣物类型、衣物材质、脏污程度、污渍、预约时间等信息推荐程序。也可以查询程序的参数。";
    public static final String RECOMMEND_BY_RESN_DESC = "在用户指定时间处理衣服，更加关注洗涤时间，满足用户需求。";
    public static final String STATUS_DESC = "根据设备的运行状态解决用户问题，如：查询状态、查询故障、查询告警信息。";
    public static final String PROPERTY_DESC = "查询设备的品牌、型号信息、属性、功能亮点等基本信息。";
    public static final String OTHER_DESC = "查询设备功能、使用说明、其他日常使用问题等。";

    /**
     * 工具中回复中涉及的内容
     */
    public static final String RES_VIDEO_PREFIX = "参考以下视频：";
    public static final String RES_WISDOM_PREFIX = "设备的回复：";
    public static final String RES_GUIDE_PREFIX = "";
    public static final String RES_GUIDE_SUFFIX = "以上是工具的执行结果提供给你进行参考，引导用户“启动”";
    public static final String RES_GUIDE_SUFFIX2 = "处理好了以后。对我说启动就可以了。";
    public static final String RES_RECOMMEND_PREFIX = "推荐使用";
    public static final String RES_THINK = "推理过程：";
    public static final String NEED_PRE_PROCESS_PREFIX = "污渍需要预处理一下";
    public static final String RAG_PREFIX = "我找到了以下资料提供你进行参考：";
    public static final String RAG_SUFFIX = "回复要简洁。";

}
