package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MarketingTransferInfoPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 客户转化数据请求表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface MarketingTransferInfoMapper extends BaseMapper<MarketingTransferInfoPO> {
    int getTransferDataCount(
            @Param("sqlContent") String sqlContent);
}
