package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class RelatedDataAcquisitionConfig extends ConditionConfig {


    private List<String> contextItems;

    private String dataSource;

    @NotBlank(message = "sqlCondition不能为空")
    private String sqlCondition;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}