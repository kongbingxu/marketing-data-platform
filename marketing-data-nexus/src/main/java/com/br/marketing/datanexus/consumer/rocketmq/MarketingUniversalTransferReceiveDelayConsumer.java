package com.br.marketing.datanexus.consumer.rocketmq;

import com.br.marketing.app.service.autorule.AutoRuleProcessor;
import com.br.marketing.common.constants.rocketmq.MarketingDelayedConstants;
import com.br.marketing.infrastructure.rocketmq.RocketMqConsumerService;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.br.rocketmq.rocketmq.listener.BaseMqMessageListener;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * MarketingUniversalTransferReceiveDelayConsumer
 * 上传、转化数据通用处理延迟消费队列
 */
@Slf4j
@Service
@RocketMQMessageListener(topic = MarketingDelayedConstants.TOPIC,
        consumerGroup = MarketingDelayedConstants.MARKETING_MRP_UNIVERSAL_TRANSFER_ERROR_DELAY,
        selectorExpression = MarketingDelayedConstants.TAG_MARKETING_MRP_UNIVERSAL_TRANSFER_ERROR_DELAY,
        consumeThreadNumber = 5, consumeThreadMax = 10, awaitTerminationMillisWhenShutdown = 10000, maxReconsumeTimes = 16)
public class MarketingUniversalTransferReceiveDelayConsumer extends BaseMqMessageListener implements RocketMQListener<MessageExt> {

    private static final String TITLE = "【MarketingUniversalTransferReceiveDelayConsumer】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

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
        String msgBody = new String(messageExt.getBody(),StandardCharsets.UTF_8);
        // consumerSwitch
        Map<String, String> mrpConsumerSwitch = mrpCommonConfig.getMrpConsumerSwitch();
        String consumerSwitch = mrpConsumerSwitch.get("consumerUniversalTransferDelay");
        // consumerDelay
        Map<String, String> mrpConsumerDelay = mrpCommonConfig.getMrpConsumerDelay();
        String delayTimeStr = mrpConsumerDelay.get("delayTime");
        long delayTime = Long.parseLong(delayTimeStr);

        log.warn("MarketingUniversalTransferReceiveDelayConsumer：" +
                        "storeTimestamp[{}]msgId[{}]brokerName[{}]topic[{}]tags[{}]获取消息成功:{}"
                , messageExt.getStoreTimestamp(), messageExt.getMsgId()
                , messageExt.getBrokerName(), messageExt.getTopic()
                , messageExt.getTags(), msgBody);
        // consumerRun
        consumerService.consumerRun(messageExt, autoRuleProcessor::process, msgBody
                , MarketingDelayedConstants.TOPIC
                , MarketingDelayedConstants.TAG_MARKETING_MRP_UNIVERSAL_TRANSFER_ERROR_DELAY
                , delayTime, consumerSwitch);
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
