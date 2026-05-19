package com.br.marketing.app.rule.flow.judge;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.JudgeExpressionConfig;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

@Data
@Slf4j
public class JudgeExpressionFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【JudgeExpressionFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            JudgeExpressionConfig judgeExpressionConfig = conditionFactory.applyAndValidate(condition, JudgeExpressionConfig.class);

            List<String> contextItems = judgeExpressionConfig.getContextItems();
            CommonContext commonContext = ContextFactory.supply(CommonContext.class, contextItems, roam);

            Boolean execute = (Boolean) AviatorEvaluator.execute(judgeExpressionConfig.getExpression(), commonContext.getContext());
            if (execute) {
                return true;
            }
            log.warn(TITLE + "结束");
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        return false;
    }
}
