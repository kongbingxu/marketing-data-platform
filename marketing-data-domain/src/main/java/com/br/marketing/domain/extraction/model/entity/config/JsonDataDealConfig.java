package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class JsonDataDealConfig extends ConditionConfig {

    private List<String> contextItems;

    @NotBlank(message = "resultName不能为空")
    private String resultName;

}