package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.intelligentcustomer;

import com.alibaba.fastjson.JSON;
import com.br.common.log.AlertLog;
import com.br.common.util.BrCipherMaker;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.enums.DistributeTypeEnum;
import com.br.marketing.common.enums.SoleFieldEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.extraction.model.entity.internal.intelligentcustomerservice.input.PolicyRetryByRuleSoleDTO;
import com.br.marketing.domain.pushexport.gateway.AbstractCommonPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DataJoinLogDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DistributeSourceTypeEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDetailByRuleDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDetailDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserTaskInfoDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.InterfaceDataCompareMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.intelligentcustomer.IntelligentCustomerServiceClient;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.google.common.base.Joiner;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description PushPolicyGateway
 * @Author
 * @CreateTime
 */

@Service("pushPolicyGateway")
@Slf4j
public class PushPolicyGateway extends AbstractCommonPushGateway<PushMarketingUserDetailByRuleDTO, PushMarketingUserDetailByRuleDTO> {

    @Resource
    private MarketingCommonConfig marketingCommonConfig;

    @Resource
    private IntelligentCustomerServiceClient intelligentCustomerServiceClient;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Override
    public Result beforePush(List<PushMarketingUserDetailByRuleDTO> pushInDataList, PushContext pushContext) throws Exception {
        return new Result().success();
    }

    @Override
    public Result<List<PushMarketingUserDetailByRuleDTO>> mappingPushData(List<PushMarketingUserDetailByRuleDTO> pushInDataList
            , PushMappingRule pushMappingRule) throws Exception {
        return new Result().success().setDate(pushInDataList);
    }

    @Override
    @Retryable(retryNowAttempts = "#retryRule.retryNowAttempts", retryDbAttempts = "3", delay = "2", delayUnit = "'s'")
    @MockResponse(enable = false, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(List<PushMarketingUserDetailByRuleDTO> policyByRuleList, RetryRule retryRule) throws Exception {
        Result result = new Result().failure();
        if (CollectionUtils.isEmpty(policyByRuleList)) {
            return result;
        }
        String pushApiCode = policyByRuleList.get(0).getPushApiCode();
        Map<String, List<PushMarketingUserDetailByRuleDTO>> batchMap = policyByRuleList.stream().collect(Collectors.
                groupingBy(PushMarketingUserDetailByRuleDTO::getBatchNumber));
        for (String batch : batchMap.keySet()) {
            List<PushMarketingUserDetailByRuleDTO> ruleLists = batchMap.get(batch);
            Map<String, List<PushMarketingUserDetailByRuleDTO>> strategyMap = ruleLists.stream().collect(Collectors.
                    groupingBy(PushMarketingUserDetailByRuleDTO::getStrategyCode));
            for (String strategy : strategyMap.keySet()) {
                //数据日志数组
                ArrayList<DataJoinLogDTO> logList = new ArrayList<>();
                List<PushMarketingUserDetailByRuleDTO> datas = strategyMap.get(strategy);
                ArrayList<PushMarketingUserDetailDTO> pushs = new ArrayList<>();
                List<Long> sourceIds = new ArrayList<>();
                for (PushMarketingUserDetailByRuleDTO t : datas) {
                    PushMarketingUserDetailDTO entity = new PushMarketingUserDetailDTO();
                    BeanUtils.copyProperties(t, entity);
                    pushs.add(entity);
                    sourceIds.add(t.getInitId());
                    // 把封装的日志插入到数组中
                    logList.add(dataJoinLogFix(entity, DistributeTypeEnum.POLICYDATA, pushApiCode, t.getCaseNumber(),
                            BrCipherMaker.getInstance().encode(t.getCell())
                            , Long.valueOf(t.getInitId()), DistributeSourceTypeEnum.TRANSFER, t.getStatus(), t.getExpireEndDate()));

                }
                PolicyRetryByRuleSoleDTO retryByRuleDTO = new PolicyRetryByRuleSoleDTO();
                retryByRuleDTO.setApiCode(pushApiCode);
                retryByRuleDTO.setBatchNumber(batch);
                retryByRuleDTO.setStrategyCode(strategy);
                retryByRuleDTO.setIds(sourceIds);
//                retryByRuleDTO.setInfoId(context.getMqFact().getSourceId());
                retryByRuleDTO.setInfoId(0L);
                retryByRuleDTO.setData(pushs);
                retryByRuleDTO.setDetailLogList(logList);
                //传参去重
                retryByRuleDTO.setIsSole(true);
                //去重字段维度,根据传入值赋值，默认为cell维度去重
                if (datas.get(0).getSoleField() != null) {
                    retryByRuleDTO.setSoleField(datas.get(0).getSoleField());
                } else {
                    retryByRuleDTO.setSoleField(SoleFieldEnum.CELL_SOLE.getValue());
                }
                //去重范围,根据传入值赋值，默认当天去重
                if (datas.get(0).getSoleType() != null) {
                    retryByRuleDTO.setSoleDay(datas.get(0).getSoleType());
                } else {
                    retryByRuleDTO.setSoleDay(1);
                }
                callPolicySoleData(retryByRuleDTO, 0);
            }
        }
        return result.success();
    }

    @Override
    public Result afterPush(List<PushMarketingUserDetailByRuleDTO> pushInData, List<PushMarketingUserDetailByRuleDTO> pushOutData, Result pushResult) {
        return new Result().success();
    }

    public DataJoinLogDTO dataJoinLogFix(Object data, DistributeTypeEnum distributeTypeEnum, String apiCode
            , String custNum, String cell, Long sourceId, DistributeSourceTypeEnum distributeSourceTypeEnum, String status, String extend) {
        DataJoinLogDTO dataJoinLogDTO = new DataJoinLogDTO();
        dataJoinLogDTO.setApiCode(apiCode);
        dataJoinLogDTO.setCustNum(custNum);
        dataJoinLogDTO.setCell(cell);
        dataJoinLogDTO.setDistributeDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        dataJoinLogDTO.setDistributeType(distributeTypeEnum.getValue());
        dataJoinLogDTO.setCreateTime(new Date());
        dataJoinLogDTO.setSourceId(sourceId);
        dataJoinLogDTO.setSourceType(distributeSourceTypeEnum.getValue());
        dataJoinLogDTO.setDataCode(data.hashCode());
        dataJoinLogDTO.setDataMd5(DigestUtils.md5DigestAsHex(data.toString().getBytes()));
        dataJoinLogDTO.setStatus(status);
        dataJoinLogDTO.setExtend(extend);
        return dataJoinLogDTO;
    }

    public Result callPolicySoleData(PolicyRetryByRuleSoleDTO soleDTO, Integer o) {
        Result result = new Result().failure();
        if (CollectionUtils.isEmpty(soleDTO.getData())) {
            return result;
        }
        List<Long> ids = soleDTO.getIds();
        PushMarketingUserTaskInfoDTO taskInfoDTO = new PushMarketingUserTaskInfoDTO();
        taskInfoDTO.setData(soleDTO.getData());
        taskInfoDTO.setAccessNumber(UUID.randomUUID().toString());
        taskInfoDTO.setMethod("caseAdd");
        taskInfoDTO.setBatchNumber(soleDTO.getBatchNumber());
        taskInfoDTO.setStrategyCode(soleDTO.getStrategyCode());

        PushMarketingUserDTO pushMarketingUserDTO = new PushMarketingUserDTO();
        if (StringUtils.isNotEmpty(marketingCommonConfig.getApiCodeMatch().get(soleDTO.getApiCode()))) {
            pushMarketingUserDTO.setApiCode(marketingCommonConfig.getApiCodeMatch().get(soleDTO.getApiCode()));
        } else {
            pushMarketingUserDTO.setApiCode(soleDTO.getApiCode());
        }
        pushMarketingUserDTO.setJsonData(taskInfoDTO);
        Result callResult = intelligentCustomerServiceClient.pushUser(pushMarketingUserDTO);
        if (callResult.isSuccess()) {
            if (ids != null && ids.size() > 0) {
                saveBizLog(Joiner.on(",").join(ids), InterfaceHandlerEnum.INIT_TO_POLICY_SOLE.getCode(), soleDTO.getInfoId());
            }
            return result.success();
        }
        log.warn(AlertLog.buildErrorMessage(AlarmSendCodeEnum.PUSHING_DECISIONERROR.getCode(),
                "调用推送决策接口失败" + JSON.toJSONString(callResult)));
        return result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
    }

    public void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }
}
