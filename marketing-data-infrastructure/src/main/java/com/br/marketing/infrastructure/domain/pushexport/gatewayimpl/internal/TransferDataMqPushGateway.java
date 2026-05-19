package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.constants.rocketmq.MarketingTransferConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.gateway.AbstractMqPushGateway;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.infrastructure.constant.MqConstants;
import com.br.marketing.infrastructure.idempotent.CachedMessageIdempotentHandler;
import com.br.marketing.infrastructure.service.event.rabbitmq.IRabbitMqProducer;
import com.br.marketing.infrastructure.service.mq.RocketMqSwitch;
import com.br.marketing.infrastructure.snowflake.SnowflakeRedisGeneratorHandle;
import com.br.rocketmq.rocketmq.template.RocketMqTemplate;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @Description TransferDataMqPushGateway
 * @Author lixiang
 * @CreateTime 2025-02-20
 */
@Service("transferDataMqPushGateway")
@Slf4j
public class TransferDataMqPushGateway extends AbstractMqPushGateway<Map<String, Object>, Map<String, Object>> {

    private static final String TITLE = "【transferDataMqPushGateway】";

    @Resource
    private IRabbitMqProducer producer;

    @Resource
    private RocketMqSwitch rocketMqSwitch;

    @Resource
    private RocketMQTemplate rocketMQTemplate;

    @Resource
    private CachedMessageIdempotentHandler cachedMessageIdempotentHandler;

    @Resource
    private SnowflakeRedisGeneratorHandle idGenerator;

    @Override
    @MockResponse(enable = false, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(List<Map<String, Object>> pushInDataList, PushExportConfig pushExportConfig, PushContext context) throws Exception {
        Result result = new Result();
        try {
            if (CollectionUtils.isEmpty(pushInDataList)) {
                return result.success();
            }

            for (Map<String, Object> pushInData : pushInDataList) {
                MrpMqFact mrpMqFact = new MrpMqFact();
                mrpMqFact.setSourceId(Long.parseLong(pushInData.get("sourceId").toString()));
                mrpMqFact.setSource(Integer.parseInt(pushInData.get("source").toString()));
                mrpMqFact.setApiCode(pushInData.get("apiCode").toString());
                mrpMqFact.setDelayTime(Float.parseFloat(pushInData.get("delayTime").toString()));
                mrpMqFact.setRuleScene(pushInData.get("ruleScene").toString());
                mrpMqFact.setIdempotentKey(idGenerator.nextId());

                String message = JSON.toJSONString(mrpMqFact);
                Boolean b = rocketMqSwitch.rocketMQSwitchFlag(pushInData.get("apiCode").toString()
                        , MarketingTransferConstants.TAG_MRP_UNIVERSAL_TRANSFER_NEXUS);
                if (b) {
                    Message<?> build = MessageBuilder.withPayload(message)
                            .build();
                    rocketMQTemplate.syncSend(MarketingTransferConstants.TOPIC + ":"
                            + MarketingTransferConstants.TAG_MRP_UNIVERSAL_TRANSFER_NEXUS, build);
                } else {
                    producer.send(MqConstants.ROUTING_KEY_MRP_UNIVERSAL_TRANSFER, message);
                }
                log.warn(TITLE + "发送MQ消息{}", message);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return result.failure();
        }
        return result.success();
    }


}


