package com.br.marketing.infrastructure.rocketmq;

import com.br.rocketmq.rocketmq.template.RocketMqTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * RmqExecutor
 */
@Slf4j
@Service
public class RmqSendExecutor {

    @Resource
    private RocketMqTemplate template;

    public void send(){
//        template.syncSendDelaySecond(delayTopic, retryTag, message, delayTime);
//        template.syncSend(delayTopic, retryTag, message);
//        template.syncSend(messageExt.getTopic(), messageExt.getTags(), message);
    }
}
