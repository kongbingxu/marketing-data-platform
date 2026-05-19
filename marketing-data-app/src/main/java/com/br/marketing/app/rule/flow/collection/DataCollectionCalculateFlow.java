package com.br.marketing.app.rule.flow.collection;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionCalculateConfig;
import com.br.marketing.domain.extraction.model.entity.context.DataCollectContext;
import com.br.marketing.infrastructure.service.business.report.collect.DataCollectionCalculator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class DataCollectionCalculateFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【DataCollectionCalculateFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private DataCollectionCalculator dataCollectionCalculator;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            DataCollectionCalculateConfig config = conditionFactory.applyAndValidate(condition, DataCollectionCalculateConfig.class);
            // enhanceParams
            enhanceParams(config);

            // supply context
            List<String> contextItems = config.getContextItems();
            DataCollectContext context = ContextFactory.supply(DataCollectContext.class, contextItems, roam);

            // extra operate
            List<Map<String, Object>> resList = operate(context.getContext(), config);
            if(CollectionUtils.isEmpty(resList)){
                resList = new ArrayList<>();
            }

            roam.put(config.getResultName(), resList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(DataCollectionCalculateConfig config) throws Exception {
        return true;

    }

    private List<Map<String, Object>> operate(Map<String, Object> context, DataCollectionCalculateConfig config) throws Exception {
        List<Map<String, Object>> resList = dataCollectionCalculator.calculate(context, config);
        return resList;
    }
}
