package com.br.marketing.app.service.autorule;

import com.alibaba.fastjson.JSON;
import com.br.common.log.AlertLog;
import com.br.marketing.app.service.mqfactadapt.AbstractMqFactAdapt;
import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.annoation.MqIdempotent;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.enums.MqIdempotentTableType;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.context.MqIdempotentContext;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.infrastructure.db.po.MrpRuleMappingPO;
import com.br.marketing.infrastructure.service.business.autorule.AutoRuleMappingManager;
import com.br.marketing.infrastructure.service.business.processaction.ProcessActionManager;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.ice.common.dto.IceFinalExceptionObj;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * AutoRuleProcessor
 *
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
@Slf4j
public class AutoRuleProcessor implements ApplicationContextAware {

    private final static Map<Integer, AbstractMqFactAdapt> abstractMqFactAdapt = new HashMap<>();

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private ProcessActionManager processActionManager;

    @Resource
    private AutoRuleMappingManager autoRuleMappingManager;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        Map<String, AbstractMqFactAdapt> factAdaptMap = applicationContext.getBeansOfType(AbstractMqFactAdapt.class);
        factAdaptMap.values().forEach(t -> {
            abstractMqFactAdapt.putIfAbsent(t.getSceneTypeEnum().getValue(), t);
        });
        log.warn("abstractMqFactAdapt已加载");
    }

    @MqIdempotent(tableType = MqIdempotentTableType.SPECIAL)
    public Result process(String msg) {
        Result result = new Result().failure();
        try {
            // action
            Map<String, String> mrpConsumerAction = mrpCommonConfig.getMrpConsumerAction();
            String consumerAction = mrpConsumerAction.get("consumerUniversalTransfer");
            processActionManager.action("consumerUniversalTransfer", consumerAction, msg);

            // mqFactAdapt
            MrpMqFact mqFact = JSON.parseObject(msg, MrpMqFact.class);
            AbstractMqFactAdapt mqFactAdapt = abstractMqFactAdapt.get(mqFact.getSource());
            if (ObjectUtils.isEmpty(mqFactAdapt)) {
                writeAlertLog(String.format("源类型错误,请求参数【%s】",msg));
                return result.success().setDate(Boolean.FALSE);
            }

            // 数据源处理
            MqFactAdapt origin = mqFactAdapt.getOrigin(mqFact);
            if (origin == null) {
                writeAlertLog(String.format("获取不到源数据,请求参数【%s】",msg));
                return result.success().setDate(Boolean.FALSE);
            }

            String apiCode = origin.getApiCode();
            // 同步到ThreadLocal，供幂等性切面使用
            MqIdempotentContext.setApiCode(apiCode);

            Integer sourceType = mqFact.getSource();
            String mqFactRuleScene = mqFact.getRuleScene();
            List<MrpRuleMappingPO> ruleMappingList = autoRuleMappingManager.findScene(apiCode, sourceType, mqFactRuleScene);
            if (CollectionUtils.isEmpty(ruleMappingList)) {
                log.warn("未获取到自动化规则, apiCode: {}, sourceType: {}", apiCode, sourceType);
                String errMsg = String.format("未获取到自动化场景,请求参数【%s】", msg);
                writeAlertLog(errMsg);
                throw new RuntimeException(errMsg);
            }

            for (MrpRuleMappingPO ruleMapping : ruleMappingList) {
                String ruleScene = ruleMapping.getRuleScene();
                if (StringUtils.isBlank(ruleScene)) {
                    throw new ParamsCheckException("获取自动化规则异常");
                }
                IcePack pack = new IcePack();
                pack.setScene(ruleScene);
                IceRoam roam = new IceRoam();
                roam.put(AutoRuleConstants.AUTO_RULE_ORIGIN, origin);
                roam.put(ContextItemConstants.API_CODE,origin.getApiCode());
                pack.setRoam(roam);
                Ice.syncProcess(pack);
                IceFinalExceptionObj exceptionObj = Ice.syncProcessFinalException(pack);

                if (exceptionObj.getIsException()) {
                    if (Objects.equals(exceptionObj.getExceptionType(),2)) {
                        throw new InterruptedException("第四层，Ice.syncProcessFinalException方法InterruptedException异常，期望mq重投：msg：" + msg);
                    }
                    log.error("第四层，Ice.syncProcessFinalException方法异常，期望mq重投，msg:{}", msg);
                    throw new RuntimeException("第四层，Ice.syncProcessFinalException方法普通异常，期望mq重投：msg：" + msg);
                }
            }

        } catch (Exception e) {
            log.error("消费异常{}", e.getMessage(), e);
            throw new RuntimeException("msg：" + msg + "，errMsg：" + e.getMessage(), e);
        }
        return result.success().setDate(Boolean.FALSE);
    }

    private void writeAlertLog(String message){
        log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.MQ_RULE_CONSUMER_ERROR.getCode(), message
                , "【实时数据分发消费异常】"));
    }
}
