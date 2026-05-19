package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class AssembleScriptConfig extends ConditionConfig {

    private List<String> contextItems;

    private String script;

    private String scriptId;

    private String scriptName;

    private String scriptPath;

    @NotEmpty(message = "resultList不能为空")
    private List<String> resultList;

    private String scriptDebug;

}