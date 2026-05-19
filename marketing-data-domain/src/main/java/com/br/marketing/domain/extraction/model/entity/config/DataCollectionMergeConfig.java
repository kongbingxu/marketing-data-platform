package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

@Data
public class DataCollectionMergeConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotEmpty(message = "mergeRule不能为空")
    private List<Map<String, Object>> mergeRule;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}