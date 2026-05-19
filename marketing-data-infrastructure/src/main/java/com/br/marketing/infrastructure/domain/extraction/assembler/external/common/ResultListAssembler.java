package com.br.marketing.infrastructure.domain.extraction.assembler.external.common;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.component.assembler.AbstractResultAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description resultListAssembler
 * @Author LiXiang
 * @CreateTime 2024-09-11
 */

@Service("resultListAssembler")
@Slf4j
public class ResultListAssembler extends AbstractResultAssembler {

    @Override
    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        return null;
    }
}
