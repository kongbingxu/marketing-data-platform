package com.br.marketing.infrastructure.service.business.report.collect;

import cn.hutool.core.bean.BeanUtil;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionExtraConfig;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionGroupConfig;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * ResultCollectionOperator
 * @author LiXiang
 * @since 2024-09-21
 */
@Service
public class DataCollectionOperator {

    public Map<String, List<Map<String, Object>>> groupByCondition(Map<String, Object> context, DataCollectionGroupConfig config) throws Exception{
        Map<String, List<Map<String, Object>>> resMap = new HashMap<>();
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            return resMap;
        }
        List<String> groupCondition = config.getGroupCondition();
        if(CollectionUtils.isEmpty(groupCondition)){
            return resMap;
        }
        String collectionName = contextItems.get(0);
        List<Map<String, Object>> collectionList = (List<Map<String, Object>>) context.get(collectionName);
        if(CollectionUtils.isEmpty(collectionList)){
            return resMap;
        }

        resMap = collectionList.stream().collect(Collectors.groupingBy((dataMap) -> {
            List<String> conditionList = new ArrayList<>();
            for (String conditionName : groupCondition) {
                String conditionValue = String.valueOf(dataMap.get(conditionName));
                conditionList.add(conditionValue);
            }
            String condition = conditionList.stream().collect(Collectors.joining("_"));
            return condition;
        }, LinkedHashMap::new, Collectors.toList()));
        return resMap;
    }

    public List<List<Map<String, Object>>> extraByCondition(Map<String, List<Map<String, Object>>> resultGroupMap, DataCollectionExtraConfig config) throws Exception{
        List<List<Map<String, Object>>> resList = new ArrayList<>();
        String extraCondition = config.getExtraCondition();
        if(StringUtils.isEmpty(extraCondition)){
            return resList;
        }

        Set<String> keySet = resultGroupMap.keySet();
        Set<String> sortSet = new TreeSet<>(Comparator.naturalOrder());
        sortSet.addAll(keySet);
        for(String key : sortSet){
            if(key.contains(extraCondition)){
                resList.add(resultGroupMap.get(key));
            }
        }
        return resList;
    }

    public List<Map<String, Object>> calculateVerticalDistributeRate(List<Map<String, Object>> dataList, String itemName){
        List<Map<String, Object>> rateDataList = new ArrayList<>();
        BigDecimal sumValue = dataList.stream().map((dataMap -> {
            String itemValueString = String.valueOf(dataMap.get("item_value"));
            BigDecimal itemValue = new BigDecimal(itemValueString);
            return itemValue;
        })).reduce(BigDecimal.ZERO, BigDecimal::add);

        for (Map<String, Object> dataMap : dataList){
            Map rateMap = BeanUtil.copyProperties(dataMap, Map.class);
            String itemValueString = String.valueOf(dataMap.get("item_value"));
            BigDecimal itemValue = new BigDecimal(itemValueString);
            if(BigDecimal.ZERO.compareTo(sumValue)==0){
                rateMap.put("item_name", itemName);
                rateMap.put("item_value", BigDecimal.ZERO);
                rateDataList.add(rateMap);
                continue;
            }
            BigDecimal divideValue = itemValue.divide(sumValue, 6, RoundingMode.HALF_UP);
            rateMap.put("item_name", itemName);
            rateMap.put("item_value", divideValue);
            rateDataList.add(rateMap);
        }
        return rateDataList;
    }

    public List<Map<String, Object>> calculateHorizonDistributeRate(List<Map<String, Object>> dividendCollection
            , List<Map<String, Object>> divisorCollection, String itemName){
        List<Map<String, Object>> rateDataList = new ArrayList<>();
        for(int i=0; i < dividendCollection.size(); i++){
            Map<String, Object> dividendMap = dividendCollection.get(i);
            Map<String, Object> divisorMap = divisorCollection.get(i);
            Map rateMap = BeanUtil.copyProperties(dividendMap, Map.class);

            String dividendString = String.valueOf(dividendMap.get("item_value"));
            BigDecimal dividendValue = new BigDecimal(dividendString);

            String divisorString = String.valueOf(divisorMap.get("item_value"));
            BigDecimal divisorValue = new BigDecimal(divisorString);

            if(BigDecimal.ZERO.compareTo(divisorValue)==0){
                rateMap.put("item_name", itemName);
                rateMap.put("item_value", BigDecimal.ZERO);
                rateDataList.add(rateMap);
                continue;
            }

            BigDecimal divideValue = dividendValue.divide(divisorValue, 6, RoundingMode.HALF_UP);
            rateMap.put("item_name", itemName);
            rateMap.put("item_value", divideValue);
            rateDataList.add(rateMap);
        }
        return rateDataList;
    }

    public List<Map<String, Object>> calculateStairsAccrueSum(List<Map<String, Object>> dataList, String itemName){
        List<Map<String, Object>> resultDataList = new ArrayList<>();

        BigDecimal curSumValue = BigDecimal.ZERO;

        for (int i = dataList.size() - 1; i >= 0; i--) {
            Map<String, Object> dataMap = dataList.get(i);
            String itemValueString = String.valueOf(dataMap.get("item_value"));
            BigDecimal itemValue = new BigDecimal(itemValueString);
            curSumValue = curSumValue.add(itemValue);

            Map rateMap = BeanUtil.copyProperties(dataMap, Map.class);
            rateMap.put("item_name", itemName);
            rateMap.put("item_value", curSumValue);
            resultDataList.add(rateMap);
        }
        Collections.reverse(resultDataList);
        return resultDataList;
    }

}

