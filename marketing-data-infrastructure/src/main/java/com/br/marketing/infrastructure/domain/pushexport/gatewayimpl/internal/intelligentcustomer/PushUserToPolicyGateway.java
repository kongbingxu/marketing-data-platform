package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.intelligentcustomer;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.InterfaceDataCompareMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.intelligentcustomer.IntelligentCustomerServiceClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.*;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.google.common.base.Joiner;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description IntelligentCustomerPushGatewayImpl
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("pushUserToPolicyGateway")
@Slf4j
public class PushUserToPolicyGateway extends AbstractSinglePushGateway<String, PolicyRetryByRuleDTO> {

    @Resource
    private IntelligentCustomerServiceClient intelligentCustomerServiceClient;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Override
    public Result beforeCall(String dto) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = false, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(PolicyRetryByRuleDTO dto, RetryRule retryRule) throws Exception {
        List<Long> ids = dto.getIds();
        PushMarketingUserDTO pushMarketingUserDTO = dto.getPushMarketingUserDTO();
        Long infoId = dto.getInfoId();
        Result result = intelligentCustomerServiceClient.pushUser(pushMarketingUserDTO);
        if (ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            if (infoId != null) {
                saveBizLog(Joiner.on(",").join(ids), InterfaceHandlerEnum.INIT_TO_POLICY.getCode(), infoId);
            }
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        log.error("调用推送决策接口失败 -- {}", JSON.toJSONString(result));
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }

    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }


    @Override
    public Result<PolicyRetryByRuleDTO> mappingPushData(String pushInData, PushMappingRule pushMappingRule) throws Exception {
        PolicyRetryByRuleDTO pushTransferDataDTO = OrikaBeanMapperUtil.map(pushInData, String.class, PolicyRetryByRuleDTO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushTransferDataDTO);
    }

    @Override
    public Result afterCall(String pushInData, PolicyRetryByRuleDTO pushTransferDataDTO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
