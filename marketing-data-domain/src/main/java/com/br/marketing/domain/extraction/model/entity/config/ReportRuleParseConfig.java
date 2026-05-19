package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.List;

@Data
public class ReportRuleParseConfig extends ConditionConfig {

    private List<String> contextItems;

}