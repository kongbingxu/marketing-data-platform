package com.br.marketing.common.constants.rocketmq;

/**
 * Topic:marketing_dead 死信专用 相关的配置类
 * @Author yu.xia@brgroup.com
 * @Date 2024/8/20 20:20
 */
public class MarketingDeadConstants {
    public static final String TOPIC = "marketing_dead";

//    Tag 开始
    /** 消费未知异常的消息死信路由键 */
    public static final String TAG_MRP_NEXUS_COMMON_UNKNOWN_DEAD = "Mrp.Nexus.Common.Unknown.Dead";
//    Tag 结束


//    consumerGroup 开始
    /** 消费未知异常的消息死信队列 */
    public static final String CG_MRP_NEXUS_COMMON_UNKNOWN_DEAD = "Mrp_Nexus_Common_Unknown_Dead";
//    consumerGroup 结束

}
