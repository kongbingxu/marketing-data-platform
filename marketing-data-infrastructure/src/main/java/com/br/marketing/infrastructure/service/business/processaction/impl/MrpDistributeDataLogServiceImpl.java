package com.br.marketing.infrastructure.service.business.processaction.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.br.marketing.infrastructure.db.mapper.MrpDistributeDataLogMapper;
import com.br.marketing.infrastructure.db.po.MrpDistributeDataLogPO;
import com.br.marketing.infrastructure.service.business.processaction.IMrpDistributeDataLogService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 数据分布式去重表 服务实现类
 * </p>
 *
 * @author DEFAULT
 * @since 2024-07-09
 */
@Service
public class MrpDistributeDataLogServiceImpl extends ServiceImpl<MrpDistributeDataLogMapper, MrpDistributeDataLogPO> implements IMrpDistributeDataLogService {

}
