package com.br.marketing.infrastructure.domain.pushexport.strategy;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.BrCipherMaker;
import com.br.marketing.common.constants.strategy.SoleStrategyConstants;
import com.br.marketing.common.validate.validators.user.UserValidator;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleRule;
import com.br.marketing.domain.pushexport.model.entity.sole.SoleInterval;
import com.br.marketing.infrastructure.db.po.MrpDistributeDataLogPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("soleByCellStrategy")
@Slf4j
public class SoleByCellStrategy extends AbstractSoleStrategy {

    @Override
    public String supplementKey(PushSoleData pushSoleData) {
        String cell = pushSoleData.getSoleKey();
        return "soleByCell_" + cell;
    }

    @Override
    public LambdaQueryWrapper<MrpDistributeDataLogPO> addQueryCondition(
            PushSoleData pushSoleData, PushSoleRule pushSoleRule, LambdaQueryWrapper<MrpDistributeDataLogPO> wrapper) {
        String cell = pushSoleData.getSoleKey();

        Map<String, Object> soleParams = pushSoleRule.getSoleParams();
        Integer soleQuantity = Integer.parseInt(String.valueOf(soleParams.get(SoleStrategyConstants.SOLE_QUANTITY)));
        String soleUnit = String.valueOf(soleParams.get(SoleStrategyConstants.SOLE_UNIT));

        SoleInterval soleInterval = calculateSoleInterval(soleQuantity, soleUnit);
        String startDate = soleInterval.getStartDate();
        String endDate = soleInterval.getEndDate();
        wrapper.eq(MrpDistributeDataLogPO::getCell, transferCell(cell))
                .ge(MrpDistributeDataLogPO::getDistributeDate, startDate)
                .le(MrpDistributeDataLogPO::getDistributeDate, endDate);
        return wrapper;
    }

    @Override
    public MrpDistributeDataLogPO supplementDistributeLog(
            MrpDistributeDataLogPO distributeLog, PushSoleData pushSoleData, PushSoleRule pushSoleRule) {
        String cell = pushSoleData.getSoleKey();
        distributeLog.setCell(transferCell(cell));
        return distributeLog;
    }

    private String transferCell(String cell){
        UserValidator userValidator = new UserValidator(1);
        if(userValidator.validatePhone(cell)){
            return BrCipherMaker.getInstance().encode(cell);
        }else {
            return cell;
        }
    }
}
