package com.br.marketing.infrastructure.domain.pushexport.strategy;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.constants.strategy.SoleStrategyConstants;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleRule;
import com.br.marketing.domain.pushexport.model.entity.sole.SoleInterval;
import com.br.marketing.domain.pushexport.strategy.SoleStrategy;
import com.br.marketing.infrastructure.db.mapper.MrpDistributeDataLogMapper;
import com.br.marketing.infrastructure.db.po.MrpDistributeDataLogPO;
import com.br.marketing.infrastructure.service.redis.client.MarketingRedisClient;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;

@Slf4j
public abstract class AbstractSoleStrategy implements SoleStrategy {

    @Resource
    private MarketingRedisClient marketingRedisClient;

    @Resource
    private MrpDistributeDataLogMapper mrpDistributeDataLogMapper;


    @Override
    public boolean sole(PushSoleData pushSoleData, PushSoleRule pushSoleRule) {
        String apiCode = pushSoleData.getApiCode();

        Map<String, Object> soleParams = pushSoleRule.getSoleParams();
        Integer distributeDirection = Integer.parseInt(String.valueOf(soleParams.get(SoleStrategyConstants.DISTRIBUTE_DIRECTION)));
        String distributeDate = LocalDate.now().format(DateTimeFormatter.ofPattern(SoleStrategyConstants.DISTRIBUTE_DATE_FORMATTER));

        String supplementKey = supplementKey(pushSoleData);
        String redisKey = RedisKeyConstant.PUSH_SOLE_LOCK.concat(String.format(":%s:%d:%s", apiCode, distributeDirection, supplementKey));
        String lockValue = UUID.randomUUID().toString();
        try {
            marketingRedisClient.lock(redisKey, lockValue);

            LambdaQueryWrapper<MrpDistributeDataLogPO> wrapper = new LambdaQueryWrapper();
            wrapper.eq(MrpDistributeDataLogPO::getApiCode, apiCode)
                    .eq(MrpDistributeDataLogPO::getDistributeDirection, distributeDirection)
                    .orderByDesc(MrpDistributeDataLogPO::getId);
            addQueryCondition(pushSoleData, pushSoleRule, wrapper);
            MrpDistributeDataLogPO log = mrpDistributeDataLogMapper.selectOne(wrapper);

            if (log != null) {
                marketingRedisClient.unlock(redisKey, lockValue);
                return true;
            }

            MrpDistributeDataLogPO distributeLog = new MrpDistributeDataLogPO();
            distributeLog.setApiCode(apiCode);
            distributeLog.setDistributeDirection(distributeDirection);
            distributeLog.setDistributeDate(distributeDate);
            distributeLog.setSuccessDate(distributeDate);
            distributeLog.setPushStatus(1);
            distributeLog.setCell("");
            distributeLog.setCustNum("");
            distributeLog.setExtend(pushSoleData.getExtend());
            supplementDistributeLog(distributeLog, pushSoleData, pushSoleRule);
            mrpDistributeDataLogMapper.insert(distributeLog);

            marketingRedisClient.unlock(redisKey, lockValue);
            return false;
        } catch (Exception e) {
            marketingRedisClient.unlock(redisKey, lockValue);
            return true;
        }
    }

    public abstract String supplementKey(PushSoleData pushSoleData);

    public abstract LambdaQueryWrapper<MrpDistributeDataLogPO> addQueryCondition(
            PushSoleData pushSoleData, PushSoleRule pushSoleRule, LambdaQueryWrapper<MrpDistributeDataLogPO> wrapper);

    public abstract MrpDistributeDataLogPO supplementDistributeLog(
            MrpDistributeDataLogPO distributeLog, PushSoleData pushSoleData, PushSoleRule pushSoleRule);

    public SoleInterval calculateSoleInterval(Integer soleQuantity, String soleUnit) {
        LocalDate now = LocalDate.now();
        LocalDate startDate = now;
        LocalDate endDate = now;
        SoleInterval soleInterval = new SoleInterval();

        switch (soleUnit) {
            case "day":
                startDate = now.plusDays(soleQuantity);
                break;
            case "week":
                startDate = now.plusWeeks(soleQuantity);
                break;
            case "month":
                startDate = now.plusMonths(soleQuantity);
                break;
            case "permanent":
                startDate = LocalDate.parse("2014-03-19");
                break;
        }
        String startDateStr = startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String endDateStr = endDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        soleInterval.setStartDate(startDateStr);
        soleInterval.setEndDate(endDateStr);
        return soleInterval;
    }


}
