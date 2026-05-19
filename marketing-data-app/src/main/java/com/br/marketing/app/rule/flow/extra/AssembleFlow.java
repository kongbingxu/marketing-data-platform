package com.br.marketing.app.rule.flow.extra;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.domainservice.AssembleDomainService;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class AssembleFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【AssembleFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private AssembleDomainService assembleDomainService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            AssembleConfig assembleConfig = conditionFactory.applyAndValidate(condition, AssembleConfig.class);

            // create assembleContext by contextItems
            List<String> contextItems = assembleConfig.getContextItems();
            AssembleContext assembleContext = ContextFactory.supply(AssembleContext.class, contextItems, roam);

            Result assembleResult = assembleDomainService.assemble(assembleConfig, assembleContext);
            if (assembleResult == null || !assembleResult.isSuccess() || assembleResult.getData() == null) {
                return false;
            }

            Map<String, Object> assembleResultMap = (Map<String, Object>) assembleResult.getData();
            List<String> resultList = assembleConfig.getResultList();
            for(String resultName : resultList){
                if(assembleResultMap.get(resultName)==null){
                    log.warn(TITLE + "结果参数"+resultName+"未完成组装");
                    return false;
                }
            }

            roam.putAll(assembleResultMap);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
