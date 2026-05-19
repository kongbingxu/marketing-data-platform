package com.br.marketing.infrastructure.domain.pushexport.strategy;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.BrCipherMaker;
import com.br.common.util.StringUtils;
import com.br.marketing.common.constants.strategy.SoleStrategyConstants;
import com.br.marketing.common.validate.validators.user.UserValidator;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleRule;
import com.br.marketing.domain.pushexport.model.entity.sole.SoleInterval;
import com.br.marketing.infrastructure.db.po.MrpDistributeDataLogPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("soleByCellInValidStrategy")
@Slf4j
public class SoleByCellInValidStrategy extends AbstractSoleStrategy {

    @Override
    public String supplementKey(PushSoleData pushSoleData) {
        String cell = pushSoleData.getSoleKey();
        return "soleByCellInValid_" + cell;
    }

    @Override
    public LambdaQueryWrapper<MrpDistributeDataLogPO> addQueryCondition(
            PushSoleData pushSoleData, PushSoleRule pushSoleRule, LambdaQueryWrapper<MrpDistributeDataLogPO> wrapper) {
        String cell = pushSoleData.getSoleKey();

        wrapper.eq(MrpDistributeDataLogPO::getCell, transferCell(cell));
        if(!StringUtils.isEmpty(pushSoleData.getExtend())){
            wrapper.eq(MrpDistributeDataLogPO::getExtend, pushSoleData.getExtend());
        }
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
