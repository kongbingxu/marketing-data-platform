package com.br.marketing.infrastructure.db.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.br.marketing.infrastructure.db.po.InterfaceLogPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.infrastructure.service.InterfaceLog;

/**
 * <p>
 * 接口被调用日志表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@DS("marketing_log")
public interface InterfaceLogMapper extends BaseMapper<InterfaceLogPO> {
    int insertSelective(InterfaceLog record);

}
