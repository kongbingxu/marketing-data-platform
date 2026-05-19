package com.br.marketing.app.rule.flow.business.transferuser;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
public class TransferDataAcquireFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【TransferDataAcquireFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private ITransferUserRepository iTransferUserRepository;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            // mqFactAdapt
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

            Set<String> custNumSet = transferUserList.stream().map(t -> t.getCustNum()).collect(Collectors.toSet());
            roam.put(ContextItemConstants.API_CODE, apiCode);
            roam.put(ContextItemConstants.TRANSFER_USER_LIST, transferUserList);
            roam.put(ContextItemConstants.CUST_NUM_SET, custNumSet);
            log.warn(TITLE + "结束");
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        return true;
    }
}
