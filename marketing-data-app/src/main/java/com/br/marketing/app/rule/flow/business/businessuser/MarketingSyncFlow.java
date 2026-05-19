package com.br.marketing.app.rule.flow.business.businessuser;

import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncRepository;
import com.br.marketing.infrastructure.db.repository.MarketingSyncImplRepository;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

/**
 * @ClassName MarketingSyncFlow
 * @Description 获取上传数据明细
 * @Author kongbx
 * @Date 2024/5/15 13:46
 */
@Data
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class MarketingSyncFlow extends BaseLeafRoamFlow {


    @Resource
    @IceIgnore
    IMarketingSyncRepository iMarketingSyncRepository;
    @Resource
    @IceIgnore
    MarketingSyncImplRepository iMarketingSyncUserRepository;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {

        MqFactAdapt mqFactAdapt = (MqFactAdapt) roam.get(AutoRuleConstants.AUTO_RULE_ORIGIN);
        String requestId = mqFactAdapt.getRequestId();
        Long id = mqFactAdapt.getId();
        String apiCode = mqFactAdapt.getApiCode();
        Integer pageNo = (Integer) roam.get("pageNo");
        Integer pageSize = (Integer) roam.get("pageSize");

        List<MarketingSyncUserEntity> list = iMarketingSyncUserRepository.getMarketingSyncsByRequest(apiCode, requestId,pageNo,pageSize);

        if (list.isEmpty()) {
            return false;
        }

        roam.put(ContextItemConstants.INIT_USER_LIST, list);
        return true;
    }


}
