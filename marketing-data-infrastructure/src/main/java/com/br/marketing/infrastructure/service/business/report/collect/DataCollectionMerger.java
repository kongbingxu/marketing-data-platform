package com.br.marketing.infrastructure.service.business.report.collect;

import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionMergeConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DataCollectionMerger
 * @author LiXiang
 * @since 2024-09-21
 */
@Service
@Slf4j
public class DataCollectionMerger {

    private static final String TITLE = "【DataCollectionMerger】";

    public List<Map<String, Object>> merge(Map<String, Object> context, DataCollectionMergeConfig config) throws Exception{
        List<Map<String, Object>> resList = new ArrayList<>();
        List<Map<String, Object>> mergeRule = config.getMergeRule();
        for(Map<String, Object> ruleMap : mergeRule){
            String mergeMethod = String.valueOf(ruleMap.get("mergeMethod"));
            switch (mergeMethod){
                // 纵向合并数据集
                case "1":
                    String collectionListNameVertical = String.valueOf(ruleMap.get("collectionList"));
                    List<List<Map<String, Object>>> collectionListVertical = (List<List<Map<String, Object>>>) context.get(collectionListNameVertical);
                    List<Map<String, Object>> mergeVertical = mergeCollectionListToMapListVertical(collectionListVertical);
                    resList.addAll(mergeVertical);
                    break;
                // 横向合并数据集
                case "2":
                    String collectionListNameHorizon = String.valueOf(ruleMap.get("collectionList"));
                    List<List<Map<String, Object>>> collectionListHorizon = (List<List<Map<String, Object>>>) context.get(collectionListNameHorizon);
                    List<Map<String, Object>> mergeHorizon = mergeCollectionListToMapListHorizon(collectionListHorizon);
                    resList.addAll(mergeHorizon);
                    break;
                default:
                    log.warn(TITLE + "mergeMethod不存在");
                    throw new ParamsCheckException("mergeMethod不存在");
            }
        }
        return resList;
    }

    /**
     * 纵向合并数据集
     * @param collectionList
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> mergeCollectionListToMapListVertical(List<List<Map<String, Object>>> collectionList) throws Exception{
        List<Map<String, Object>> resList = new ArrayList<>();
        if(CollectionUtils.isEmpty(collectionList)){
            log.warn(TITLE + "待合并集合列表为空");
            throw new ParamsCheckException("待合并集合列表为空");
        }

        // 校验待合并集合key是否相同

        // 纵向合并
        for(List<Map<String, Object>> collection : collectionList){
            resList.addAll(collection);
        }
        return resList;
    }

    /**
     * 横向合并数据集
     * @param collectionList
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> mergeCollectionListToMapListHorizon(List<List<Map<String, Object>>> collectionList) throws Exception{
        List<Map<String, Object>> resList = new ArrayList<>();
        if(CollectionUtils.isEmpty(collectionList)){
            log.warn(TITLE + "待合并集合列表为空");
            throw new ParamsCheckException("待合并集合列表为空");
        }

        // 校验待合并集合行数是否一致
        int firstCollectionSize = collectionList.get(0).size();
        for(List<Map<String, Object>> collection : collectionList){
            int curCollectionSize = collection.size();
            if(curCollectionSize!=firstCollectionSize){
                log.warn(TITLE + "待合并集合行数不一致");
                throw new ParamsCheckException("待合并集合行数不一致");
            }
        }

        // 横向合并
        List<Map<String, Object>> firstCollection = collectionList.get(0);
        for(int i = 0; i< firstCollection.size(); i++){
            Map<String, Object> resMap = new HashMap<>();
            for(List<Map<String, Object>> collection : collectionList){
                resMap.putAll(collection.get(i));
                resList.add(resMap);
            }
        }
        return resList;
    }

}

