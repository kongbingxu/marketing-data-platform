package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.RetryMainLogPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 重试主表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface RetryMainLogMapper extends BaseMapper<RetryMainLogPO> {

    int insertSelective(RetryMainLogPO record);

}
