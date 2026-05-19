package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class ValidityTransferDataFilterConfig extends ConditionConfig {

    private List<String> contextItems;

    private Set<String> userType;
    private String requestRelativeDate;
    private String requestDate;
    private String apiCode;
    // 剔除条件
    private String excludeExpression;
    private String resultName;

}