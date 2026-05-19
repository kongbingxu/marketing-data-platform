package com.br.marketing.domain.extraction.model.entity.config;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Map;

@Data
public class RoamSetConfig extends ConditionConfig {

    @NotNull
    private Map<String, Object> paramsMap;

}