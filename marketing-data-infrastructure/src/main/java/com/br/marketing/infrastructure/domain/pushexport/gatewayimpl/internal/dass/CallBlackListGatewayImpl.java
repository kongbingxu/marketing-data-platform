package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.alibaba.fastjson.JSON;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.InterfaceDataCompareMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncUserMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.domain.extraction.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.PushBlackListResponse;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.black.BlackListDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.output.DassExportAdapterDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toSet;

/**
 * @Description 黑名单数据推送  批量最大1千条
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("callBlackListGateway")
@Slf4j
public class CallBlackListGatewayImpl extends AbstractBatPushGateway<BlackListDTO, DassExportAdapterDTO> {


    @Resource
    private DassServiceClient dassServiceClient;

    @Autowired
    RedisClient redisChgService;

    @Resource
    private MarketingSyncUserMapper marketingSyncUserMapper;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Override
    public Result<DassExportAdapterDTO> mappingPushData(List<BlackListDTO> subList,
                                                        PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        DassExportAdapterDTO dassExportAdapterDTO = new DassExportAdapterDTO(subList);
        dassExportAdapterDTO.setTransferInfoId(Long.parseLong(pushContext.get("transferInfoId").toString()));
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(dassExportAdapterDTO);
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(DassExportAdapterDTO dassExportAdapterDTO, RetryRule retryRule) throws Exception {
        List<BlackListDTO> list = dassExportAdapterDTO.getList();
        Result<PushBlackListResponse> pushBlackListResponseResult = dassServiceClient.postBlackList(list);
        // 调用接口成功
        if (ResultCode.SUCCESS.getValue().equals(pushBlackListResponseResult.getCode())) {
            // 1、保存业务调用日志，留存数据id到数据库
            Set<String> set = list.stream().map(BlackListDTO::getDataId).collect(Collectors.toSet());
            saveBizLog(String.join(",", set), InterfaceHandlerEnum.ARTIFICIAL_BLACK_LIST.getCode(), dassExportAdapterDTO.getTransferInfoId());

            //2、所有失效数据需要修改上传详情表数据库状态
            Map<String, Set<String>> collect = list.stream().collect(Collectors.groupingBy(BlackListDTO::getApiCode,
                    Collectors.mapping(BlackListDTO::getUid, toSet())));
            Set<Map.Entry<String, Set<String>>> entries = collect.entrySet();
            for (Map.Entry<String, Set<String>> entry : entries) {
                marketingSyncUserMapper.updateSyncUserCaseEffective(entry.getKey(), entry.getValue());
            }
            return pushBlackListResponseResult.setCode(ResultCode.SUCCESS.getValue());
        }
        log.error("调用人工黑名单失败 -- {}", JSON.toJSONString(pushBlackListResponseResult));
        return pushBlackListResponseResult.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }



    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }


    @Override
    public Result afterPush(List<BlackListDTO> subPushInDataList, DassExportAdapterDTO pushOutData) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

}
