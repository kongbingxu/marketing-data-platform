package com.br.marketing.app.rule.flow.dynamic;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CommonDynamicUpdateConfig;
import com.br.marketing.domain.extraction.model.entity.context.CommonDynamicUpdateContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

@Data
@Slf4j
public class CommonDynamicUpdateFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CommonDynamicUpdateFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService commonDynamicDbService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            CommonDynamicUpdateConfig config = conditionFactory.applyAndValidate(condition, CommonDynamicUpdateConfig.class);

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonDynamicUpdateContext context = ContextFactory.supply(CommonDynamicUpdateContext.class, contextItems, roam);

            // enhanceParams
            enhanceParams(config, roam);

            String sqlContent = config.getSqlContent();
            int updateTotal = commonDynamicDbService.updateBySqlContent(sqlContent, context.getContext());
            String resultName = config.getResultName();
            roam.put(resultName, updateTotal);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(CommonDynamicUpdateConfig config, IceRoam roam) throws Exception {
        return true;
    }
}
