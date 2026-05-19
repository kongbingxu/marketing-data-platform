package com.br.marketing.domain.extraction.model.entity.config;

import com.br.marketing.common.util.thread.ThreadConfig;
import lombok.Data;

import java.util.List;

@Data
public class TransferScriptConfig extends ConditionConfig {

    private List<String> contextItems;

    private String script;

    private String resultName;

    public boolean check() {
        return true;
    }

}