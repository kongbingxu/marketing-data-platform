package com.br.marketing.app.rule.flow.dynamic;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CommonDynamicQueryConfig;
import com.br.marketing.domain.extraction.model.entity.config.DataCollectionExtraConfig;
import com.br.marketing.domain.extraction.model.entity.context.CommonDynamicQueryContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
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
public class CommonDynamicQueryFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CommonDynamicQueryFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService commonDynamicDbService;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            CommonDynamicQueryConfig config = conditionFactory.applyAndValidate(condition, CommonDynamicQueryConfig.class);

            enhanceParams(config);

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonDynamicQueryContext context = ContextFactory.supply(CommonDynamicQueryContext.class, contextItems, roam);

            // execute sql
            String sqlContent = config.getSqlContent();
            List<Map<String, Object>> dataList = commonDynamicDbService.queryWithPlaceholder(sqlContent, context.getContext());
            if(CollectionUtils.isEmpty(dataList)){
                dataList = new ArrayList<>();
            }
            roam.put(config.getResultName(), dataList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(CommonDynamicQueryConfig config) throws Exception {
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            config.setContextItems(new ArrayList<>());
        }
        return true;
    }
}
