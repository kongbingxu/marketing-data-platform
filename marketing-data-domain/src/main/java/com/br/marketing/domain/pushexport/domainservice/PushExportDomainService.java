package com.br.marketing.domain.pushexport.domainservice;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.pushexport.enums.PushExportEnum;
import com.br.marketing.domain.pushexport.gateway.PushGateway;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PushExportDomainService {

    private final static String TITLE = "【PushExportDomainService】";

    public Result pushDate(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) {
        Result result;
        try {
            // Step check data
            if (pushDataCollection == null || !pushDataCollection.check()) {
                return new Result().setCode(ResultCode.FAIL.getValue());
            }

            // Step find pushExportEnum by ExportName
            PushExportEnum pushExportEnum = PushExportEnum.findByExportName(pushExportConfig.getPushExport());
            if (pushExportEnum == null) {
                return new Result().setCode(ResultCode.FAIL.getValue());
            }

            // Step find pushGateway
            String exportGatewayName = pushExportEnum.getExportGatewayName();
            PushGateway pushGateway = SpringContextUtil.getBean(exportGatewayName, PushGateway.class);
            if (pushGateway == null) {
                return new Result().setCode(ResultCode.FAIL.getValue());
            }

            // Step create RateLimiter
            PushSpeed pushSpeed = pushExportConfig.getPushSpeed();
            createRateLimiter(pushSpeed);

            result = pushGateway.push(pushDataCollection, pushExportConfig, pushContext);
            log.warn(TITLE + "push result: {}", JSONObject.toJSONString(result));
        } catch (Exception e) {
            log.error(TITLE + "push error", e);
            throw new RuntimeException(e);
        }
        return result;
    }

    private void createRateLimiter(PushSpeed pushSpeed) {
        Integer speed = pushSpeed.getSpeed();
        String speedUnit = pushSpeed.getSpeedUnit();

        // RRateLimiter rateLimiter = redisson.getRateLimiter(“myRateLimiter”);
        // 最大流速 = 每1秒钟产生10个令牌

        // rateLimiter.trySetRate(RateType.OVERALL, 10, 1, RateIntervalUnit.SECONDS);
        // return rateLimiter;
    }
}
