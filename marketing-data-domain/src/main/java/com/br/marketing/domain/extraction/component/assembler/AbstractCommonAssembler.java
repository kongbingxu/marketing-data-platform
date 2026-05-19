package com.br.marketing.domain.extraction.component.assembler;

import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;

/**
 * AbstractCommonAssembler
 * 自定义组装器
 */
public abstract class AbstractCommonAssembler<S, T> implements AssembleService {

    public abstract T assemble(S assembleSourceData, AssembleContext assembleContext) throws Exception;

}
