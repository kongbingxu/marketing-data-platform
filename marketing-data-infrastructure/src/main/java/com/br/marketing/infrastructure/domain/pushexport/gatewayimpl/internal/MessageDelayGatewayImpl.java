package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.MQConstants;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.infrastructure.service.event.rabbitmq.IRabbitMqProducer;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.domain.pushexport.gateway.AbstractMqPushGateway;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description RobotAITransferPushGateway
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */
@Service("messageDelayGatewayImpl")
@Slf4j
public class MessageDelayGatewayImpl extends AbstractMqPushGateway<MrpMqFact, PushContext> {

    @Resource
    private IRabbitMqProducer producer;

    @Resource
    private MarketingCommonConfig marketingCommonConfig;

    //消息过期时间 1h
    private static final String EXPIRE_TIME = "3600000";



    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(List<MrpMqFact> mqFacts, PushExportConfig pushExportConfig, PushContext context) throws Exception {
        try {
            String expireTime = StringUtils.hasText(marketingCommonConfig.getMessageQueueExpireTime())
                    ?marketingCommonConfig.getMessageQueueExpireTime():EXPIRE_TIME;

            for (MrpMqFact mqFact : mqFacts) {
                String message = JSON.toJSONString(mqFact);
                if (!StringUtils.isEmpty(mqFact.getDelayTime()) && mqFact.getDelayTime() > 0) {
                    float v = mqFact.getDelayTime() * Integer.parseInt(expireTime);
                    producer.sendByExpiration(MQConstants.ROUTING_KEY_UNIVERSAL_TRANSFER_RECEIVE_DELAY_HALF_HOUR, message, String.valueOf((int)v));
                }else{
                    producer.sendByExpiration(MQConstants.ROUTING_KEY_UNIVERSAL_TRANSFER_RECEIVE_DELAY,message,expireTime);
                }
            }
        } catch (NumberFormatException e) {
            log.error(e.getMessage());
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }


}


