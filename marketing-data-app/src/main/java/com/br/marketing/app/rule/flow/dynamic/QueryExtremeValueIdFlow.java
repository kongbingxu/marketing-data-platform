package com.br.marketing.app.rule.flow.dynamic;

import cn.hutool.core.util.ObjectUtil;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.QueryExtremeValueIdConfig;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

@Data
@Slf4j
public class QueryExtremeValueIdFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【QueryExtremeValueIdFlow】";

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
            QueryExtremeValueIdConfig config = conditionFactory.applyAndValidate(condition, QueryExtremeValueIdConfig.class);

            if (!enhanceParams(config)) {
                log.warn(TITLE + "参数校验不正确");
                return false;
            }

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            // execute sql
            String sqlContent = config.getQueryIdSqlContent();
            Map<String, Long> idMap = executeSql(sqlContent, contextItems, roam);
            if (ObjectUtil.isEmpty(idMap) || ObjectUtil.isEmpty(config.getResultName())) {
                log.warn(TITLE + "查询结果为空");
                return false;
            }

            roam.put(config.getResultName(), idMap);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private Map<String, Long> executeSql(String sqlContent, List<String> contextItems, IceRoam roam) {
        Map<String, Long> stringLongMap = new HashMap<>();
        try {
            if (ObjectUtil.isNotEmpty(contextItems)) {
                if (StringUtils.isNotEmpty(contextItems.get(0))) {
                    sqlContent = sqlContent.replace("${" + contextItems.get(0) + "}", roam.get(contextItems.get(0)).toString());
                }
                if (StringUtils.isNotEmpty(contextItems.get(1))) {
                    sqlContent = sqlContent.replace("${" + contextItems.get(1) + "}", roam.get(contextItems.get(1)).toString());
                }
            }
            stringLongMap = commonDynamicDbService.queryExtremeValueId(sqlContent);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
        }
        return stringLongMap;
    }

    private boolean enhanceParams(QueryExtremeValueIdConfig config) {
        // contextItems
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            config.setContextItems(new ArrayList<>());
        }
        // sqlContent
        String sqlContent = config.getQueryIdSqlContent();
        if(StringUtils.isEmpty(sqlContent)){
            log.warn(TITLE + "没有配置查询sql");
            return false;
        }

        return true;
    }
}