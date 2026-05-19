package com.br.marketing.infrastructure.service.business.statistic;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * MrpCommonDynamicDbService
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
public interface MrpStatisticService {

    List<Map<String, Object>> statisticByField(String field);
}
