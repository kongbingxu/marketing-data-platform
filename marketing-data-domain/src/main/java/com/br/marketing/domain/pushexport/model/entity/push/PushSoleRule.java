package com.br.marketing.domain.pushexport.model.entity.push;

import lombok.Data;

import java.util.Map;

@Data
public class PushSoleRule {

    private String soleStrategy;
    private String soleStrategyExtend;
    private Map<String, Object> soleParams;

}