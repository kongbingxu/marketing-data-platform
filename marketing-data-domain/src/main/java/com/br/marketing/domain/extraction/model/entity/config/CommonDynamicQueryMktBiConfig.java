package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class CommonDynamicQueryMktBiConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "sqlContent不能为空")
    private String sqlContent;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}