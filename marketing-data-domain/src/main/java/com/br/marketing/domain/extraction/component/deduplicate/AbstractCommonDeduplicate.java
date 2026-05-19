package com.br.marketing.domain.extraction.component.deduplicate;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.DeduplicateConfig;
import com.br.marketing.domain.extraction.model.entity.context.DeduplicateContext;

import java.util.List;

public abstract class AbstractCommonDeduplicate<S, T> implements DeduplicateService {

    @Override
    public Result<List<S>> deduplicate(DeduplicateConfig deduplicateConfig, DeduplicateContext deduplicateContext) throws Exception{
        return null;
    }

    public abstract Result<T> deduplicate(S sourceData, DeduplicateConfig deduplicateConfig, DeduplicateContext deduplicateContext) throws Exception;
}
