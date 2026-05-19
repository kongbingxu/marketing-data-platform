package com.br.marketing.infrastructure.service.business.dynamic.impl;

import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.infrastructure.db.mapper.MrpCommonDynamicMapper;
import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * MrpCommonDynamicDbServiceImpl
 * @author LiXiang
 * @since 2024-07-08
 */
@Service
public class MrpCommonDynamicDbServiceImpl implements MrpCommonDynamicDbService {

    @Resource
    private MrpCommonDynamicMapper mrpCommonDynamicMapper;

    @Resource
    private PlaceHolderProcessor placeHolderProcessor;

    @Override
    public List<Map<String, Object>> queryBySqlContent(String sqlContent) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.queryBySqlContent(sqlContent);
        return dataList;
    }

    @Override
    public List<Map<String, Object>> queryWithPlaceholder(String sqlContent, Map<String, Object> context) throws ParamsCheckException {
        String applySqlContent = placeHolderProcessor.applyPlaceholder(sqlContent, context);
        List<Map<String, Object>> dataList = queryBySqlContent(applySqlContent);
        return dataList;
    }

    @Override
    public Map<String, Long> queryExtremeValueId(String sqlContent) {
        Map<String, Long> map = mrpCommonDynamicMapper.queryExtremeIdBySqlContent(sqlContent);
        return map;
    }

    @Override
    public MarketingDataValidConfigPO queryDataValidConfig(String apiCode, String requestDate, Set<String> userTypeSet) {
        MarketingDataValidConfigPO validConfigPO = mrpCommonDynamicMapper.queryStartDateEndDate(apiCode, requestDate, userTypeSet);
        return validConfigPO;
    }

    @Override
    public List<Map<String, Object>> queryByPageAndIndexId(String sqlContent, Long indexId, Integer pageSize) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.queryByPageAndIndexId(sqlContent, indexId, pageSize);
        return dataList;
    }

    @Override
    public List<Map<String, Object>> queryByBeginIdAndEndId(String sqlContent, Long beginId, Long endId) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.queryByBeginIdAndEndId(sqlContent, beginId, endId);
        return dataList;
    }

    @Override
    public int insertBySqlContent(String sqlContent) {
        return mrpCommonDynamicMapper.insertBySqlContent(sqlContent);
    }

    @Override
    public int updateBySqlContent(String sqlContent, Map<String, Object> context) throws Exception {
        return mrpCommonDynamicMapper.updateBySqlContent(sqlContent);
    }

    @Override
    public List<Map<String, Object>> heliosQueryByPageAndIndexId(String sqlContent, Long indexId, Integer pageSize) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.heliosQueryByPageAndIndexId(sqlContent, indexId, pageSize);
        return dataList;
    }

    @Override
    public List<Map<String, Object>> marketingLinkQueryByPageAndIndexId(String sqlContent, Long indexId, Integer pageSize) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.marketingLinkQueryByPageAndIndexId(sqlContent, indexId, pageSize);
        return dataList;
    }

    @Override
    public List<Map<String, Object>> marketingLinkDataByPageAndIndexId(String sqlContent) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.marketingLinkDataByPageAndIndexId(sqlContent);
        return dataList;
    }

    @Override
    public String queryApiCodeByLinkRuleCode(String linkRuleCode) {
        return mrpCommonDynamicMapper.queryApiCodeByLinkRuleCode(linkRuleCode);
    }



    @Override
    public List<Map<String, Object>> queryBySqlContentMktBi(String sqlContent) {
        List<Map<String, Object>> dataList = mrpCommonDynamicMapper.queryBySqlContentMktBi(sqlContent);
        return dataList;
    }

    @Override
    public List<Map<String, Object>> queryWithPlaceholderMktBi(String sqlContent, Map<String, Object> context) throws Exception {
        String applySqlContent = placeHolderProcessor.applyPlaceholder(sqlContent, context);
        List<Map<String, Object>> dataList = queryBySqlContentMktBi(applySqlContent);
        return dataList;
    }

    @Override
    public List<List<Map<String, Object>>> batQueryWithSqlListMktBi(List<String> sqlContentList, Map<String, Object> context) throws Exception {
        List<List<Map<String, Object>>> resultList =  new ArrayList<>();
        for(String sql : sqlContentList){
            List<Map<String, Object>> result = queryWithPlaceholderMktBi(sql, context);
            if(result == null){
                result = new ArrayList<>();
            }
            resultList.add(result);
        }
        return resultList;
    }

    @Override
    public int insertBySqlContentMktBi(String sqlContent) {
        return mrpCommonDynamicMapper.insertBySqlContentMktBi(sqlContent);
    }
}
