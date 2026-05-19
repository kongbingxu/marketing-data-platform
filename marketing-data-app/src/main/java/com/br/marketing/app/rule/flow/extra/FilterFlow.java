package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.domainservice.FilterDomainService;
import com.br.marketing.domain.extraction.model.entity.config.FilterConfig;
import com.br.marketing.domain.extraction.model.entity.context.FilterContext;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

@Data
@Slf4j
public class FilterFlow extends BaseLeafRoamFlow {

    @Resource
    @IceIgnore
    private FilterDomainService filterDomainService;

    private String condition;

    private static final String TITLE = "FilterFlow";

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            FilterConfig filterConfig = JSONObject.parseObject(condition, FilterConfig.class);
            List<String> contextItems = filterConfig.getContextItems();

            FilterContext filterContext = ContextFactory.supply(FilterContext.class, contextItems, roam);

            Result filterResult = filterDomainService.filter(filterConfig, filterContext);
            if (filterResult == null || !filterResult.isSuccess() || filterResult.getData() == null) {
                return false;
            }

            List filteredList = (List) filterResult.getData();
            String resultName = filterConfig.getResultName();
            roam.put(resultName, filteredList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
