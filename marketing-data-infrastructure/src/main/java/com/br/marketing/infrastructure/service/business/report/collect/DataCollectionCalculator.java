package com.br.marketing.infrastructure.service.business.report.collect;

import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionCalculateConfig;
import com.googlecode.aviator.AviatorEvaluator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DataCollectionCalculator
 * @author LiXiang
 * @since 2024-09-27
 */
@Service
@Slf4j
public class DataCollectionCalculator {

    public List<Map<String, Object>> calculate(Map<String, Object> context, DataCollectionCalculateConfig config) throws Exception{
        List<Map<String, Object>> res = new ArrayList<>();

        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            return res;
        }
        String expression = config.getExpression();
        if(StringUtils.isBlank(expression)){
            return res;
        }
        String itemName = config.getItemName();
        if(StringUtils.isBlank(itemName)){
            return res;
        }

        String collectionNameFirst = contextItems.get(0);
        List<Map<String, Object>> collectionListFirst = (List<Map<String, Object>>) context.get(collectionNameFirst);
        if(CollectionUtils.isEmpty(collectionListFirst)){
            return res;
        }

        for (int i = 0; i < collectionListFirst.size(); i++) {
            Map<String, Object> resMap = new HashMap<>();
            Map<String, Object> calculateContext = new HashMap<>();
            for (String collectionName : contextItems){
                List<Map<String, Object>> collectionList = (List<Map<String, Object>>) context.get(collectionName);
                calculateContext.put(collectionName, collectionList.get(i));
            }
            Object execute = AviatorEvaluator.execute(expression, calculateContext);
            resMap.put(itemName, execute);
            res.add(resMap);
        }
        return res;
    }
}






