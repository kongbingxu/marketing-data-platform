package com.br.marketing.app.rule.flow.statistic;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CommonStatisticConfig;
import com.br.marketing.domain.extraction.model.entity.config.StatisticItem;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

@Data
@Slf4j
public class CommonStatisticFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CommonStatisticFlow】";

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
            CommonStatisticConfig commonStatisticConfig = conditionFactory.applyAndValidate(condition, CommonStatisticConfig.class);

            List<StatisticItem> statisticItemList = commonStatisticConfig.getStatisticItemList();
            if (CollectionUtils.isEmpty(statisticItemList)) {
                log.warn(TITLE + "参数不存在");
                return true;
            }

            for (StatisticItem item : statisticItemList) {
                String collectionName = item.getCollectionName();
                String statisticField = item.getStatisticField();
                Collection collection = (Collection) roam.get(collectionName);
                if (CollectionUtils.isEmpty(collection)) {
                    item.setStatisticValue("empty");
                    continue;
                }
                if ("size".equals(statisticField)) {
                    item.setStatisticValue(String.valueOf(collection.size()));
                    continue;
                }
                item.setStatisticValue("");
            }
            String resultName = commonStatisticConfig.getResultName();
            roam.put(resultName, statisticItemList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return true;
        }
        log.warn(TITLE + "结束");
        return true;
    }
}
