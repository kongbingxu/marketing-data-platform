package com.br.marketing.datanexus.controller;

import com.br.rocketmq.rocketmq.template.RocketMqTemplate;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@Slf4j
public class RocketMqProducerController {

    @Resource
    private RocketMqTemplate template;
 
    @RequestMapping("/sendMsg")
    public SendResult sendMsg()   {
      return template.syncSend("springboot-mq-normal", "test", "hello word!!");
    }
 
}