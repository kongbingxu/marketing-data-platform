package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.InterfaceDataCompareMapper;
import com.br.marketing.infrastructure.db.mapper.PhoneSaleExtendInfoMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.IbuReqDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description ibu人工定制接口(批量)
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("pushDassBatchIburGatewayImpl")
@Slf4j
public class PushDassBatchIburGatewayImpl extends AbstractBatPushGateway<IbuReqDTO, List<IbuReqDTO.Datum>> {

    @Autowired
    RedisClient redisChgService;

    @Resource
    private DassServiceClient dassServiceClient;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Resource
    private PhoneSaleExtendInfoMapper phoneSaleExtendInfoMapper;


    @Override
    public Result<List<IbuReqDTO.Datum>> mappingPushData(List<IbuReqDTO> subPushInDataList, PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(new ArrayList<>(subPushInDataList));
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(List<IbuReqDTO.Datum> datumList, RetryRule retryRule) throws Exception {
        //重试方法 这里反序列化过来是JsonObject
        if (!(datumList.get(0) instanceof IbuReqDTO.Datum)) {
            ArrayList<IbuReqDTO.Datum> list = new ArrayList<>();
            for (int i = 0; i < datumList.size(); i++) {
                if (datumList.get(i) != null) {
                    list.add(JSON.parseObject(JSON.toJSONString(datumList.get(i)), IbuReqDTO.Datum.class));
                }
            }
            datumList = list;
        }
        Result result = dassServiceClient.pushIbuArtificial(datumList);
        if (ResultCode.SUCCESS.getValue().equals(result.getCode())) {
            Set<String> set = datumList.stream().map(IbuReqDTO.Datum::getId).map(String::valueOf).collect(Collectors.toSet());
            saveBizLog(String.join(",", set), InterfaceHandlerEnum.ARTIFICIAL_IBU_BATCH_DATA.getCode(),
                    null);
            phoneSaleExtendInfoMapper.updateBatch(set);
            return new Result().setCode(ResultCode.SUCCESS.getValue());
        }
        log.error("调用人工IBU批量接口失败 -- {}", JSON.toJSONString(result));
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }

    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }

    @Override
    public Result afterPush(List<IbuReqDTO> subPushInDataList, List<IbuReqDTO.Datum> pushOutData) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
