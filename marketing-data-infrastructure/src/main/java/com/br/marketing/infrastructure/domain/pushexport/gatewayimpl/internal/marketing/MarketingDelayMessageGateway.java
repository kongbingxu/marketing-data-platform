package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.marketing;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.rocketmq.MarketingTransferConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.gateway.AbstractMqPushGateway;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.infrastructure.constant.MqConstants;
import com.br.marketing.infrastructure.service.event.rabbitmq.IRabbitMqProducer;
import com.br.marketing.infrastructure.service.mq.RocketMqSwitch;
import com.br.marketing.infrastructure.snowflake.SnowflakeRedisGeneratorHandle;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;


/**
 * @Description 延迟消息发送网关
 * @Author zhen.Li1
 * @CreateTime 2025-07-19
 */
@Service("marketingDelayMessageGateway")
@Slf4j
public class MarketingDelayMessageGateway extends AbstractMqPushGateway<MrpMqFact, PushContext> {

    private static final String TITLE = "【marketingDelayMessageGateway】";


    @Resource
    private IRabbitMqProducer producer;

    @Resource
    private SnowflakeRedisGeneratorHandle idGenerator;

    @Resource
    private RocketMqSwitch rocketMqSwitch;
    @Resource
    private RocketMQTemplate rocketMQTemplate;


    @Override
    public Result<PushContext> push(List<MrpMqFact> pushInDataList, PushExportConfig pushExportConfig, PushContext context) throws Exception {
        Result result = new Result();
        try {
            if (CollectionUtils.isEmpty(pushInDataList)) {
                return result.success();
            }

            for (MrpMqFact mrpMqFact : pushInDataList) {
                JSONObject mrpJson = JSON.parseObject(mrpMqFact.getMessage());
                //空数据过滤
                if (mrpJson.containsKey("ids")) {
                    List<Long> ids = JSONObject.parseArray(mrpJson.getString("ids"), Long.class);
                    if (CollectionUtils.isEmpty(ids)) {
                        continue;
                    }
                }
                // delayTime 单位：毫秒（milliseconds）
                float delayTimeMillis = mrpMqFact.getDelayTime();
                mrpMqFact.setIdempotentKey(idGenerator.nextId());
                String message = JSON.toJSONString(mrpMqFact);

                Boolean b = rocketMqSwitch.rocketMQSwitchFlag(mrpMqFact.getApiCode()
                        , MarketingTransferConstants.TAG_MRP_UNIVERSAL_TRANSFER_NEXUS);
                if (b) {
                    Message<?> build = MessageBuilder.withPayload(message).build();
                    if (delayTimeMillis > 0) {
                        // RocketMQ：毫秒转秒（除以1000）
                        long delayTimeSeconds = Math.round(delayTimeMillis / 1000);
                        rocketMQTemplate.syncSendDelayTimeSeconds(MarketingTransferConstants.TOPIC + ":"
                                + MarketingTransferConstants.TAG_MRP_UNIVERSAL_TRANSFER_NEXUS, build, delayTimeSeconds);
                    } else {
                        rocketMQTemplate.syncSend(MarketingTransferConstants.TOPIC + ":"
                                + MarketingTransferConstants.TAG_MRP_UNIVERSAL_TRANSFER_NEXUS, build);
                    }
                } else {
                    // RabbitMQ：直接使用毫秒，sendByExpiration方法参数单位为毫秒
                    long delayTimeMillisLong = Math.round(delayTimeMillis);
                    if (delayTimeMillisLong > 0) {
                        producer.sendByExpiration(MqConstants.ROUTING_KEY_HOUR_RECEIVE_DELAY, message, String.valueOf(delayTimeMillisLong));
                    } else {
                        producer.sendByExpiration(MqConstants.ROUTING_KEY_HALF_HOUR_RECEIVE_DELAY, message, "1800000");
                    }
                }

                log.warn(TITLE + "发送延迟MQ消息{}", message);
            }
        } catch (Exception e) {
            log.error(TITLE + "发送延迟消息失败：" + e.getMessage(), e);
            throw new RuntimeException("发送延迟消息失败，等待mq重投，pushInDataList：" + JSON.toJSONString(pushInDataList) + e.getMessage(), e);
        }
        return result.success();
    }


}
