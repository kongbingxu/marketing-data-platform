package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MarketingSyncInfoPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 客户上传数据信息表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface MarketingSyncInfoMapper extends BaseMapper<MarketingSyncInfoPO> {
    List<MarketingSyncUserEntity> getPreUserByInCust(@Param("apiCode") String apiCode, @Param("custs") Set<String> custs);

}
