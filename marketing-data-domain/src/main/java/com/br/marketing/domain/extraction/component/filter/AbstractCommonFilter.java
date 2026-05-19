package com.br.marketing.domain.extraction.component.filter;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.extraction.model.entity.config.FilterConfig;
import com.br.marketing.domain.extraction.model.entity.context.FilterContext;

import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractCommonFilter<S> implements FilterService {

    @Override
    public Result<List<S>> filter(FilterConfig filterConfig, FilterContext filterContext) throws Exception{
        Result<List<S>> sourceResult = getSourceDataList(filterContext);
        if(sourceResult == null || !sourceResult.isSuccess() || sourceResult.getData()==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        List<S> sourceDataList = sourceResult.getData();

        List<S> filteredDataList = sourceDataList.parallelStream().filter((sourceData) -> {
            boolean isFilter;
            try {
                isFilter = filter(sourceData, filterConfig, filterContext);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return isFilter;
        }).collect(Collectors.toList());

        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(filteredDataList);
    }

    public abstract Result<List<S>> getSourceDataList(FilterContext filterContext) throws Exception;

    public abstract boolean filter(S sourceData, FilterConfig filterConfig, FilterContext filterContext) throws Exception;
}
