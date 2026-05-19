package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.ReportStatisticRulePO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * 报表统计规则表 Mapper 接口
 * </p>
 *
 * @author DEFAULT
 * @since 2024-11-20
 */
public interface ReportStatisticRuleMapper extends BaseMapper<ReportStatisticRulePO> {

    int batchAdd(List<ReportStatisticRulePO> list);
}
