package com.br.marketing.app.rule.flow.business.report;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.ReportRuleMultiParseConfig;
import com.br.marketing.infrastructure.service.business.report.parser.ReportRuleMultiParser;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.Map;

@Data
@Slf4j
public class ReportRuleMultiParseFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【ReportRuleMultiParseFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private ReportRuleMultiParser reportRuleMultiParser;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            ReportRuleMultiParseConfig config = conditionFactory.applyAndValidate(condition, ReportRuleMultiParseConfig.class);
            // enhanceParams
            enhanceParams(config);
            // supply all from roam
            CommonContext context = ContextFactory.supplyAll(CommonContext.class, roam);
            // parseReportRules
            Map<String, Object> paramMap = parseReportRules(context.getContext());
            roam.putAll(paramMap);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(ReportRuleMultiParseConfig config) throws Exception {
        return true;
    }

    private Map<String, Object> parseReportRules(Map<String, Object> context) throws Exception {
        Map<String, Object> paramMap = reportRuleMultiParser.parseRules(context);
        return paramMap;
    }
}
