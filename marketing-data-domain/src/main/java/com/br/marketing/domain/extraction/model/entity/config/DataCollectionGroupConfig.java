package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class DataCollectionGroupConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotEmpty(message = "groupCondition不能为空")
    private List<String> groupCondition;

    @NotBlank(message = "ResultName不能为空")
    private String resultName;

    private String keySetName;

}