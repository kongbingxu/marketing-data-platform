package com.br.marketing.app.rule.flow.dynamic;

import cn.hutool.core.util.ObjectUtil;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.enums.RequestTypeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.QueryEffectiveRangeConfig;
import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.*;

@Data
@Slf4j
public class QueryEffectiveRangeFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【QueryEffectiveRangeFlow】";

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
            QueryEffectiveRangeConfig config = conditionFactory.applyAndValidate(condition, QueryEffectiveRangeConfig.class);

            if (!enhanceParams(config, roam)) {
                log.warn(TITLE + "参数校验不正确");
                return false;
            }

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            // execute sql
            MarketingDataValidConfigPO validConfigPO = executeQueryId(config.getApiCode(), config.getRequestDate(),config.getUserTypeSet());
            if (ObjectUtil.isEmpty(validConfigPO)) {
                log.warn(TITLE + "查询结果为空");
                return false;
            }

            if (StringUtils.isEmpty(config.getValidStartDate()) || StringUtils.isEmpty(config.getValidEndDate())) {
                log.warn(TITLE + "有效期范围配置为空");
                return false;
            }

            roam.put(config.getValidStartDate(), validConfigPO.getValidStartDate());
            roam.put(config.getValidEndDate(), validConfigPO.getValidEndDate());

        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private MarketingDataValidConfigPO executeQueryId(String apiCode, String requestDate, Set<String> userTypeSet){
        MarketingDataValidConfigPO dataList = commonDynamicDbService.queryDataValidConfig(apiCode, requestDate, userTypeSet);
        return dataList;
    }

    private boolean enhanceParams(QueryEffectiveRangeConfig config, IceRoam roam) {
        // contextItems
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            config.setContextItems(new ArrayList<>());
        }

        String apiCode = StringUtils.defaultString(config.getApiCode(), roam.get("apiCode").toString());
        config.setApiCode(apiCode);
        String requestType = StringUtils.defaultString(config.getRequestType(), "");
        String requestDate = StringUtils.defaultString(config.getRequestDate(), "");
        if (StringUtils.isEmpty(config.getRequestType())) {
            requestType = String.valueOf(RequestTypeEnum.ZERO.getValue());
            config.setRequestType(requestType);
            requestDate = LocalDate.now().toString();
        } else if (requestType.equals(String.valueOf(RequestTypeEnum.ONE.getValue()))) {
            requestDate = LocalDate.now().minusDays(1).toString();
        }
        config.setRequestDate(requestDate);
        Set<String> userTypeSet = ObjectUtil.isEmpty(config.getUserTypeSet()) ? config.getUserTypeSet() : null;
        config.setUserTypeSet(userTypeSet);

        return true;
    }
}