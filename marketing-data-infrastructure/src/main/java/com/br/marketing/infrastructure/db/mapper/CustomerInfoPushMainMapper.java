package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.CustomerInfoPushMainPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.extraction.model.entity.internal.marketingapi.input.PushInfoListVO;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushInfoFilterDTO;

import java.util.List;

/**
 * <p>
 * 执行记录主表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface CustomerInfoPushMainMapper extends BaseMapper<CustomerInfoPushMainPO> {
    int updateByPrimaryKeySelective(CustomerInfoPushMainPO record);

    List<PushInfoListVO> getPushInfoList(PushInfoFilterDTO dto);

}
