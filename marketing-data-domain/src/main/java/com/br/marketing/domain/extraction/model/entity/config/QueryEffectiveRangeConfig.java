package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;
import java.util.Set;

@Data
public class QueryEffectiveRangeConfig extends ConditionConfig {

    private List<String> contextItems;

    private Set<String> userTypeSet;

    private String apiCode;

    private String requestType;

    private String requestDate;

    @NotBlank(message = "validStartDate不能为空")
    private String validStartDate;

    @NotBlank(message = "validEndDate不能为空")
    private String validEndDate;
}