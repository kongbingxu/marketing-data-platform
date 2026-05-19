package com.br.marketing.domain.extraction.component.assembler;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;

public interface AssembleService {
    Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception;

}
