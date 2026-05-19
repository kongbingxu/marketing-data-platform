package com.br.marketing.domain.pushexport.model.entity.config;

import com.br.marketing.common.util.thread.ThreadConfig;
import com.br.marketing.domain.extraction.model.entity.config.ConditionConfig;
import com.br.marketing.domain.pushexport.model.entity.push.*;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

@Data
public class PushExportConfig extends ConditionConfig {

    private String pushExport;

    private List<String> contextItems;

    private PushMappingRule pushMappingRule;

    private PushSoleRule pushSoleRule;

    private ThreadConfig pushThread;

    private RetryRule retryRule;

    private PushSpeed pushSpeed;

    /**
     * 批量推送时每批最大条数
     * 未配置或非法时使用 500；有效范围为 1～500（超过 500 会按 500 截断）。
     */
    private Integer pushBatchSize;

    public boolean check(){
        if(StringUtils.isEmpty(pushExport)|| pushMappingRule == null){
            return false;
        }
        return true;
    }

}