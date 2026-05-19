package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.*;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.DassImportAdapDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.DassImportDataDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.BatchRealTimeUserDataDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description 批量用户数据实时推送
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("callRealTimeBatchGateway")
@Slf4j
public class CallRealTimeBatchGatewayImpl extends AbstractBatPushGateway<BatchRealTimeUserDataDTO, DassImportAdapDTO> {


    @Resource
    private DassServiceClient dassServiceClient;

    @Autowired
    RedisClient redisChgService;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Resource
    private PhoneSaleExtendInfoMapper phoneSaleExtendInfoMapper;

    @Override
    public Result<DassImportAdapDTO> mappingPushData(List<BatchRealTimeUserDataDTO> subList,
                                                     PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        DassImportAdapDTO dassImportAdapDTO = new DassImportAdapDTO();
        dassImportAdapDTO.setTransferInfoId(null);

        List<DassImportDataDTO> dataDTOS = subList.stream().map(batchData -> batchData.getDassImportDataDTO()).collect(Collectors.toList());
        List<PhoneSaleExtendInfo> phoneSaleExtendInfos = subList.stream().map(batchData -> batchData.getPhoneSaleExtendInfo())
                .filter(item -> StringUtils.isNotEmpty(item)).collect(Collectors.toList());
        dassImportAdapDTO.setList(dataDTOS);
        dassImportAdapDTO.setPhoneSaleExtendInfos(phoneSaleExtendInfos);
        if (!CollectionUtils.isEmpty(phoneSaleExtendInfos)) {
            phoneSaleExtendInfoMapper.saveBatch(dassImportAdapDTO.getPhoneSaleExtendInfos());
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(dassImportAdapDTO);
    }


    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(DassImportAdapDTO dassImportAdapDTO, RetryRule retryRule) throws Exception {
        Result result = dassServiceClient.postHermesUserData(dassImportAdapDTO);
        if (ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            Set<String> set = dassImportAdapDTO.getList().stream().map(DassImportDataDTO::getId).map(String::valueOf).collect(Collectors.toSet());
            saveBizLog(String.join(",", set), InterfaceHandlerEnum.ARTIFICIAL_BATCH_REALTIME_DATA.getCode(),
                    dassImportAdapDTO.getTransferInfoId());
            phoneSaleExtendInfoMapper.updateBatch(set);
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        log.error("调用批量人工实时转电销失败 -- {}", JSON.toJSONString(result));
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }

    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }



    @Override
    public Result afterPush(List<BatchRealTimeUserDataDTO> subPushInDataList, DassImportAdapDTO pushOutData) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
