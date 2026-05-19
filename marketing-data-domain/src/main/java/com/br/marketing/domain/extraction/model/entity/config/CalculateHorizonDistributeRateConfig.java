package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class CalculateHorizonDistributeRateConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotBlank(message = "dividendCollectionListName不能为空")
    private String dividendCollectionListName;

    @NotBlank(message = "divisorCollectionListName不能为空")
    private String divisorCollectionListName;

    @NotBlank(message = "itemName不能为空")
    private String itemName;

    @NotBlank(message = "ResultName不能为空")
    private String resultName;

}