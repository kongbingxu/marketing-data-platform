package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class DataCollectionExtraConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotBlank(message = "extraCondition不能为空")
    private String extraCondition;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}