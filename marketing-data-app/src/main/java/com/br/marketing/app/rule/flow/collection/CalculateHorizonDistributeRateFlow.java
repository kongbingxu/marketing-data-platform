package com.br.marketing.app.rule.flow.collection;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CalculateHorizonDistributeRateConfig;
import com.br.marketing.domain.extraction.model.entity.context.DataCollectContext;
import com.br.marketing.infrastructure.service.business.report.collect.DataCollectionOperator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class CalculateHorizonDistributeRateFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CalculateHorizonDistributeRateFlow】";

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
            CalculateHorizonDistributeRateConfig config = conditionFactory.applyAndValidate(condition, CalculateHorizonDistributeRateConfig.class);
            // enhanceParams
            enhanceParams(config);
            // supply context
            List<String> contextItems = config.getContextItems();
            DataCollectContext context = ContextFactory.supply(DataCollectContext.class, contextItems, roam);

            // calculateDistributeRate
            List<List<Map<String, Object>>> resList = operate(context.getContext(), config);
            if(resList == null){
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

    private boolean enhanceParams(CalculateHorizonDistributeRateConfig config) throws Exception {
        return true;
    }

    private List<List<Map<String, Object>>> operate(Map<String, Object> context, CalculateHorizonDistributeRateConfig config) throws Exception {
        List<List<Map<String, Object>>> resList = new ArrayList<>();
        String dividendCollectionListName = config.getDividendCollectionListName();
        String divisorCollectionListName = config.getDivisorCollectionListName();
        List<List<Map<String, Object>>> dividendCollectionList = (List<List<Map<String, Object>>>) context.get(dividendCollectionListName);
        List<List<Map<String, Object>>> divisorCollectionList = (List<List<Map<String, Object>>>) context.get(divisorCollectionListName);
        for(int i=0; i<dividendCollectionList.size(); i++){
            List<Map<String, Object>> dividendCollection = dividendCollectionList.get(i);
            List<Map<String, Object>> divisorCollection = divisorCollectionList.get(i);
            List<Map<String, Object>> distributeRateList = dataCollectionOperator.calculateHorizonDistributeRate(dividendCollection, divisorCollection
                    , config.getItemName());
            resList.add(distributeRateList);
        }
        return resList;
    }
}
