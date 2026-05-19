package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

@Data
public class TransferMappingRule {

    private String key;
    private String value;
    private String type;
    private String required;
    private String defaultValue;

}