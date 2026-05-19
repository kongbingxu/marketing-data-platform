package com.br.marketing.infrastructure.domain.extraction.filter.external.zhongbang;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.infrastructure.domain.extraction.expression.ExpressionFactory;
import com.br.marketing.domain.extraction.component.filter.AbstractCommonFilter;
import com.br.marketing.domain.extraction.model.entity.config.FilterConfig;
import com.br.marketing.domain.extraction.model.entity.context.FilterContext;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description zhongBangBlackListFilter
 *
 */

@Service("zhongBangBlackListFilter")
@Slf4j
public class ZhongBangBlackListFilter extends AbstractCommonFilter<MarketingTransferUserEntity> {

    @Override
    public Result<List<MarketingTransferUserEntity>> getSourceDataList(FilterContext filterContext) throws Exception {
        List<MarketingTransferUserEntity> list = (List<MarketingTransferUserEntity>) filterContext.get("TransferUserList");
        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(list);
    }

    @Override
    public boolean filter(MarketingTransferUserEntity sourceData, FilterConfig filterConfig, FilterContext filterContext) throws Exception {
        JSONObject jo = JSONObject.parseObject(sourceData.getReserveField1());
        if (jo == null) {
            return false;
        }
        String isBlack = jo.getString("isBlack");

        if (StringUtils.isEmpty(isBlack)) {
            return false;
        }

        String expression = filterConfig.getExpression();
        if(!StringUtils.isEmpty(expression)) {
            Boolean parseResult = ExpressionFactory.parseExpression(expression,
                    "isBlack", isBlack, Boolean.class);
            if(!parseResult){
                return false;
            }
        }
        return true;
    }
}
