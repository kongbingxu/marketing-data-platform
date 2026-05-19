package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.TransferFileTaskPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.infrastructure.service.TransferFileTask;
import com.br.marketing.domain.marketingtransferuser.model.entity.TransferFileTaskEntity;

/**
 * <p>
 * 转化文件任务表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface TransferFileTaskMapper extends BaseMapper<TransferFileTaskPO> {

    int updateByPrimaryKeySelective(TransferFileTask record);

    int insertSelective(TransferFileTaskEntity record);
}
