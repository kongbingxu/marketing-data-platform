package com.br.marketing.infrastructure.service.business.statistic.impl;

import com.br.marketing.infrastructure.service.business.statistic.MrpStatisticService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * MrpStatisticService
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
@Service
public class MrpStatisticServiceImpl implements MrpStatisticService {

    @Override
    public List<Map<String, Object>> statisticByField(String field){
        return new ArrayList<>();
    }
}

