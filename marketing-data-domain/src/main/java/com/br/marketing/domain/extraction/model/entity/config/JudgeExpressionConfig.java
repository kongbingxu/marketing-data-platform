package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class JudgeExpressionConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "expression不能为空")
    private String expression;

    public boolean check() {
        return true;
    }

}