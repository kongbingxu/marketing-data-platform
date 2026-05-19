package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * <p>
 * MrpCommonDynamicMapper
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
public interface MrpCommonDynamicMapper {

    List<Map<String, Object>> queryBySqlContent(
            @Param("sqlContent") String sqlContent);

    Map<String, Long> queryExtremeIdBySqlContent(@Param("sqlContent") String sqlContent);

    MarketingDataValidConfigPO queryStartDateEndDate(
            @Param("apiCode") String apiCode
            , @Param("dateStr") String dateStr
            , @Param("userTypeSet") Set<String> userTypeSet);

    List<Map<String, Object>> queryByPageAndIndexId(
            @Param("sqlContent") String sqlContent,
            @Param("indexId") Long indexId,
            @Param("pageSize") Integer pageSize);

    List<Map<String, Object>> queryByBeginIdAndEndId(
            @Param("sqlContent") String sqlContent,
            @Param("beginId") Long beginId,
            @Param("endId") Long endId);

    List<Map<String, Object>> heliosQueryByPageAndIndexId(
            @Param("sqlContent") String sqlContent,
            @Param("indexId") Long indexId,
            @Param("pageSize") Integer pageSize);

    List<Map<String, Object>> marketingLinkQueryByPageAndIndexId(
            @Param("sqlContent") String sqlContent,
            @Param("indexId") Long indexId,
            @Param("pageSize") Integer pageSize);

    List<Map<String, Object>> marketingLinkDataByPageAndIndexId(
            @Param("sqlContent") String sqlContent);

    String queryApiCodeByLinkRuleCode(
            @Param("linkRuleCode") String linkRuleCode);

     String queryCloudAI(@Param("sqlContent") String sqlContent);

    int insertBySqlContent(
            @Param("sqlContent") String sqlContent);

    int updateBySqlContent(
            @Param("sqlContent") String sqlContent);



    List<Map<String, Object>> queryBySqlContentMktBi(
            @Param("sqlContent") String sqlContent);

    int insertBySqlContentMktBi(
            @Param("sqlContent") String sqlContent);
}
