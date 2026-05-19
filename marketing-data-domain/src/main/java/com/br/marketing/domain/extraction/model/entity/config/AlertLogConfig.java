package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.List;

@Data
public class AlertLogConfig extends ConditionConfig {

    private List<String> contextItems;

    public boolean check() {
        return true;
    }

}