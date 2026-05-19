package com.br.marketing.infrastructure.service.event.rabbitmq;


import com.br.marketing.common.result.Result;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;

import java.util.function.Function;


public interface IConsumerService {


    /**
     * rabbitMQ消费端
     * @param channel 渠道
     * @param message 消费消息
     * @param method 消费业务
     * @param t 消费信息
     * @param retryRouteKey 重试路由key
     * @param <T> 消费消息类型
     */
    <T> void consumerRun(Channel channel, Message message, Function<T, Result<Boolean>> method, T t, String retryRouteKey);

}
