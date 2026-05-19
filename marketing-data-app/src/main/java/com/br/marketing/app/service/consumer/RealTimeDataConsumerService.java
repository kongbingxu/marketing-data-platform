package com.br.marketing.app.service.consumer;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.app.service.mqfactadapt.AbstractMqFactAdapt;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class RealTimeDataConsumerService implements ApplicationContextAware {

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        Map<String, AbstractMqFactAdapt> factAdaptMap = applicationContext
                .getBeansOfType(AbstractMqFactAdapt.class);
        factAdaptMap.values().forEach(t -> {
            abstractMqfactAdapt.putIfAbsent(t.getSceneTypeEnum().getValue(), t);
        });
    }

    private final static Map<Integer, AbstractMqFactAdapt> abstractMqfactAdapt = new HashMap<>();

    public Result<MqFactAdapt> getOriginBySource(MrpMqFact fact) {
        try {
            // 线上mq消息适配
            AbstractMqFactAdapt mqFactAdapt = abstractMqfactAdapt.get(fact.getSource());
            if (ObjectUtils.isEmpty(mqFactAdapt)) {
                log.warn("获取源数据, 根据source未找到适配器, 请求参数：{}", JSON.toJSONString(fact));
                return new Result().failure();
            }

            // 数据源处理
            MqFactAdapt origin = mqFactAdapt.getOrigin(fact);
            if (origin == null) {
                log.warn("获取不到源数据, 请求参数：{}", JSON.toJSONString(fact));
                return new Result().failure();
            }
            return new Result().success().setDate(origin);
        } catch (Exception e) {
            log.error("获取源数据, 异常{}", e);
            return new Result().failure();
        }
    }
}
