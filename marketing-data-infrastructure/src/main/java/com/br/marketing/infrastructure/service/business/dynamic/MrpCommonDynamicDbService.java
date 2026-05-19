package com.br.marketing.infrastructure.service.business.dynamic;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * <p>
 * MrpCommonDynamicDbService
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
public interface MrpCommonDynamicDbService {

    List<Map<String, Object>> queryBySqlContent(String sqlContent);

    List<Map<String, Object>> queryWithPlaceholder(String sqlContent, Map<String, Object> context) throws ParamsCheckException;

    Map<String, Long> queryExtremeValueId(String sqlContent);

    MarketingDataValidConfigPO queryDataValidConfig(String apiCode, String requestDate, Set<String> userTypeSet);

    List<Map<String, Object>> queryByPageAndIndexId(String sqlContent, Long indexId, Integer pageSize);

    List<Map<String, Object>> queryByBeginIdAndEndId(String sqlContent, Long beginId, Long endId);

    int insertBySqlContent(String sqlContent);

    int updateBySqlContent(String sqlContent, Map<String, Object> context) throws Exception;

    @DS("helios")
    List<Map<String, Object>> heliosQueryByPageAndIndexId(String sqlContent, Long indexId, Integer pageSize);

    @DS("marketing_link")
    List<Map<String, Object>> marketingLinkQueryByPageAndIndexId(String sqlContent, Long indexId, Integer pageSize);

    @DS("marketing_link")
    List<Map<String, Object>> marketingLinkDataByPageAndIndexId(String sqlContent);

    @DS("marketing_link")
    String queryApiCodeByLinkRuleCode(String linkRuleCode);


    @DS("marketing_bi")
    List<Map<String, Object>> queryBySqlContentMktBi(String sqlContent);

    @DS("marketing_bi")
    List<Map<String, Object>> queryWithPlaceholderMktBi(String sqlContent, Map<String, Object> context) throws Exception;

    @DS("marketing_bi")
    List<List<Map<String, Object>>> batQueryWithSqlListMktBi(List<String> sqlContentList, Map<String, Object> context) throws Exception;

    @DS("marketing_bi")
    int insertBySqlContentMktBi(String sqlContent);

}
