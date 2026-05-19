package com.br.marketing.domain.extraction.context;

import com.br.marketing.domain.extraction.model.entity.context.AssembleContextItem;

public interface AssembleContextRuleExecutor<R extends AssembleContextItem> {

    AssembleContextItem execute();
}
