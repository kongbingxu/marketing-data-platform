package com.br.marketing.app.rule.flow.dynamic;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.domain.extraction.model.entity.config.CommonDynamicBatQueryMktBiConfig;
import com.br.marketing.domain.extraction.model.entity.context.CommonDynamicQueryContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.C;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class CommonDynamicBatQueryMktBiFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CommonDynamicBatQueryMktBiFlow】";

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
            CommonDynamicBatQueryMktBiConfig config = conditionFactory.applyAndValidate(condition, CommonDynamicBatQueryMktBiConfig.class);

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonDynamicQueryContext context;
            if(!CollectionUtils.isEmpty(contextItems)){
                context = ContextFactory.supply(CommonDynamicQueryContext.class, contextItems, roam);
            } else {
                context = ContextFactory.supplyAll(CommonDynamicQueryContext.class, roam);
            }
            // enhanceParams
            enhanceParams(config, roam);

            // execute sql
            List<String> sqlContentList = config.getSqlContentList();
            List<List<Map<String, Object>>> batResultList = commonDynamicDbService.batQueryWithSqlListMktBi(sqlContentList, context.getContext());
            if(CollectionUtils.isEmpty(batResultList)){
                batResultList = new ArrayList<>();
            }
            roam.put(config.getResultName(), batResultList);

            // mergeResult
            List<Map<String, Object>> mergeResultList = mergeResult(config, batResultList);
            roam.put(config.getMergeResultName(), mergeResultList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private void enhanceParams(CommonDynamicBatQueryMktBiConfig config, IceRoam roam) throws Exception {
        List<String> sqlCollectList = config.getSqlCollectList();
        List<String> sqlAllContentList = new ArrayList<>();
        // sqlCollectList
        if(!CollectionUtils.isEmpty(sqlCollectList)){
            for(String collectName : sqlCollectList){
                Object o = roam.get(collectName);
                if(o == null){
                    throw new ParamsCheckException("collectName: "+collectName+", 不存在");
                }
                List<String> sqlList = (List<String>) o;
                sqlAllContentList.addAll(sqlList);
            }
        }
        List<String> sqlContentListConfig = config.getSqlContentList();
        if(!CollectionUtils.isEmpty(sqlContentListConfig)){
            sqlAllContentList.addAll(sqlContentListConfig);
        }
        if(CollectionUtils.isEmpty(sqlAllContentList)){
            throw new ParamsCheckException("sql配置为空");
        }
        config.setSqlContentList(sqlAllContentList);
    }

    private List<Map<String, Object>> mergeResult(CommonDynamicBatQueryMktBiConfig config, List<List<Map<String, Object>>> batResultList){
        List<Map<String, Object>> mergeResultList = new ArrayList<>();
        String mergeResultType = config.getMergeResultType();
        if(!"1".equals(mergeResultType)){
            return mergeResultList;
        }
        for(List<Map<String, Object>> resultList: batResultList){
            // 校验类型是否相同
            // addAll
            mergeResultList.addAll(resultList);
        }
        return mergeResultList;
    }
}
