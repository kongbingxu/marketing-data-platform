package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MarketingSyncPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.marketingsyncuser.model.dto.UserValidDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 客户上传数据明细表基表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-05-21
 */
public interface MarketingSyncMapper extends BaseMapper<MarketingSyncPO> {

    List<MarketingSyncPO> getUsers();

    List<MarketingSyncPO> getUsersByCustNumAndUserDate(@Param("userValidDTO") UserValidDTO userValidDTO);

}
