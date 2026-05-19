package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.robotai;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.Retryable;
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
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.robotai.RobotaiApiServiceClient;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description RobotAIBlackListPushGateway
 * @Author
 * @CreateTime 2024-04-09
 */
@Service("robotAIBlackListPushGateway")
@Slf4j
public class RobotAIBlackListPushGateway extends AbstractBatPushGateway<BlackDetailDTO, ReqBlackPhoneParentDTO> {

    @Resource
    private RobotaiApiServiceClient robotaiApiServiceClient;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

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
    @Retryable(retryNowAttempts = "#retryRule.retryNowAttempts", retryDbAttempts = "3", delay = "2", delayUnit = "'s'")
    public Result push(ReqBlackPhoneParentDTO parentDTO, RetryRule retryRule) throws Exception {
        if (Boolean.TRUE.equals(mrpCommonConfig.getMockRobotAiBlackListPush())) {
            return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
        }
        ReqBlackPhoneVO reqBlackPhoneVO = robotaiApiServiceClient.pushBlack(parentDTO);
        if ("00".equals(reqBlackPhoneVO.getCode())) {
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setDate(reqBlackPhoneVO.getCode());
    }

    @Override
    public Result afterPush(List<BlackDetailDTO> subPushInDataList, ReqBlackPhoneParentDTO parentDTO) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

}
