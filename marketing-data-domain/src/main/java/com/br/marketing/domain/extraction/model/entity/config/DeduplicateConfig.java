package com.br.marketing.domain.extraction.model.entity.config;

import com.br.marketing.common.util.orika.MappingItem;
import com.br.marketing.common.util.thread.ThreadConfig;
import lombok.Data;

import java.util.List;

@Data
public class DeduplicateConfig extends ConditionConfig {

    private String deduplicateName;

    private List<String> contextItems;

    private String expression;

    private String resultName;

    private ThreadConfig ThreadConfig;

    public boolean check() {
        return true;
    }

}