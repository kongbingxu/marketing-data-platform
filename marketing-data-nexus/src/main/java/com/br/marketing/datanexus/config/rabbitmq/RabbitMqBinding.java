package com.br.marketing.datanexus.config.rabbitmq;

import com.br.marketing.common.util.MQConstants;
import com.br.marketing.infrastructure.constant.MqConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;


@Configuration
public class RabbitMqBinding {

    private static final Logger log = LoggerFactory.getLogger(RabbitMqBinding.class);
    public static final int MQ_LISTENER = 2;


    @Resource
    @Qualifier(MqConstants.MARKETINGEXCHANGER_NAME)
    TopicExchange gateExchange;

    @Resource
    @Qualifier(MqConstants.MARKETINGEXCHANGER_DEAD_NAME)
    TopicExchange deadGateExchange;

    /**
     * 消费队列-通用转化队列
     *
     * @return
     */
    @Bean(name = MqConstants.MRP_UNIVERSAL_TRANSFER_NEXUS)
    public Queue universalTransferNexusQueue() {
        return new Queue(MqConstants.MRP_UNIVERSAL_TRANSFER_NEXUS, true);
    }


    /**
     * 绑定交换机- 发送消息到延迟队列
     *
     * @return
     */
    @Bean
    public Binding universalTransferNexusQueueBindDead() {
        return BindingBuilder.bind(universalTransferNexusQueue())
                .to(deadGateExchange)
                .with(MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD);
    }

    @Bean(name = MqConstants.MRP_NEXUS_COMMON_UNKONW_DEAD)
    public Queue mrpNexusCommonUnkonwDeadQueue() {
        return new Queue(MqConstants.MRP_NEXUS_COMMON_UNKONW_DEAD, true);
    }

    @Bean
    public Binding mrpNexusCommonUnkonwDeadQueueBinding() {
        return BindingBuilder.bind(mrpNexusCommonUnkonwDeadQueue())
                .to(gateExchange)
                .with(MqConstants.ROUTING_KEY_MRP_NEXUS_COMMON_UNKONW_DEAD);
    }



    /**
     * 延迟队列-通用转化错误重试延迟队列
     *
     * @return
     */
    @Bean(name = MqConstants.MRP_UNIVERSAL_TRANSFER_NEXUS_DEAD)
    public Queue universalTransferErrorDelayQueue() {
        Map<String, Object> args = new HashMap<>(2);
        // x-dead-letter-exchange    这里声明当前队列绑定的死信交换机
        args.put("x-dead-letter-exchange", MqConstants.MARKETINGEXCHANGER_DEAD_NAME);
        // x-dead-letter-routing-key  这里声明当前队列的死信路由key
        args.put("x-dead-letter-routing-key", MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD);
        // x-message-ttl  声明队列的TTL 5分钟静置时间
        args.put("x-message-ttl", 300000);
        return QueueBuilder.durable(MqConstants.MRP_UNIVERSAL_TRANSFER_NEXUS_DEAD).withArguments(args).build();
    }


    /**
     * 绑定交换机- 发送消息到延迟队列
     *
     * @return
     */
    @Bean
    public Binding universalTransferQueueErrorDelayBinding() {
        return BindingBuilder.bind(universalTransferErrorDelayQueue())
                .to(gateExchange)
                .with(MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD);
    }


    /**
     * 延迟队列-1小时
     *
     * @return
     */
    @Bean(name = MqConstants.MRP_UNIVERSAL_HOUR_RECEIVE_DELAY)
    public Queue universalTransferDelayQueue() {
        Map<String, Object> args = new HashMap<>(2);
        // x-dead-letter-exchange    这里声明当前队列绑定的死信交换机
        args.put("x-dead-letter-exchange", MqConstants.MARKETINGEXCHANGER_DEAD_NAME);
        // x-dead-letter-routing-key  这里声明当前队列的死信路由key
        args.put("x-dead-letter-routing-key", MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD);
        // x-message-ttl  声明队列的TTL
        return QueueBuilder.durable(MqConstants.MRP_UNIVERSAL_HOUR_RECEIVE_DELAY).withArguments(args).build();
    }

    /**
     * 绑定交换机- 发送消息到1小时延迟队列
     *
     * @return
     */
    @Bean
    public Binding universalTransferQueueDelayBinding() {
        return BindingBuilder.bind(universalTransferDelayQueue())
                .to(gateExchange)
                .with(MqConstants.ROUTING_KEY_HOUR_RECEIVE_DELAY);
    }

    /**
     * 延迟队列-半小时
     *
     * @return
     */
    @Bean(name = MqConstants.MRP_UNIVERSAL_HALF_HOUR_RECEIVE_DELAY)
    public Queue universalTransferDelayHalfHourQueue() {
        Map<String, Object> args = new HashMap<>(2);
        // x-dead-letter-exchange    这里声明当前队列绑定的死信交换机
        args.put("x-dead-letter-exchange", MqConstants.MARKETINGEXCHANGER_DEAD_NAME);
        // x-dead-letter-routing-key  这里声明当前队列的死信路由key
        args.put("x-dead-letter-routing-key", MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD);
        // x-message-ttl  声明队列的TTL
        args.put("x-message-ttl", 1800000);
        return QueueBuilder.durable(MqConstants.MRP_UNIVERSAL_HALF_HOUR_RECEIVE_DELAY).withArguments(args).build();
    }

    /**
     * 绑定交换机- 发送消息到半小时延迟队列
     *
     * @return
     */
    @Bean
    public Binding universalTransferQueueDelayHalfHourBinding() {
        return BindingBuilder.bind(universalTransferDelayHalfHourQueue())
                .to(gateExchange)
                .with(MqConstants.ROUTING_KEY_HALF_HOUR_RECEIVE_DELAY);
    }


}
