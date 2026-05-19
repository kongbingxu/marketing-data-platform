package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

@Data
public class ReportFieldInsertMktBiConfig extends ConditionConfig {

    @NotEmpty(message = "contextItems不能为空")
    private List<String> contextItems;

    @NotEmpty(message = "reportId不能为空")
    private String reportId;

    @NotEmpty(message = "fieldY不能为空")
    private String fieldY;

    @NotEmpty(message = "fieldList不能为空")
    private List<Map<String, String>> fieldList;

}