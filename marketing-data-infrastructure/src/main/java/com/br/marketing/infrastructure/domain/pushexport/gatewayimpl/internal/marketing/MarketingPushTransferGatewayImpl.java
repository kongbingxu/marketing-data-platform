package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.marketing;

import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.marketing.MarketingApiServiceClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.marketingapi.input.PushTransferDataDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Description marketingPushTransferGateway
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("marketingPushTransferGateway")
@Slf4j
public class MarketingPushTransferGatewayImpl extends AbstractSinglePushGateway<String, PushTransferDataDTO> {

    @Resource
    private MarketingApiServiceClient marketingApiServiceClient;

    @Override
    public Result beforeCall(String dto) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(PushTransferDataDTO dto, RetryRule retryRule) throws Exception {
        Result<Boolean> booleanResult = marketingApiServiceClient.pushTransfer(dto);
        if(booleanResult.getCode().equals(1)){
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        return new Result().setCode(ResultCode.FAIL.getValue());
    }

    @Override
    public Result<PushTransferDataDTO> mappingPushData(String pushInData, PushMappingRule pushMappingRule) throws Exception {
        PushTransferDataDTO pushTransferDataDTO = OrikaBeanMapperUtil.map(pushInData, String.class, PushTransferDataDTO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushTransferDataDTO);
    }

    @Override
    public Result afterCall(String pushInData, PushTransferDataDTO pushTransferDataDTO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
