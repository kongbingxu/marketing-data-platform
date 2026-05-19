package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.po.InterfaceDataComparePO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 营销系统调用三方接口，记录接口请求数据，以便后续数据对比 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface InterfaceDataCompareMapper extends BaseMapper<InterfaceDataComparePO> {
    int insertSelective(DataCompare record);


}
