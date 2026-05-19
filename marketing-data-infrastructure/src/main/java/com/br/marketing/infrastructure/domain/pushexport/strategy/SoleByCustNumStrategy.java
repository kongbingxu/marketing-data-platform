package com.br.marketing.infrastructure.domain.pushexport.strategy;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.constants.strategy.SoleStrategyConstants;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleRule;
import com.br.marketing.domain.pushexport.model.entity.sole.SoleInterval;
import com.br.marketing.infrastructure.db.po.MrpDistributeDataLogPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("soleByCustNumStrategy")
@Slf4j
public class SoleByCustNumStrategy extends AbstractSoleStrategy {

    @Override
    public String supplementKey(PushSoleData pushSoleData) {
        String custNum = pushSoleData.getSoleKey();
        return "soleByCustNum_" + custNum;
    }

    @Override
    public LambdaQueryWrapper<MrpDistributeDataLogPO> addQueryCondition(
            PushSoleData pushSoleData, PushSoleRule pushSoleRule, LambdaQueryWrapper<MrpDistributeDataLogPO> wrapper) {
        String custNum = pushSoleData.getSoleKey();

        Map<String, Object> soleParams = pushSoleRule.getSoleParams();
        Integer soleQuantity = Integer.parseInt(String.valueOf(soleParams.get(SoleStrategyConstants.SOLE_QUANTITY)));
        String soleUnit = String.valueOf(soleParams.get(SoleStrategyConstants.SOLE_UNIT));

        SoleInterval soleInterval = calculateSoleInterval(soleQuantity, soleUnit);
        String startDate = soleInterval.getStartDate();
        String endDate = soleInterval.getEndDate();
        wrapper.eq(MrpDistributeDataLogPO::getCustNum, custNum)
                .ge(MrpDistributeDataLogPO::getDistributeDate, startDate)
                .le(MrpDistributeDataLogPO::getDistributeDate, endDate);
        return wrapper;
    }

    @Override
    public MrpDistributeDataLogPO supplementDistributeLog(
            MrpDistributeDataLogPO distributeLog, PushSoleData pushSoleData, PushSoleRule pushSoleRule) {
        String custNum = pushSoleData.getSoleKey();
        distributeLog.setCustNum(custNum);
        return distributeLog;
    }
}
