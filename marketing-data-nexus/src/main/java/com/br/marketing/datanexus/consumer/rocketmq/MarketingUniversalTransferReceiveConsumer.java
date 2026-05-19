package com.br.marketing.datanexus.consumer.rocketmq;

import com.br.marketing.app.service.autorule.AutoRuleProcessor;
import com.br.marketing.common.constants.rocketmq.MarketingTransferConstants;
import com.br.marketing.infrastructure.rocketmq.RocketMqConsumerService;
import com.br.rocketmq.rocketmq.listener.BaseMqMessageListener;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;

/**
 * MarketingUniversalTransferReceiveConsumer
 * 上传、转化数据通用处理流程
 */
@Slf4j
@Service
@RocketMQMessageListener(topic = MarketingTransferConstants.TOPIC,
        consumerGroup = MarketingTransferConstants.MARKETING_MRP_UNIVERSAL_TRANSFER_RECEIVE,
        selectorExpression = MarketingTransferConstants.TAG_MARKETING_MRP_UNIVERSAL_TRANSFER_RECEIVE
                + "||" + MarketingTransferConstants.TAG_MRP_UNIVERSAL_TRANSFER_NEXUS,
        consumeThreadNumber = 5, consumeThreadMax = 10, awaitTerminationMillisWhenShutdown = 10000, maxReconsumeTimes = 16)
public class MarketingUniversalTransferReceiveConsumer extends BaseMqMessageListener implements RocketMQListener<MessageExt> {
    @Resource
    private AutoRuleProcessor autoRuleProcessor;

    @Resource
    private RocketMqConsumerService consumerService;

    @Override
    protected String consumerName() {
        return null;
    }

    @Override
    protected void handleMessage(MessageExt messageExt) {
        String msgBody = new String(messageExt.getBody(), StandardCharsets.UTF_8);
        log.warn("MarketingUniversalTransferReceiveConsumer：" +
                        "storeTimestamp[{}]msgId[{}]brokerName[{}]topic[{}]tags[{}]获取消息成功:{}"
                , messageExt.getStoreTimestamp(), messageExt.getMsgId()
                , messageExt.getBrokerName(), messageExt.getTopic()
                , messageExt.getTags(), msgBody);
        // consumerRun
        consumerService.consumerRun(messageExt, autoRuleProcessor::process, msgBody);
    }

    @Override
    protected void overMaxRetryTimesMessage(MessageExt messageExt) {

    }

    @Override
    protected boolean isThrowException() {
        // true会重新消费消息
        return true;
    }

    @Override
    public void onMessage(MessageExt messageExt) {
        super.dispatchMessage(messageExt);
    }
}
