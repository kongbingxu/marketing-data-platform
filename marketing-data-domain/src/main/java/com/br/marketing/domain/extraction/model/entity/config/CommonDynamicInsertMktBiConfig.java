package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

@Data
public class CommonDynamicInsertMktBiConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotEmpty(message = "tableName不能为空")
    private String tableName;

    @NotEmpty(message = "fieldList不能为空")
    private List<Map<String, String>> fieldList;

}