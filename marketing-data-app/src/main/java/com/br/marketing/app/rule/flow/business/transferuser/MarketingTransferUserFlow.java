package com.br.marketing.app.rule.flow.business.transferuser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.rule.flow.business.transferuser.contextconfig.MarketingTransferUserFlowConfig;
import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;

import cn.hutool.core.util.ObjectUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
public class MarketingTransferUserFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【MarketingTransferUserFlow】";

    private String condition;

    private String transferFlowConfig;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private ITransferUserRepository iTransferUserRepository;

    @IceIgnore
    private Expression compiledExpression;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            MqFactAdapt mqFactAdapt = (MqFactAdapt) roam.get(AutoRuleConstants.AUTO_RULE_ORIGIN);
            if(mqFactAdapt == null){
                return false;
            }
            String requestId = mqFactAdapt.getRequestId();
            Long id = mqFactAdapt.getId();
            String apiCode = mqFactAdapt.getApiCode();

            List<MarketingTransferUserEntity> transferUserList = iTransferUserRepository.getTransferUsersByInfoId(id, requestId, apiCode);
            if(CollectionUtils.isEmpty(transferUserList)){
                return false;
            }

            if (StringUtils.isNotEmpty(condition)) {
                for (MarketingTransferUserEntity entity : transferUserList) {
                    Boolean execute = (Boolean) compiledExpression.execute(BeanMap.create(entity));
                    if (!execute) {
                        transferUserList.remove(entity);
                    }
                }
            }

            Set<String> custNumSet = transferUserList.stream().map(t -> t.getCustNum()).collect(Collectors.toSet());
            MarketingTransferUserFlowConfig config = conditionFactory.transferConfig(transferFlowConfig, MarketingTransferUserFlowConfig.class);
            if(ObjectUtil.isNotEmpty(config)){
                if(StringUtils.isNotEmpty(config.getRepReserveCell())){
                    Set<String> reserveCellList = new HashSet();
                    transferUserList.forEach(t -> {
                        JSONObject reserveField1 = JSON.parseObject(t.getReserveField1());
                        if(ObjectUtil.isNotEmpty(reserveField1)){
                            String cell = reserveField1.getString(config.getReqCellKeyNm());
                            if(StringUtils.isNotEmpty(cell)){
                                reserveCellList.add(cell);
                            }
                        }
                    });
                    if(reserveCellList.size() > 0){
                        roam.put(config.getRepReserveCell(), reserveCellList);
                    }
                }
            }
            roam.put(ContextItemConstants.API_CODE, apiCode);
            roam.put(ContextItemConstants.TRANSFER_USER_LIST, transferUserList);
            roam.put(ContextItemConstants.CUST_NUM_SET, custNumSet);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    @Override
    public void afterPropertiesSet() {
        if (StringUtils.isNotBlank(condition)) {
            this.compiledExpression = AviatorEvaluator.compile(condition, false);
        }
    }
}

