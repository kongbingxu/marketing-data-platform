package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class QueryExtendFieldsConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "sqlContent不能为空")
    private String sqlContent;

    @NotBlank(message = "fieldKeyName不能为空")
    private String fieldKeyName;

    @NotBlank(message = "mergeType不能为空")
    private String mergeType;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}