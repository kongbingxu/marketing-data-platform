package com.br.marketing.app.rule.flow.business.report;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.ReportRuleParseConfig;
import com.br.marketing.domain.extraction.model.entity.context.ReportRuleParseContext;
import com.br.marketing.infrastructure.service.business.report.parser.ReportRuleParser;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.Map;

@Data
@Slf4j
public class ReportRuleParseFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【ReportRuleParseFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private ReportRuleParser reportRuleParser;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            ReportRuleParseConfig config = conditionFactory.applyAndValidate(condition, ReportRuleParseConfig.class);
            // enhanceParams
            enhanceParams(config);
            // supply all from roam
            ReportRuleParseContext context = ContextFactory.supplyAll(ReportRuleParseContext.class, roam);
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

    private boolean enhanceParams(ReportRuleParseConfig config) throws Exception {
        return true;

    }

    private Map<String, Object> parseReportRules(Map<String, Object> context) throws Exception {
        Map<String, Object> paramMap = reportRuleParser.parseRules(context);
        return paramMap;
    }
}
