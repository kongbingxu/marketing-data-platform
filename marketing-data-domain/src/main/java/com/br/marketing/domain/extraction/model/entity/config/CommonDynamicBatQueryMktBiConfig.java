package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class CommonDynamicBatQueryMktBiConfig extends ConditionConfig {

    private List<String> contextItems;

    private List<String> sqlCollectList;

    private List<String> sqlContentList;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

    private String mergeResultType;

    private String mergeResultName;

}