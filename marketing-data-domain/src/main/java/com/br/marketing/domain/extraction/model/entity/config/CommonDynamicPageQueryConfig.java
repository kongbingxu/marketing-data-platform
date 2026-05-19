package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class CommonDynamicPageQueryConfig extends ConditionConfig {

    @NotBlank(message = "sqlContent不能为空")
    private String sqlContent;

    @NotNull(message = "sqlContent不能为空")
    private Integer pageSize;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}