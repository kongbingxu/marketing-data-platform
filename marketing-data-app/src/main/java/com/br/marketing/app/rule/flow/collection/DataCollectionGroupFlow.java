package com.br.marketing.app.rule.flow.collection;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionGroupConfig;
import com.br.marketing.domain.extraction.model.entity.context.DataCollectContext;
import com.br.marketing.infrastructure.service.business.report.collect.DataCollectionOperator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
@Slf4j
public class DataCollectionGroupFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【DataCollectGroupFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private DataCollectionOperator dataCollectionOperator;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            DataCollectionGroupConfig config = conditionFactory.applyAndValidate(condition, DataCollectionGroupConfig.class);
            // enhanceParams
            enhanceParams(config);
            // supply context
            List<String> contextItems = config.getContextItems();
            DataCollectContext context = ContextFactory.supply(DataCollectContext.class, contextItems, roam);
            // groupByCondition
            Map<String, List<Map<String, Object>>> paramMap = operate(context.getContext(), config);
            if(paramMap == null){
                paramMap = new HashMap<>();
            }
            Set<String> keySet = paramMap.keySet();
            String keySetName = (config.getKeySetName() == null ? (config.getResultName() + "KeySet") : config.getKeySetName());
            roam.put(keySetName, keySet);
            roam.put(config.getResultName(), paramMap);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(DataCollectionGroupConfig config) throws Exception {
        return true;

    }

    private Map<String, List<Map<String, Object>>> operate(Map<String, Object> context, DataCollectionGroupConfig config) throws Exception {
        Map<String, List<Map<String, Object>>> resMap = dataCollectionOperator.groupByCondition(context, config);
        return resMap;
    }
}
