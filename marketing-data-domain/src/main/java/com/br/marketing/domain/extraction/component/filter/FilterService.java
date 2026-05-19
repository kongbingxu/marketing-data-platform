package com.br.marketing.domain.extraction.component.filter;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.FilterConfig;
import com.br.marketing.domain.extraction.model.entity.context.FilterContext;

public interface FilterService {

    Result filter(FilterConfig filterConfig, FilterContext filterContext) throws Exception;

}
