package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 代运营有效期配置表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface MarketingDataValidConfigMapper extends BaseMapper<MarketingDataValidConfigPO> {

    /**
     * 2023-08-01 14:17
     * 分页获取规则
     *
     * @param apiCode     code
     * @param dateStr     日期,格式yyyy-MM-dd
     * @param userTypeSet 场景集合
     * @param page        页号，首页页号为0
     * @param pageSize    页面大小
     * @return 有效期规则集合
     */
    List<MarketingDataValidConfigEntity> findListByApiCodeAndUserTypeSetPagetikv_(@Param("apiCode") String apiCode
            , @Param("dateStr") String dateStr
            , @Param("userTypeSet") Set<String> userTypeSet
            , @Param("page") Integer page
            , @Param("pageSize") Integer pageSize);


    /**
     * 根据apiCode获取有效期配置
     * @param apiCode apiCode
     * @param appletDate appletDate
     * @return java.util.List<com.br.marketing.entity.MarketingDataValidConfig> 查询结果
     */
    List<MarketingDataValidConfigPO> getValidityDataByApiCode(@Param("apiCode") String apiCode ,@Param("appletDate") String appletDate);

    /**
     * 查询 b_marketing_data_valid_config 表中 MIN(valid_start_date), MAX(valid_end_date)
     * @param apiCode apiCode
     * @param dateStr 提取数据的时间
     * @param userTypeSet 场景
     * @return com.br.marketing.entity.MarketingDataValidConfig 查询到的结果对象
     */
    MarketingDataValidConfigEntity getMarketingDataValidConfig(@Param("apiCode") String apiCode
            , @Param("dateStr") String dateStr
            , @Param("userTypeSet") Set<String> userTypeSet);

}
