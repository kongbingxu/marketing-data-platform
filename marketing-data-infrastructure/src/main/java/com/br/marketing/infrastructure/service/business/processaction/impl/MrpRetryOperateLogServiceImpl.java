package com.br.marketing.infrastructure.service.business.processaction.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.br.marketing.infrastructure.db.mapper.MrpRetryOperateLogMapper;
import com.br.marketing.infrastructure.db.po.MrpRetryOperateLogPO;
import com.br.marketing.infrastructure.service.business.processaction.IMrpRetryOperateLogService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 重试操作日志表 服务实现类
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
@Service
public class MrpRetryOperateLogServiceImpl extends ServiceImpl<MrpRetryOperateLogMapper, MrpRetryOperateLogPO> implements IMrpRetryOperateLogService {

}
