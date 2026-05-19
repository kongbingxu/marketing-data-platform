package com.br.marketing.app.rule.flow.business.businessuser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncRepository;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.infrastructure.db.repository.MarketingSyncImplRepository;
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
public class MarketingSyncByIdFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【MarketingSyncByIdFlow】";


    @Resource
    @IceIgnore
    IMarketingSyncRepository iMarketingSyncRepository;
    @Resource
    @IceIgnore
    MarketingSyncImplRepository iMarketingSyncUserRepository;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            MqFactAdapt mqFactAdapt = (MqFactAdapt) roam.get(AutoRuleConstants.AUTO_RULE_ORIGIN);
            if (mqFactAdapt == null) {
                return false;
            }
            MrpMqFact mrpMqFact = mqFactAdapt.getMrpMqFact();
            JSONObject mrpJson = JSON.parseObject(mrpMqFact.getMessage());
            String apiCode = mrpJson.getString("apiCode");
            List<Long> ids = JSONObject.parseArray(mrpJson.getString("ids"), Long.class);
            List<MarketingSyncUserEntity> list = iMarketingSyncUserRepository.getMarketingSyncsByIds(apiCode, ids);
            if (CollectionUtils.isEmpty(list)) {
                return false;
            }
            Set<String> custNumSet = list.stream().map(t -> t.getCustNum()).collect(Collectors.toSet());
            roam.put(ContextItemConstants.API_CODE, apiCode);
            roam.put(ContextItemConstants.INIT_USER_LIST, list);
            roam.put(ContextItemConstants.CUST_NUM_SET, custNumSet);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;

    }
}
