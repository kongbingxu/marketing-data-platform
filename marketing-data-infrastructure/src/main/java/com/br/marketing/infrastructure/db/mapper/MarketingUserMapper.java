package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MarketingUserPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 用户数据表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface MarketingUserMapper extends BaseMapper<MarketingUserPO> {
    void createMarketingPreUserTable(@Param("tableName") String tableName);

    void createMarketingTransferUserTable(@Param("tableName") String tableName);

    /**
     * 新建用户数据表
     * @param tableName 表名
     */
    void createUserTable(@Param("tableName") String tableName);
}
