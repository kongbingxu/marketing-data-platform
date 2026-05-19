package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class CustomSqlAssembleConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotEmpty
    private List<String> sqlTemplateList;

    @NotBlank
    private String resultName;



}