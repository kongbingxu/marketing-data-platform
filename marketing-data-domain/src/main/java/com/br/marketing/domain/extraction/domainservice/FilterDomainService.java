package com.br.marketing.domain.extraction.domainservice;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.extraction.enums.FilterEnum;
import com.br.marketing.domain.extraction.component.filter.FilterService;
import com.br.marketing.domain.extraction.model.entity.config.FilterConfig;
import com.br.marketing.domain.extraction.model.entity.context.FilterContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FilterDomainService {

    public Result filter(FilterConfig filterConfig, FilterContext filterContext) throws Exception {
        // Step check data
        if(filterConfig==null || !filterConfig.check()){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step find extractionEnum by ExportName
        FilterEnum filterEnum = FilterEnum.findByName(filterConfig.getFilterName());
        if(filterEnum==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        // Step find assembleService
        String assembleServiceName = filterEnum.getFilterServiceName();
        FilterService filter = SpringContextUtil.getBean(assembleServiceName, FilterService.class);
        if(filter==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step filter
        Result filterResult = filter.filter(filterConfig, filterContext);
        return filterResult;
    }
}
