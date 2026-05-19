package com.br.marketing.app.rule.flow.push;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.domainservice.PushExportDomainService;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.MrpProcessPushData;
import com.br.marketing.domain.pushexport.model.entity.push.PushDataCollection;
import com.br.marketing.domain.pushexport.repository.IPushDataRepository;
import com.googlecode.aviator.Expression;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

@Data
@Slf4j
public class PushExportFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【PushExportFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private PushExportDomainService pushExportDomainService;

    @Resource
    private IPushDataRepository pushDataRepository;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            PushExportConfig pushExportConfig = conditionFactory.applyAndValidate(condition, PushExportConfig.class);

            List<String> contextItems = pushExportConfig.getContextItems();

            // TODO 校验节点参数
            // 上下文参数迁移
            PushContext pushContext = ContextFactory.supply(PushContext.class, contextItems, roam);

            List pushInDataList = (List) pushContext.get(contextItems.get(0));

            PushDataCollection pushDataCollection = new PushDataCollection();
            pushDataCollection.setPushInDataList(pushInDataList);

            Result result = pushExportDomainService.pushDate(pushDataCollection, pushExportConfig, pushContext);
            if (result == null || !result.isSuccess()) {
                return false;
            }
            roam.put(RomaContextConstants.PUSH_RESULT, result);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            throw new RuntimeException(e);
        }
    }

    private void saveProcessPushData(List resultList) {
        MrpProcessPushData mrpProcessPushData = new MrpProcessPushData();
        mrpProcessPushData.setTraceId("");
        mrpProcessPushData.setProcessResult(JSONObject.toJSONString(resultList));
        pushDataRepository.savePushData(mrpProcessPushData);
    }
}
