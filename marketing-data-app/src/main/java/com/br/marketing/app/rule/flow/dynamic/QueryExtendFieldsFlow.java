package com.br.marketing.app.rule.flow.dynamic;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.collection.CollectionCalculatorUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.QueryExtendFieldsConfig;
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
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
public class QueryExtendFieldsFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【QueryExtendFieldsFlow】";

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
            QueryExtendFieldsConfig config = conditionFactory.applyAndValidate(condition, QueryExtendFieldsConfig.class);

            enhanceParams(config);

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            // execute sql
            String sqlContent = config.getSqlContent();
            List<Map<String, Object>> dataList = executeSql(sqlContent, context);

            List<String> resultList = calculateResult(config, dataList);
            if (CollectionUtils.isEmpty(resultList)) {
                resultList = new ArrayList<>();
            }
            roam.put(config.getResultName(), resultList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(QueryExtendFieldsConfig config) {
        List<String> contextItems = config.getContextItems();
        if (CollectionUtils.isEmpty(contextItems)) {
            config.setContextItems(new ArrayList<>());
        }
        return true;
    }

    private List<Map<String, Object>> executeSql(String sqlContent, CommonContext context) throws Exception {
        List<Map<String, Object>> dataList = commonDynamicDbService.queryWithPlaceholder(sqlContent,
                context.getContext());
        if (CollectionUtils.isEmpty(dataList)) {
            return new ArrayList<>();
        }
        return dataList;
    }

    private List<String> calculateResult(QueryExtendFieldsConfig config, List<Map<String, Object>> fieldGroupList) {
        if(CollectionUtils.isEmpty(fieldGroupList)){
            return new ArrayList<>();
        }
        List<List<String>> fieldKeyList = fieldGroupList.stream().map((Map<String, Object> data) -> {
            String fieldKeysStr = StringUtils.defaultString(data.get(config.getFieldKeyName()), "");
            List<String> fieldList = JSONObject.parseArray(fieldKeysStr, String.class);
            return fieldList;
        }).collect(Collectors.toList());

        String mergeType = config.getMergeType();
        List<String> resultList = new ArrayList();
        switch (mergeType) {
            case "1":
                Set unionSet = CollectionCalculatorUtils.union(fieldKeyList);
                resultList = new ArrayList(unionSet);
                resultList = resultList.stream().sorted().collect(Collectors.toList());
                break;
            //TODO other case
            default:
                break;
        }
        return resultList;
    }
}