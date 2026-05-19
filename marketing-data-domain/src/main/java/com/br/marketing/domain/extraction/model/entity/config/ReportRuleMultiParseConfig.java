package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.List;

@Data
public class ReportRuleMultiParseConfig extends ConditionConfig {

    private List<String> contextItems;

}