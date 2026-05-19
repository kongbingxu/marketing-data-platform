package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.mapper.RetryMainLogMapper;
import com.br.marketing.infrastructure.db.po.RetryMainLogPO;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.DassImportAdapDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @Description 单条数据推送Dass
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("dassPushGateway")
@Slf4j
public class DassPushGatewayImpl extends AbstractSinglePushGateway<String, DassImportAdapDTO> {


    @Resource
    private DassServiceClient dassServiceClient;

    @Autowired
    RedisClient redisChgService;


    @Resource
    RetryMainLogMapper retryMainLogMapper;

    @Override
    public Result beforeCall(String str) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    public Result<DassImportAdapDTO> mappingPushData(String pushInData, PushMappingRule pushMappingRule) throws Exception {
        DassImportAdapDTO pushTransferDataDTO = OrikaBeanMapperUtil.map(pushInData, String.class, DassImportAdapDTO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushTransferDataDTO);
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(DassImportAdapDTO dto, RetryRule retryRule) throws Exception {
        Result result = dassServiceClient.postHermesUserData(dto);
        if (!ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            RetryMainLogPO mainLog = new RetryMainLogPO();
            mainLog.setRetryType(1);
            mainLog.setRetryParam(JSON.toJSONString(dto));
            mainLog.setRetryParamType(dto.getClass().getName());
            mainLog.setRetryService("dassServiceClient");
            mainLog.setRetryMethod("postHermesUserData");
            mainLog.setRetryNum(0);
            mainLog.setRetryMaxNum(3);
            mainLog.setRetryStatus(1);
            mainLog.setCreateTime(new Date());
            mainLog.setIncrId(redisChgService.incr(RedisKeyConstant.RETRY_ID));
            retryMainLogMapper.insertSelective(mainLog);
        }
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }


    @Override
    public Result afterCall(String pushInData, DassImportAdapDTO dto, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
