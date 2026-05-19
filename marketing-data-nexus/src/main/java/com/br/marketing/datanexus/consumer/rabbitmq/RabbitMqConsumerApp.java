package com.br.marketing.datanexus.consumer.rabbitmq;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.app.dispacher.ProcessActionDispatcher;
import com.br.marketing.app.service.autorule.AutoRuleProcessor;
import com.br.marketing.common.constants.rocketmq.MarketingDeadConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import com.br.marketing.infrastructure.constant.MqConstants;
import com.br.marketing.infrastructure.service.business.processaction.IMrpProcessActionService;
import com.br.marketing.infrastructure.service.event.rabbitmq.IConsumerService;
import com.br.marketing.infrastructure.service.event.rabbitmq.IRabbitMqProducer;
import com.br.marketing.infrastructure.service.mq.RocketMqSwitch;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.br.rocketmq.rocketmq.template.RocketMqTemplate;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.Map;

/**
 * rabbitmq 消费端
 */
@Component
@Slf4j
public class RabbitMqConsumerApp {

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private IConsumerService iConsumerService;

    @Resource
    AutoRuleProcessor autoRuleProcessor;

    @Resource
    private IMrpProcessActionService mrpProcessActionService;

    @Resource
    private IRabbitMqProducer iRabbitMqProducter;

    @Resource
    private ProcessActionDispatcher processActionDispatcher;

    @Resource
    private RocketMqSwitch rocketMqSwitch;

    @Resource
    private RocketMqTemplate rocketMqTemplate;

    /**
     * 数据实时分发处理消费段
     *
     * @param channel 通道
     * @param message 消息体
     */
    @RabbitListener(bindings = {@QueueBinding(value = @Queue(value = MqConstants.MRP_UNIVERSAL_TRANSFER_NEXUS, durable = "true")
            , exchange = @Exchange(type = "topic", value = MqConstants.MARKETINGEXCHANGER_NAME, durable = "true")
            , key = MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER)}, containerFactory = "primaryContainerFactory")
    public void consumerPreUser(Channel channel, Message message) {
        try {
            // mrpConsumerSwitch
            Map<String, String> mrpConsumerSwitch = mrpCommonConfig.getMrpConsumerSwitch();
            if (!"1".equals(mrpConsumerSwitch.get("consumerPreUser"))) {
                log.warn("consumerPreUser开关打开，暂停消费");
                try {
                    channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
                } catch (IOException e) {
                    log.error("consumerPreUser error", e);
                }
                return;
            }

            // iConsumerService
            String bodyString = new String(message.getBody(), "utf-8");
            iConsumerService.consumerRun(channel
                    , message
                    , autoRuleProcessor::process
                    , bodyString
                    , MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER_DEAD);
        } catch (Exception e) {
            log.error("consumerPreUser error", e);
            pushCommonError(channel,message);
        }

    }

    @RabbitListener(bindings = {@QueueBinding(value = @Queue(value = MqConstants.MRP_PROCESS_DISPATCHER, durable = "true")
            , exchange = @Exchange(type = "topic", value = MqConstants.MARKETINGEXCHANGER_NAME, durable = "true")
            , key = MqConstants.ROUTING_KEY_MRP_PROCESS_DISPATCHER)}, containerFactory = "primaryContainerFactory")
    public void consumerProcessDispatcher(Channel channel, Message message) {
        final String prefix = "consumerProcessDispatcher-";
        try {
            log.warn(prefix + "start");
            // mrpConsumerSwitch
            Map<String, String> mrpConsumerSwitch = mrpCommonConfig.getMrpConsumerSwitch();
            if (!"1".equals(mrpConsumerSwitch.get("consumerProcessDispatcher"))) {
                log.warn(prefix + "开关打开，暂停消费");
                try {
                    channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
                } catch (IOException e) {
                    log.error(prefix + "error", e);
                }
                return;
            }

            // saveAction
            String msg = new String(message.getBody(), "utf-8");
            log.warn(prefix + "message:{}", msg);
            ActionContext actionContext = JSON.parseObject(msg, ActionContext.class);
            Result saveActionResult = mrpProcessActionService.saveAction(actionContext);
            if (saveActionResult == null || !saveActionResult.isSuccess()) {
                log.warn(prefix + "save action is fail, msg: {}", saveActionResult.getMessage());
                channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
                return;
            }
            log.warn(prefix + "mrpProcessAction创建成功");

            // dispatcher
            Result dispatcherResult = processActionDispatcher.dispatcher(actionContext);
            if(dispatcherResult == null || !dispatcherResult.isSuccess()){
                channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
                return;
            }

            mrpProcessActionService.updateStatus(actionContext.getTraceId(), 2);
            log.warn(prefix + "end");
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
        } catch (Exception e) {
            log.error("consumerPreUser error", e);
            pushCommonError(channel,message);
        }
    }

    private void pushCommonError(Channel channel, Message message) {
        try {
            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
            String s = new String(message.getBody(), "utf-8");
            JSONObject errorJb = new JSONObject();
            errorJb.put("exchange", message.getMessageProperties().getReceivedExchange());
            errorJb.put("routingKey", message.getMessageProperties().getReceivedRoutingKey());
            errorJb.put("msg", s);
            if (rocketMqSwitch.rocketMQSwitchFlag(null, MarketingDeadConstants.TAG_MRP_NEXUS_COMMON_UNKNOWN_DEAD)) {
                rocketMqTemplate.syncSend(MarketingDeadConstants.TOPIC, MarketingDeadConstants.TAG_MRP_NEXUS_COMMON_UNKNOWN_DEAD
                        , errorJb.toJSONString());
                return;
            }
            iRabbitMqProducter.send(MqConstants.ROUTING_KEY_MRP_NEXUS_COMMON_UNKONW_DEAD, errorJb.toJSONString());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

}
