package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.SyncLogPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 同步日志表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface SyncLogMapper extends BaseMapper<SyncLogPO> {
    /**
     * 根据文件名称和文件生成时间查询同步历史记录
     * @param params 文件名称、文件生成时间
     * @return 历史同步记录
     */
    List<SyncLogPO> querySyncLog(Map<String, String> params);

    /**
     * 记录文件同步日志
     * @param lsl 文件同步日志
     */
    void insertSynLog(SyncLogPO lsl);

}
