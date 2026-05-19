package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ExtractSqlPredicateConfig extends ConditionConfig {

    @NotBlank(message = "sql不能为空")
    private String sql;
    @NotBlank(message = "apiCode不能为空")
    private String apiCode;

}