package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.intelligentcustomer;

import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.mapper.CustomerInfoPushMainMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.intelligentcustomer.IntelligentCustomerServiceClient;
import com.br.marketing.domain.extraction.model.entity.internal.marketingapi.input.PushInfoListVO;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushInfoFilterDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.output.PolicyResultByTaskIdsDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description IntelligentCustomerPushGatewayImpl
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("getTaskIdsResultGatewayImpl")
@Slf4j
public class GetTaskIdsResultGatewayImpl extends AbstractSinglePushGateway<String, PushInfoFilterDTO> {

    @Autowired
    IntelligentCustomerServiceClient intelligentCustomerServiceClient;

    @Resource
    CustomerInfoPushMainMapper customerInfoPushMainMapper;

    @Override
    public Result beforeCall(String dto) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(PushInfoFilterDTO dto, RetryRule retryRule) throws Exception {
        List<PushInfoListVO> list = customerInfoPushMainMapper.getPushInfoList(dto);
        List<String> failStatusIds =list.stream().filter(t->t.getmStatus().equals(5)).map(t->String.valueOf(t.getId())).collect(Collectors.toList());

        Result<List<PolicyResultByTaskIdsDTO>> result = intelligentCustomerServiceClient.getTaskIdsResult(dto.getmApiCode(), failStatusIds);
        if (ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        return new Result().setCode(ResultCode.FAIL.getValue());

    }



    @Override
    public Result<PushInfoFilterDTO> mappingPushData(String pushInData, PushMappingRule pushMappingRule) throws Exception {
        PushInfoFilterDTO pushTransferDataDTO = OrikaBeanMapperUtil.map(pushInData, String.class, PushInfoFilterDTO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushTransferDataDTO);
    }

    @Override
    public Result afterCall(String pushInData, PushInfoFilterDTO pushTransferDataDTO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
