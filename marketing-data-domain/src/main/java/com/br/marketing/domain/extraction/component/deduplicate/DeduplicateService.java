package com.br.marketing.domain.extraction.component.deduplicate;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.DeduplicateConfig;
import com.br.marketing.domain.extraction.model.entity.config.TransferConfig;
import com.br.marketing.domain.extraction.model.entity.context.DeduplicateContext;
import com.br.marketing.domain.extraction.model.entity.context.TransferContext;

public interface DeduplicateService {

    Result deduplicate(DeduplicateConfig deduplicateConfig, DeduplicateContext deduplicateContext) throws Exception;

}
