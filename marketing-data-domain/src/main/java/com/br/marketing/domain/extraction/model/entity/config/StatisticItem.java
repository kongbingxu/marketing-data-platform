package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

@Data
public class StatisticItem {

    private String collectionName;
    private String statisticField;
    private String statisticValue;

    public String toString() {
        String str = "【" + collectionName + "】 " + statisticField + ": " + statisticValue + "\n";
        return str;
    }
}