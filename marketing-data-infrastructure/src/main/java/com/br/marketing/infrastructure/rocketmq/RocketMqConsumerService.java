package com.br.marketing.infrastructure.rocketmq;

import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.context.MqIdempotentContext;
import com.br.marketing.infrastructure.idempotent.CachedMessageIdempotentHandler;
import com.br.marketing.infrastructure.service.AlarmApiClient;
import com.br.rocketmq.rocketmq.template.RocketMqTemplate;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.function.Function;

/**
 * RocketMqConsumerService
 *
 * @author lixiang
 * @since 2024-11-12
 */
@Slf4j
@Service
public class RocketMqConsumerService {

    public static final String KEYS = "KEYS";

    @Resource
    private AlarmApiClient alarmClient;

    @Resource
    private RocketMqTemplate brRocketMqTemplate;

    @Resource
    private RocketMQTemplate template;

    @Resource
    private CachedMessageIdempotentHandler cachedMessageIdempotentHandler;

    /**
     * RocketMQ消费端 重试、延时队列、消息幂等、服务异常退出后，消费消息的重试机制
     *
     * @param messageExt            消息体
     * @param method                业务
     * @param t                     信息
     * @param retryTag              Tag（消息重试使用）
     *                              使用时去marketing-utils/src/main/java/com/br/marketing/common/constants/rocketmq 包中核对
     * @param delayTopic            消息延时对应的延时队列
     *                              使用时去marketing-utils/src/main/java/com/br/marketing/common/constants/rocketmq 包中核对
     * @param delayTime             消息延时时间（单位：秒） delayTime
     *                              delayTime>0时，发送到延时Topic下
     * @param isMsgIdempotence      是否开启消息幂等
     * @param allowReprocessSeconds 允许重复消费时间（单位：秒）
     */
    public <T> void consumerRun(MessageExt messageExt, Function<T, Result<Boolean>> method, T t
            , String delayTopic, String retryTag, long delayTime, boolean isMsgIdempotence, int allowReprocessSeconds) {
        String keys = messageExt.getKeys();
        String topic = messageExt.getTopic();
        String tags = messageExt.getTags();
        String msgId = messageExt.getMsgId();
        if (isMsgIdempotence && !cachedMessageIdempotentHandler.checkAndMarkMessageProcessed(topic, keys, msgId)) {
            log.warn("消息重复消费，topic：{},tags：{},msgId：{},keys：{}", topic, tags, msgId, keys);
            return;
        }
        Result<Boolean> apply = null;
        try {
            apply = method.apply(t);
            /*
             * code 为SUCCESS 认为消费成功
             *      根据返回结果来判断是否需要重新推送队列 false-不需要；true需要
             * code 为False 任务消费失败，重推队列
             */
            if (apply != null && apply.isSuccess()) {
                if (isMsgIdempotence) {
                    cachedMessageIdempotentHandler.markMessageCompleted(topic, keys, allowReprocessSeconds);
                }
                if (null != apply.getData() && apply.getData()) {
                    Message<?> build = MessageBuilder.withPayload(t)
                            .setHeader(KEYS, isMsgIdempotence ? cachedMessageIdempotentHandler.generateMessageId() : "")
                            .build();
                    if (StringUtils.isNotBlank(delayTopic) && StringUtils.isNotBlank(retryTag)) {
                        if (delayTime > 0) {
                            // 根据消费端配置的[延迟Topic]和[Tags]发送
                            template.syncSendDelayTimeSeconds(delayTopic + ":" + retryTag, build, delayTime);
                        } else {
                            // 根据消费端配置的[普通Topic]和[Tags]发送
                            template.syncSend(delayTopic + ":" + retryTag, build);
                        }
                    } else {
                        // 消息重新入本队列
                        template.syncSend(topic + ":" + tags, build);
                    }
                }
            } else {
                String msg = String.format("RocketMQ消息重试t,Result:%s, topic:%s,Tags:%s,keys:%s,msgId:%s,message:%s,messageExt:%s"
                        , apply, topic, tags, keys, msgId, t, messageExt);
                log.warn(msg);
                if (isMsgIdempotence) {
                    cachedMessageIdempotentHandler.markMessageProcessFailed(topic, keys);
                }
                throw new RuntimeException(msg);
            }
        } catch (Exception e) {
            if (isMsgIdempotence) {
                cachedMessageIdempotentHandler.markMessageProcessFailed(topic, keys);
            }
            String error = String.format("RocketMQ消费异常: %s \r\ntopic:%s,Tags:%s,keys:%s,msgId:%s,message:%s,messageExt:%s,Result:%s"
                    , e.getMessage(), topic, tags, keys, msgId, t, messageExt, apply == null ? "null" : apply.toString());
            log.warn(error, e);
            alarmClient.sendAlarm(error, "RocketMQ消费异常", AlarmSendCodeEnum.ROCKETMQ_CONSUMER_ERROR.getCode());
            throw new RuntimeException(error);
        }
    }

    /**
     * RocketMQ消费端 重试、延时队列、消息幂等、服务异常退出后，消费消息的重试机制
     *
     * @param messageExt            消息体
     * @param method                业务
     * @param t                     信息
     */
    public <T> void consumerRun(MessageExt messageExt, Function<T, Result<Boolean>> method, T t) {
        String keys = messageExt.getKeys();
        String topic = messageExt.getTopic();
        String tags = messageExt.getTags();
        String msgId = messageExt.getMsgId();
        Result<Boolean> result = null;

        try {
            // 设置tag到ThreadLocal，供幂等性切面使用
            MqIdempotentContext.setTag(tags);
            result = method.apply(t);

            // code 为SUCCESS 认为消费成功
            // code 为False 任务消费失败，重推队列
            if (result == null || !result.isSuccess()) {
                String errorMsg = String.format("RocketMQ消息消费失败, Result:%s, topic:%s, Tags:%s, keys:%s, msgId:%s, message:%s, messageExt:%s",
                        result, topic, tags, keys, msgId, t, messageExt);
                log.warn(errorMsg);
                throw new RuntimeException(errorMsg);
            }
        } catch (Exception e) {
            String errorMsg = String.format("RocketMQ消费异常: %s \r\ntopic:%s, Tags:%s, keys:%s, msgId:%s, message:%s, messageExt:%s, Result:%s",
                    e.getMessage(), topic, tags, keys, msgId, t, messageExt, result == null ? "null" : result.toString());
            log.warn(errorMsg, e);
            alarmClient.sendAlarm(errorMsg, "RocketMQ消费异常", AlarmSendCodeEnum.ROCKETMQ_CONSUMER_ERROR.getCode());
            throw new RuntimeException(errorMsg, e);
        } finally {
            // 清理ThreadLocal
            MqIdempotentContext.clear();
        }
    }

    /**
     * RocketMQ消费端,带消费开关，默认消息幂等
     *
     * @param messageExt     消息体
     * @param method         业务
     * @param t              信息
     * @param delayTopic     延时队列
     * @param retryTag       重试Tag
     * @param delayTime      延时时间（单位：秒）
     * @param consumerSwitch 消费开关
     */
    public <T> void consumerRun(MessageExt messageExt, Function<T, Result<Boolean>> method, T t
            , String delayTopic, String retryTag, long delayTime, String consumerSwitch) {
        consumerRun(messageExt, method, t, delayTopic, retryTag, delayTime, consumerSwitch, false);
    }

    /**
     * RocketMQ消费端,带消费开关，消息幂等
     *
     * @param messageExt       消息体
     * @param method           业务
     * @param t                信息
     * @param delayTopic       延时队列
     * @param retryTag         重试Tag
     * @param delayTime        延时时间（单位：秒）
     * @param consumerSwitch   消费开关
     * @param isMsgIdempotence 是否开启消息幂等
     */
    public <T> void consumerRun(MessageExt messageExt, Function<T, Result<Boolean>> method, T t
            , String delayTopic, String retryTag, long delayTime, String consumerSwitch, boolean isMsgIdempotence) {
        consumerRun(messageExt, method, t, delayTopic, retryTag, delayTime, consumerSwitch, isMsgIdempotence, -1);
    }

    /**
     * RocketMQ消费端,带消费开关，消息幂等，支持重复消费时间
     *
     * @param messageExt            消息体
     * @param method                业务
     * @param t                     信息
     * @param delayTopic            延时队列
     * @param retryTag              重试Tag
     * @param delayTime             延时时间（单位：秒）
     * @param consumerSwitch        消费开关
     * @param isMsgIdempotence      是否开启消息幂等
     * @param allowReprocessSeconds 允许重复消费时间（单位：秒）
     */
    public <T> void consumerRun(MessageExt messageExt, Function<T, Result<Boolean>> method, T t
            , String delayTopic, String retryTag, long delayTime, String consumerSwitch, boolean isMsgIdempotence, int allowReprocessSeconds) {
        if ("0".equals(consumerSwitch)) {
            log.warn("开关打开，暂停消费");
            brRocketMqTemplate.syncSendDelaySecond(delayTopic, retryTag, messageExt.getBody(), delayTime);
            return;
        }
        if (delayTime > 0) {
            consumerRun(messageExt, method, t, delayTopic, retryTag, delayTime, isMsgIdempotence, allowReprocessSeconds);
            return;
        }
        consumerRun(messageExt, method, t, delayTopic, retryTag, 0, isMsgIdempotence, allowReprocessSeconds);
    }
}
