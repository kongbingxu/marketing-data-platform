package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.robotai;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.TransferJsonDataDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.TransferRobotOutboundDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.TransferRobotDataVO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.TransferRobotOutboundVO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.robotai.RobotaiApiServiceClient;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description RobotAITransferPushGateway
 * @Author
 * @CreateTime 2024-04-09
 */
@Service("robotAITransferPushGateway")
@Slf4j
public class RobotAITransferPushGateway extends AbstractBatPushGateway<ConversionData, TransferRobotOutboundDTO> {

    @Resource
    private RobotaiApiServiceClient robotaiApiServiceClient;

    @Resource
    MrpCommonConfig mrpCommonConfig;

    @Override
    public Result<TransferRobotOutboundDTO> mappingPushData(List<ConversionData> subPushInDataList
            , PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        if (CollectionUtils.isEmpty(subPushInDataList)) {
            return new Result().failure();
        }

        TransferRobotOutboundDTO robotOutboundDTO = new TransferRobotOutboundDTO();
        robotOutboundDTO.setApiCode((String) pushContext.get(ContextItemConstants.API_CODE));
        robotOutboundDTO.setJsonData(new TransferJsonDataDTO(subPushInDataList, "0"));
        // robotOutboundDTO.setTransferInfoId(entity.getTransferInfoId());
        robotOutboundDTO.setTransferInfoId(0L);
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(robotOutboundDTO);
    }

    @Override
    @Retryable(retryNowAttempts = "#retryRule.retryNowAttempts", retryDbAttempts = "3", delay = "2", delayUnit = "'s'")
//    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(TransferRobotOutboundDTO dto, RetryRule retryRule) throws Exception {
        if (Boolean.TRUE.equals(mrpCommonConfig.getMockRobotAiTransfer())) {
            return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
        }
        TransferRobotOutboundVO<TransferRobotDataVO> transferRobotOutboundVO = robotaiApiServiceClient.pushRobotai(dto);

        //重复请求900031，认为成功
        if ((!"9999".equals(transferRobotOutboundVO.getCode()) && getAllSuccessful(transferRobotOutboundVO)) ||
                "900031".equals(transferRobotOutboundVO.getCode())) {
            List<ConversionData> conversionData = dto.getJsonData().getConversionData();
            Set<String> set = conversionData.stream().map(ConversionData::getDataId).collect(Collectors.toSet());
            // saveBizLog(String.join(",", set), InterfaceHandlerEnum.CUSTOMER_TRANSFER.getCode(), dto.getTransferInfoId());
            log.warn("调用客服接口成功, {}", JSON.toJSONString(transferRobotOutboundVO));
            return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(transferRobotOutboundVO);
        }
        log.error("调用客服接口失败, {}", JSON.toJSONString(transferRobotOutboundVO));
        //调用客户转化接口失败，记录数据入库，定时任务重试
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setDate(transferRobotOutboundVO);
    }

    @Override
    public Result afterPush(List<ConversionData> subPushInDataList, TransferRobotOutboundDTO parentDTO) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    private static Boolean getAllSuccessful(TransferRobotOutboundVO<TransferRobotDataVO> transferRobotOutboundVO) {
        // 当unsuccessfulData数组中有值时，需要重试
        Boolean allSuccessful = Boolean.FALSE;
        if (null != transferRobotOutboundVO.getData() && CollectionUtils.isEmpty(transferRobotOutboundVO.getData().getUnsuccessfulData())) {
            allSuccessful = Boolean.TRUE;
        }
        return allSuccessful;
    }

}
