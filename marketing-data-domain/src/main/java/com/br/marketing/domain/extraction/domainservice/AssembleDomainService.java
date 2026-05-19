package com.br.marketing.domain.extraction.domainservice;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.extraction.component.assembler.AssembleService;
import com.br.marketing.domain.extraction.enums.AssemblerEnum;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AssembleDomainService {

    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        // Step check data
        if(assembleConfig==null || !assembleConfig.check()){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step find assembleEnum by ExportName
        AssemblerEnum assembleEnum = AssemblerEnum.findByAssembleName(assembleConfig.getAssemblerName());
        if(assembleEnum==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step find assembleService
        String assembleServiceName = assembleEnum.getAssemblerServiceName();
        AssembleService assembler = SpringContextUtil.getBean(assembleServiceName, AssembleService.class);
        if(assembler==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // assemble
        Result assembleResult = assembler.assemble(assembleConfig, assembleContext);
        return assembleResult;
    }

}
