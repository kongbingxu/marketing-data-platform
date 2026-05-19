package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.DeduplicateConfig;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cglib.beans.BeanMap;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Data
@Slf4j
public class DeduplicateExpressionFlow extends BaseLeafRoamFlow {

    private String condition;

    private static final String TITLE = "DeduplicateExpressionFlow";

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            DeduplicateConfig deduplicateConfig = JSONObject.parseObject(condition, DeduplicateConfig.class);
            List<String> contextItems = deduplicateConfig.getContextItems();
            List sourceList = (List) ContextFactory.supply(contextItems.get(0), roam);
            List deduplicateList = (List) sourceList.stream().filter(distinctByKey(data -> {
                Map sourceMap;
                if(!(data instanceof Map)) {
                    sourceMap = BeanMap.create(data);
                }else {
                    sourceMap = (Map) data;
                }
                String requestData = (String) AviatorEvaluator.execute(deduplicateConfig.getExpression(), sourceMap);
                return requestData;
            })).collect(Collectors.toList());

            String resultName = deduplicateConfig.getResultName();
            roam.put(resultName, deduplicateList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }

    private <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }
}
