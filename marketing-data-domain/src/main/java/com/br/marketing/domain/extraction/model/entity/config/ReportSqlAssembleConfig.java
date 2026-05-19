package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class ReportSqlAssembleConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank
    private String sqlContent;

    @NotBlank
    private String resultName;



}