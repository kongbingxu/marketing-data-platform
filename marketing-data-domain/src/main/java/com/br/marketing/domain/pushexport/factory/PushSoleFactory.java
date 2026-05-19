package com.br.marketing.domain.pushexport.factory;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleRule;
import com.br.marketing.domain.pushexport.strategy.SoleStrategy;
import com.googlecode.aviator.AviatorEvaluator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PushSoleFactory<S, T> {

    public PushSoleData assemblePushSoleData(S data, PushSoleRule pushSoleRule, String apiCode) throws Exception {
        BeanMap beanMap = BeanMap.create(data);
        Map<String, Object> soleParams = pushSoleRule.getSoleParams();
        List<String> soleFields = (List) soleParams.get("soleFields");

        String soleKey = "";
        if (soleFields.size() > 1) {
            Map<String, String> soleKeyMap = new HashMap<>();
            for (String soleField : soleFields) {
                String soleFieldValue = String.valueOf(beanMap.get(soleField));
                soleKeyMap.put(soleField, soleFieldValue);
            }
            soleKey = JSONObject.toJSONString(soleKeyMap);
        } else {
            for (String soleField :soleFields) {
                String soleFieldValue = String.valueOf(beanMap.get(soleField));
                soleKey+=soleFieldValue;
            }
        }
        Object extendObj = pushSoleRule.getSoleParams().get("extend");
        String extend = "";
        if(!ObjectUtil.isNull(extendObj)){
            extend = String.valueOf(AviatorEvaluator.execute(String.valueOf(extendObj), beanMap));
        }
        PushSoleData pushSoleData = new PushSoleData();
        pushSoleData.setApiCode(apiCode);
        pushSoleData.setSoleKey(soleKey);
        pushSoleData.setExtend(extend);
        return pushSoleData;
    }

    public SoleStrategy findStrategy(PushSoleRule pushSoleRule) throws Exception {
        String soleStrategyName = pushSoleRule.getSoleStrategy();
        SoleStrategy soleStrategy = SpringContextUtil.getBean(soleStrategyName, SoleStrategy.class);
        if (soleStrategy == null) {
            throw new Exception("");
        }
        return soleStrategy;
    }

    public boolean apply(PushSoleData pushSoleData, PushSoleRule pushSoleRule) throws Exception {
        SoleStrategy strategy = findStrategy(pushSoleRule);
        boolean sole = strategy.sole(pushSoleData, pushSoleRule);
        return sole;
    }

    public List<PushSoleData> apply(List<PushSoleData> pushSoleDataList, PushSoleRule pushSoleRule) throws Exception {
        SoleStrategy strategy = findStrategy(pushSoleRule);
        List<PushSoleData> list = pushSoleDataList.stream().filter(
                pushSoleData -> strategy.sole(pushSoleData, pushSoleRule)).collect(Collectors.toList());
        return list;
    }
}
