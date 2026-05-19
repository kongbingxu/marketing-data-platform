package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

@Data
public class CustomPlaceHolderParseConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotEmpty(message = "customPlaceHolder不能为空")
    private List<Map<String, Object>> customPlaceHolder;

}