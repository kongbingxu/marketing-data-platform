package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.Map;

@Data
public class AlertDingDingMsgConfig extends ConditionConfig {

    private String title;
    private String msgTemplateName;
    private String msgTemplate;
    private Map<String, String> msgParamMap;
}