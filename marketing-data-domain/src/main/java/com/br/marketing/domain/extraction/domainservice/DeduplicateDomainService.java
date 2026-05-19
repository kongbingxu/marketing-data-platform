package com.br.marketing.domain.extraction.domainservice;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.extraction.component.deduplicate.DeduplicateService;
import com.br.marketing.domain.extraction.enums.DeduplicateEnum;
import com.br.marketing.domain.extraction.model.entity.config.DeduplicateConfig;
import com.br.marketing.domain.extraction.model.entity.context.DeduplicateContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DeduplicateDomainService {

    public Result deduplicate(DeduplicateConfig deduplicateConfig, DeduplicateContext deduplicateContext) throws Exception {
        // Step check data
        if(deduplicateConfig==null || !deduplicateConfig.check()){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step find DeduplicateEnum by ExportName
        DeduplicateEnum deduplicateEnum = DeduplicateEnum.findByName(deduplicateConfig.getDeduplicateName());
        if(deduplicateEnum==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        // Step find service
        String serviceName = deduplicateEnum.getDeduplicateServiceName();
        DeduplicateService service = SpringContextUtil.getBean(serviceName, DeduplicateService.class);
        if(service==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step transfer
        Result result = service.deduplicate(deduplicateConfig, deduplicateContext);
        return result;
    }
}
