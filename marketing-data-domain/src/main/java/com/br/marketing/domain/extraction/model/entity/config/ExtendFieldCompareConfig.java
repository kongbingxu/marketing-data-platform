package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class ExtendFieldCompareConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "apiCode不能为空")
    private String apiCode;

    @NotBlank(message = "bizType不能为空")
    private String bizType;

    @NotBlank(message = "fieldName不能为空")
    private String fieldName;

    @NotBlank(message = "newValueItem不能为空")
    private String newValueItem;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}