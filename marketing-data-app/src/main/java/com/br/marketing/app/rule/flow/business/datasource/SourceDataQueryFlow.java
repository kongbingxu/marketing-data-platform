package com.br.marketing.app.rule.flow.business.datasource;

import com.br.common.log.AlertLog;
import com.br.marketing.app.service.consumer.RealTimeDataConsumerService;
import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.BeanUtils;

import javax.annotation.Resource;
import java.util.Map;

@Data
@Slf4j
public class SourceDataQueryFlow extends BaseLeafRoamFlow {

    private static final String TITLE = "SourceDataQueryFlow";

    private String condition;

    @Resource
    @IceIgnore
    private RealTimeDataConsumerService realTimeDataConsumerService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            Map<String, Object> contentMap = (Map<String, Object>) roam.get(RomaContextConstants.CONTENT);
            MrpMqFact fact = new MrpMqFact();
            BeanUtils.populate(fact, contentMap);
            Result<MqFactAdapt> originResult = realTimeDataConsumerService.getOriginBySource(fact);
            if (originResult == null || !originResult.isSuccess()) {
                return false;
            }
            MqFactAdapt origin = originResult.getData();
            roam.put(AutoRuleConstants.AUTO_RULE_ORIGIN, origin);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }
}