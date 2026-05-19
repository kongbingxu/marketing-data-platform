package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class DataCollectionCalculateConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotBlank(message = "expression不能为空")
    private String expression;

    @NotBlank(message = "itemName不能为空")
    private String itemName;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}