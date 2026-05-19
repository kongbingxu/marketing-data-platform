package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.List;

@Data
public class CommonStatisticConfig extends ConditionConfig {

    private List<StatisticItem> statisticItemList;

    private String resultName;

    public boolean check() {
        return true;
    }
}