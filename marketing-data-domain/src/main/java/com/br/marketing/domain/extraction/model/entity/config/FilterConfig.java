package com.br.marketing.domain.extraction.model.entity.config;

import com.br.marketing.common.util.thread.ThreadConfig;
import lombok.Data;

import java.util.List;

@Data
public class FilterConfig extends ConditionConfig {

    private String filterName;

    private List<String> contextItems;

    private String expression;

    private String resultName;

    private ThreadConfig threadConfig;

    public boolean check() {
        return true;
    }

}