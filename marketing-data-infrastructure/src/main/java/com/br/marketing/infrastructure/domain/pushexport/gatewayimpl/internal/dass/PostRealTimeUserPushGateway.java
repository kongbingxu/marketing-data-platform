package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportDataDTO;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleReqDTO;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.*;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportAdapDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Description 单条用户数据实时推送
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("postRealTimeUserPushGateway")
@Slf4j
public class PostRealTimeUserPushGateway extends AbstractSinglePushGateway<DassSingleReqDTO, DassSingleImportAdapDTO> {

    @Resource
    private DassServiceClient dassServiceClient;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Override
    public Result beforeCall(DassSingleReqDTO dto) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = false, resultType = ResultType.SUCCESS, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    @Retryable(retryNowAttempts = "#retryRule.retryNowAttempts", retryDbAttempts = "3", delay = "2", delayUnit = "'s'")
    public Result push(DassSingleImportAdapDTO pushOutData, RetryRule retryRule) throws Exception {
        if (Boolean.TRUE.equals(mrpCommonConfig.getMockRealDassSingle())) {
            return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
        }
        Result result = dassServiceClient.postRealTimeUserData(pushOutData);
        if (ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            log.warn("调用人工实时推送用户名单成功 -- {}", JSON.toJSONString(result));
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        log.error("调用人工实时推送用户名单失败 -- {}", JSON.toJSONString(result));
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }

    @Override
    public Result<DassSingleImportAdapDTO> mappingPushData(DassSingleReqDTO realTimeUserDataDTO, PushMappingRule pushMappingRule) throws Exception {
        DassSingleImportAdapDTO dassSingleImportAdapDTO = new DassSingleImportAdapDTO();
        DassSingleImportDataDTO dassSingleImportDataDTO = new DassSingleImportDataDTO();
        BeanUtils.copyProperties(realTimeUserDataDTO, dassSingleImportDataDTO);
        dassSingleImportAdapDTO.setDassSingleImportDataDTO(dassSingleImportDataDTO);
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(dassSingleImportAdapDTO);
    }

    @Override
    public Result afterCall(DassSingleReqDTO pushInData, DassSingleImportAdapDTO uploadDataUrlDTO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }
}
