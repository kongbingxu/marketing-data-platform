package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.external.zhongbang;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.BlackDetailDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.BlackPhoneDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ReqBlackPhoneDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ReqBlackPhoneParentDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.ReqBlackPhoneVO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.robotai.RobotaiApiServiceClient;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description ZhongBangBlackListPushGatewayImpl
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("zhongBangBlackListPushGateway")
@Slf4j
public class ZhongBangBlackListPushGatewayImpl extends AbstractBatPushGateway<BlackDetailDTO, ReqBlackPhoneParentDTO> {

    @Resource
    private RobotaiApiServiceClient robotaiApiServiceClient;

    @Override
    public Result<ReqBlackPhoneParentDTO> mappingPushData(List<BlackDetailDTO> subPushInDataList, PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        BlackPhoneDTO<BlackDetailDTO> jsondata = new BlackPhoneDTO<>();
        jsondata.setMethod("blackData");
        jsondata.setData(subPushInDataList);
        ReqBlackPhoneDTO dto = new ReqBlackPhoneDTO();
        String apiCode = String.valueOf(pushContext.get("apiCode"));
        dto.setApiCode(apiCode);
        dto.setJsonData(JSON.toJSONString(jsondata));
        ReqBlackPhoneParentDTO parentDTO = new ReqBlackPhoneParentDTO();
        parentDTO.setDto(dto);
        parentDTO.setBlackDetailDTOList(subPushInDataList);
        parentDTO.setTransferInfoId(1L);
        parentDTO.setExtendInfo("");
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(parentDTO);
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(ReqBlackPhoneParentDTO parentDTO, RetryRule retryRule) throws Exception {
        ReqBlackPhoneVO reqBlackPhoneVO = robotaiApiServiceClient.pushBlack(parentDTO);
        if ("00".equals(reqBlackPhoneVO.getCode()) && CollectionUtils.isEmpty(reqBlackPhoneVO.getData())) {
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setDate(reqBlackPhoneVO.getCode());
    }

    @Override
    public Result afterPush(List<BlackDetailDTO> subPushInDataList, ReqBlackPhoneParentDTO parentDTO) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

}
