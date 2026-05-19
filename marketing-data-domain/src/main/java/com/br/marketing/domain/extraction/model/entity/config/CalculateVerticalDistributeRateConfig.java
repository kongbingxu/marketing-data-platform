package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class CalculateVerticalDistributeRateConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotBlank(message = "collectionListName不能为空")
    private String collectionListName;

    @NotBlank(message = "itemName不能为空")
    private String itemName;

    @NotBlank(message = "resultName不能为空")
    private String resultName;
}