package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class FilterScriptConfig extends ConditionConfig {

    private List<String> contextItems;

    private String script;

    private String scriptId;

    private String scriptName;

    private String scriptPath;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}