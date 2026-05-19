package com.br.marketing.domain.extraction.model.entity.config;

import com.br.marketing.common.util.thread.ThreadConfig;
import lombok.Data;

import java.util.List;

@Data
public class TransferConfig extends ConditionConfig {

    private String transferName;

    private List<String> contextItems;

    private List<TransferMappingRule> mappingList;

    private ThreadConfig ThreadConfig;

    private String resultName;

    public boolean check() {
        return true;
    }

}