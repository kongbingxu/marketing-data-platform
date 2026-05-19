package com.br.marketing.infrastructure.service.event.rabbitmq.impl;


import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.extraction.model.entity.context.MqIdempotentContext;
import com.br.marketing.infrastructure.service.AlarmApiClient;
import com.br.marketing.infrastructure.service.event.rabbitmq.IConsumerService;
import com.br.marketing.infrastructure.service.event.rabbitmq.IRabbitMqProducer;
import com.rabbitmq.client.Channel;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;

@Service
public class ConsumerServiceImpl implements IConsumerService {

    @Resource
    private AlarmApiClient alarmClient;

    private static final Logger log = LoggerFactory.getLogger(ConsumerServiceImpl.class);

    @Autowired
    private IRabbitMqProducer producter;

    public static Boolean consumerDownStatus = Boolean.FALSE;

    /**
     * rabbitMQ消费端
     *
     * @param channel       渠道
     * @param message       消费消息
     * @param method        消费业务
     * @param t             消费信息
     * @param retryRouteKey 重试路由key
     * @param <T>           消费消息类型
     */
    @Override
    public <T> void consumerRun(Channel channel, Message message, Function<T, Result<Boolean>> method, T t, String retryRouteKey) {
        try {
            /**
             * 下线标识，不在消费消息
             */
            if (consumerDownStatus) {
                log.warn("服务下线，消费者不在接收新的流量");
                Thread.sleep(10000L);
                log.warn("服务下线，消费者休眠时间到");
            }

            // 设置tag到ThreadLocal，供幂等性切面使用（RabbitMQ使用routing key作为tag）
            String routingKey = message.getMessageProperties().getReceivedRoutingKey();
            MqIdempotentContext.setTag(routingKey);
            Result<Boolean> apply = method.apply(t);
            /**
             * code 为SUCCESS 认为消费成功
             *      根据返回结果来判断是否需要重新推送队列 false-不需要；true需要
             * code 为False 任务消费失败，重推队列
             */
            if (ResultCode.SUCCESS.getValue().equals(apply.getCode())) {
                channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
                if (apply.getData()) {
                    if (StringUtils.isNotBlank(retryRouteKey)) {
                        producter.send(retryRouteKey, new String(message.getBody(), StandardCharsets.UTF_8));
                    } else {
                        producter.send(message.getMessageProperties().getReceivedRoutingKey(), new String(message.getBody(), StandardCharsets.UTF_8));
                    }
                }
            } else {
                channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, true);
            }
        } catch (Exception e) {
            try {
                channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
            } catch (IOException ex) {
                alarmClient.sendAlarm(e.getMessage(), "消费异常", AlarmSendCodeEnum.ERROR_UNKNOWN.getCode());
            }
            if (StringUtils.isNotBlank(retryRouteKey)) {
                producter.send(retryRouteKey, new String(message.getBody(), StandardCharsets.UTF_8));
            } else {
                producter.send(message.getMessageProperties().getReceivedRoutingKey(), new String(message.getBody(), StandardCharsets.UTF_8));
            }

            String error = String.format("路由键：%s,\r\n消息内容：%s,\r\n错误信息：%s"
                    , message.getMessageProperties().getReceivedRoutingKey()
                    , new String(message.getBody(), StandardCharsets.UTF_8)
                    , e.getMessage());
            log.error(error, e);
            alarmClient.sendAlarm(error, "消费异常", AlarmSendCodeEnum.ERROR_UNKNOWN.getCode());
        }finally {
            MqIdempotentContext.clear();
        }
    }


}
