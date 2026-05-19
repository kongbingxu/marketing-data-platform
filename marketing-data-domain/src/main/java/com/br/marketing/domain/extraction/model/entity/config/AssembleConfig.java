package com.br.marketing.domain.extraction.model.entity.config;

import com.br.marketing.common.util.thread.ThreadConfig;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AssembleConfig extends ConditionConfig {

    private List<String> contextItems;

    private String assemblerName;

    private List<String> resultList;

    private ThreadConfig assembleThread;

    private List<Map<String, Object>> mappingList;

    public boolean check() {
        return true;
    }

}