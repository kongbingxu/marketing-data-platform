package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.*;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.*;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description 用户数据实时推送
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("dassTransferGatewayImpl")
@Slf4j
public class DassTransferGatewayImpl extends AbstractBatPushGateway<DassAssembleTransferDataDTO, DassTransferDataAdapDTO> {


    @Autowired
    RedisClient redisChgService;

    @Resource
    private DassServiceClient dassServiceClient;

    @Resource
    InterfaceDataCompareMapper dataCompareMapper;

    @Resource
    private PhoneSaleTransferInfoMapper phoneSaleTransferInfoMapper;

    @Override
    public Result<DassTransferDataAdapDTO> mappingPushData(List<DassAssembleTransferDataDTO> subList, PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        DassTransferDataAdapDTO dassTransferDataAdapDTO = new DassTransferDataAdapDTO();
        List<DassTransferDataDTO> dataDTOS = subList.stream()
                .map(DassAssembleTransferDataDTO::getDassTransferDataDTO).collect(Collectors.toList());
        dassTransferDataAdapDTO.setDassTransferDataDTOList(dataDTOS);
        List<PhoneSaleTransferInfo> phoneSaleTransferInfoList = subList.stream()
                .map(DassAssembleTransferDataDTO::getPhoneSaleTransferInfo)
                .filter(phoneSaleTransferInfo -> !ObjectUtils.isEmpty(phoneSaleTransferInfo))
                .collect(Collectors.toList());
        if (phoneSaleTransferInfoList.size() > 0) {
            phoneSaleTransferInfoMapper.insertBatch(phoneSaleTransferInfoList);
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(dassTransferDataAdapDTO);
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(DassTransferDataAdapDTO dassTransferDataAdapDTO, RetryRule retryRule) throws Exception {
        Result result = dassServiceClient.postTransferData(dassTransferDataAdapDTO);
        if (ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            Set<String> set = dassTransferDataAdapDTO.getDassTransferDataDTOList().stream().map(DassTransferDataDTO::getId).map(String::valueOf).collect(Collectors.toSet());
            saveBizLog(String.join(",", set), InterfaceHandlerEnum.ARTIFICIAL_TRANSFER.getCode(),
                    dassTransferDataAdapDTO.getTransferInfoId());
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        log.error("调用电销转化接口失败 -- {}", JSON.toJSONString(result));
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }

    @Override
    public Result afterPush(List<DassAssembleTransferDataDTO> subPushInDataList, DassTransferDataAdapDTO pushOutData) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }

}
