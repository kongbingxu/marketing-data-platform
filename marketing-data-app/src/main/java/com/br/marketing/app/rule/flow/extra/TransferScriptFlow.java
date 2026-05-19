package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.TransferScriptConfig;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class TransferScriptFlow extends BaseLeafRoamFlow {

    private static final String TITLE = "TransferScriptFlow";

    private String condition;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            TransferScriptConfig transferScriptConfig = JSONObject.parseObject(condition, TransferScriptConfig.class);
            List<String> contextItems = transferScriptConfig.getContextItems();

            CommonContext commonContext = ContextFactory.supply(CommonContext.class, contextItems, roam);
            Map<String, Object> context = commonContext.getContext();
            Map<String, Object> transferResultMap = (Map<String, Object>) AviatorEvaluator
                    .execute(transferScriptConfig.getScript(), context);

            String resultName = transferScriptConfig.getResultName();
            roam.put(resultName, resultName);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
