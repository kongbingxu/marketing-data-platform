package com.br.marketing.infrastructure.constant;

/**
 * MQ的配置信息
 * 命名规范
 *  路由键使用 . 进行分隔
 *  队列使用 _ 进行分隔
 */
public class MqConstants {

    //营销平台交换机
    public static final String MARKETINGEXCHANGER_NAME = "gate";

    //营销平台死信交换机
    public static final String MARKETINGEXCHANGER_DEAD_NAME = "deadgate";


    //自动化下发 通用消费队列
    public static final String MRP_UNIVERSAL_TRANSFER_NEXUS = "mrp_universal_transfer_nexus";

    public static final String MRP_UNIVERSAL_TRANSFER_NEXUS_DEAD = "mrp_universal_transfer_nexus_dead";

    //营销智能规则-流程入口
    public static final String MRP_PROCESS_DISPATCHER = "mrp_process_dispatcher";

    /** 消费未知异常的消息死信队列 */
    public static final String MRP_NEXUS_COMMON_UNKONW_DEAD = "Mrp_Nexus_Common_Unknow_Dead";

    public static final String ROUTING_KEY_MRP_UNIVERSAL_TRANSFER = "Mrp.Universal.Transfer.Nexus";

    public static final String ROUTING_KEY_MRP_PROCESS_DISPATCHER = "Mrp.Process.Dispatcher";

    public static final String ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD = "Mrp.Universal.Transfer.Nexus.Dead";

    /** 消费未知异常的消息死信路由键 */
    public static final String ROUTING_KEY_MRP_NEXUS_COMMON_UNKONW_DEAD = "Mrp.Nexus.Common.Unknow.Dead";

    //静置处理延迟队列 1h
    public static final String MRP_UNIVERSAL_HOUR_RECEIVE_DELAY = "Mrp_Universal_Receive_Delay_Hour";
    //静置处理延迟队列 0.5h
    public static final String MRP_UNIVERSAL_HALF_HOUR_RECEIVE_DELAY = "Mrp_Universal_Receive_Delay_HalfHour";


    //静置处理延迟队列routingKey  1h
    public static final String ROUTING_KEY_HOUR_RECEIVE_DELAY = "Mrp.Universal.Receive.Delay.Hour";
    //静置处理延迟队列routingKey  0.5h
    public static final String ROUTING_KEY_HALF_HOUR_RECEIVE_DELAY = "Mrp.Universal.Receive.Delay.HalfHour";


}
