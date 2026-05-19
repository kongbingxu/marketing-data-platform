package com.br.marketing.infrastructure.domain.pushexport.strategy;

import com.alibaba.fastjson.JSONObject;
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

@Service("soleByCellAndTypeStrategy")
@Slf4j
public class SoleByCellAndUserTypeStrategy extends AbstractSoleStrategy {

    @Override
    public String supplementKey(PushSoleData pushSoleData) {
        String soleKey = pushSoleData.getSoleKey();
        try {
            JSONObject jsonObject = JSONObject.parseObject(soleKey);
            StringBuilder valueBuilder = new StringBuilder();
            for (String key : jsonObject.keySet()) {
                if (valueBuilder.length() > 0) {
                    valueBuilder.append("_");
                }
                valueBuilder.append(jsonObject.getString(key));
            }
            return "soleByCellAndUserType_" + valueBuilder.toString();
        } catch (Exception e) {
            return "soleByCellAndUserType_" + soleKey;
        }
    }

    @Override
    public LambdaQueryWrapper<MrpDistributeDataLogPO> addQueryCondition(
            PushSoleData pushSoleData, PushSoleRule pushSoleRule, LambdaQueryWrapper<MrpDistributeDataLogPO> wrapper) {
        Map<String, Object> soleParams = pushSoleRule.getSoleParams();
        Integer soleQuantity = Integer.parseInt(String.valueOf(soleParams.get(SoleStrategyConstants.SOLE_QUANTITY)));
        String soleUnit = String.valueOf(soleParams.get(SoleStrategyConstants.SOLE_UNIT));

        SoleInterval soleInterval = calculateSoleInterval(soleQuantity, soleUnit);
        String startDate = soleInterval.getStartDate();
        String endDate = soleInterval.getEndDate();
        String soleStrategyExtend = pushSoleRule.getSoleStrategyExtend();
        String soleValue = getSoleValue(pushSoleData, soleStrategyExtend);
        wrapper.eq(MrpDistributeDataLogPO::getCell, soleValue)
                .ge(MrpDistributeDataLogPO::getDistributeDate, startDate)
                .le(MrpDistributeDataLogPO::getDistributeDate, endDate);
        return wrapper;
    }

    @Override
    public MrpDistributeDataLogPO supplementDistributeLog(
            MrpDistributeDataLogPO distributeLog, PushSoleData pushSoleData, PushSoleRule pushSoleRule) {
        String soleStrategyExtend = pushSoleRule.getSoleStrategyExtend();
        String soleValue = getSoleValue(pushSoleData, soleStrategyExtend);
        distributeLog.setCell(soleValue);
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

    private String getSoleValue(PushSoleData pushSoleData, String soleStrategyExtend){
        StringBuilder valueBuilder = new StringBuilder();
        try {
            JSONObject jsonObject = JSONObject.parseObject(pushSoleData.getSoleKey());
            for (String key : jsonObject.keySet()) {
                if (valueBuilder.length() > 0) {
                    valueBuilder.append("_");
                }
                if (soleStrategyExtend.equals(key)) {
                    valueBuilder.append(transferCell(jsonObject.getString(key)));
                    continue;
                }
                valueBuilder.append(jsonObject.getString(key));
            }
        } catch (Exception e) {
            valueBuilder.append(pushSoleData.getSoleKey());
        }
        return valueBuilder.toString();
    }


}
