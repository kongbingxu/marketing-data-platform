package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.dass;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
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
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DataJoinLogDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DistributeSourceTypeEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportAdapDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportAdapSoleDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportDataDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.RealTimeUserDataSoleDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.bo.DataCompare;
import com.br.marketing.infrastructure.db.mapper.InterfaceDataCompareMapper;
import com.br.marketing.infrastructure.db.mapper.PhoneSaleExtendInfoMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.dass.DassServiceClient;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Description 单条用户数据实时推送
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("callRealTimeUserDataPushGateway")
@Slf4j
public class CallRealTimeUserDataPushGateway extends AbstractSinglePushGateway<RealTimeUserDataSoleDTO, DassSingleImportAdapDTO> {

    @Resource
    private DassServiceClient dassServiceClient;

    @Resource
    private InterfaceDataCompareMapper dataCompareMapper;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private PhoneSaleExtendInfoMapper phoneSaleExtendInfoMapper;

    @Override
    public Result beforeCall(RealTimeUserDataSoleDTO realTimeUserDataDTO) {
        PhoneSaleExtendInfo phoneSaleExtendInfo = realTimeUserDataDTO.getPhoneSaleExtendInfo();
        DassSingleImportAdapSoleDTO dassImportAdapDTO = realTimeUserDataDTO.getDassSingleImportAdapDTO();
        // TODO
        // dassImportAdapDTO.setTransferInfoId(context.getTransferInfoId());
        //dassImportAdapDTO.setTransferInfoId(0L);
        // 组装去重内容
//        makeDistribute(dassImportAdapDTO, phoneSaleExtendInfo, realTimeUserDataDTO, context.getApiCode());
        makeDistribute(dassImportAdapDTO, phoneSaleExtendInfo, realTimeUserDataDTO, "");
        List<DassSingleImportDataDTO> data = dassImportAdapDTO.getData();
        if (CollectionUtils.isEmpty(data)) {
            Result<JSONObject> result = new Result<>();
            result.setCode(ResultCode.SUCCESS.getValue());
            result.setMessage("去重后，数据为空");
            return result;
        }
        //插入b_phone_sale_extend_info
        if (phoneSaleExtendInfo != null) {
            try {
                phoneSaleExtendInfo.setCreateTime(new Date());
                phoneSaleExtendInfoMapper.insertSelective(phoneSaleExtendInfo);
                dassImportAdapDTO.setExtendInfo(phoneSaleExtendInfo.getId().toString());
            } catch (Exception e) {
                log.warn(AlertLog.buildErrorMessage(AlarmSendCodeEnum.PUSHING_DAASERROR.getCode(), e.getMessage()), e);
            }
        }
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
    public Result<DassSingleImportAdapDTO> mappingPushData(RealTimeUserDataSoleDTO realTimeUserDataDTO, PushMappingRule pushMappingRule) throws Exception {
        DassSingleImportAdapDTO dassSingleImportAdapDTO = new DassSingleImportAdapDTO();
        DassSingleImportAdapSoleDTO dassImportAdapDTO = realTimeUserDataDTO.getDassSingleImportAdapDTO();
        dassSingleImportAdapDTO.setDassSingleImportDataDTO(dassImportAdapDTO.getDassSingleImportDataDTO());
        dassSingleImportAdapDTO.setExtendInfo(dassImportAdapDTO.getExtendInfo());
        dassSingleImportAdapDTO.setTransferInfoId(dassImportAdapDTO.getTransferInfoId());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(dassSingleImportAdapDTO);
    }

    @Override
    public Result afterCall(RealTimeUserDataSoleDTO realTimeUserDataDTO, DassSingleImportAdapDTO uploadDataUrlDTO, Result pushResult) {
        DassSingleImportAdapSoleDTO dassImportAdapDTO = realTimeUserDataDTO.getDassSingleImportAdapDTO();
        PhoneSaleExtendInfo info = new PhoneSaleExtendInfo();
        info.setId(Long.valueOf(dassImportAdapDTO.getExtendInfo()));
        info.setUpdateTime(new Date());
        info.setPushDxTime(new Date());
        if (ResultCode.SUCCESS.getValue().equals(pushResult.getCode())) {
            saveBizLog(dassImportAdapDTO.getExtendInfo(), dassImportAdapDTO.getInterfaceHandlerEnum() == null
                            ? InterfaceHandlerEnum.ARTIFICIAL_REAL_TIME_USERDATA_SOLE.getCode()
                            : dassImportAdapDTO.getInterfaceHandlerEnum().getCode(),
                    dassImportAdapDTO.getTransferInfoId());
            info.setPStatus(2);
            phoneSaleExtendInfoMapper.updateByPrimaryKeySelective(info);
            return pushResult;
        }
        info.setPStatus(3);
        phoneSaleExtendInfoMapper.updateByPrimaryKeySelective(info);
        log.warn(AlertLog.buildErrorMessage(AlarmSendCodeEnum.PUSHING_DAASERROR.getCode()
                , "调用人工实时推送用户名单失败 -- " + JSON.toJSONString(pushResult)));
        pushResult.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
        return pushResult;
    }

    void saveBizLog(String data, Integer handlerEnum, Long infoId) {
        DataCompare dataCompare = new DataCompare(data, handlerEnum, infoId);
        dataCompareMapper.insertSelective(dataCompare);
    }

    private void makeDistribute(DassSingleImportAdapSoleDTO dassImportAdapDTO
            , PhoneSaleExtendInfo phoneSaleExtendInfo
            , RealTimeUserDataSoleDTO realTimeUserDataDTO, String apiCode) {
        DassSingleImportDataDTO dassSingleImportDataDTO = dassImportAdapDTO.getDassSingleImportDataDTO();
        if (realTimeUserDataDTO.getSoleField() == null) {
            // 默认手机号+状态去重
            dassImportAdapDTO.setSoleField(SoleFieldEnum.CELL_STATUS_SOLE.getValue());
        } else {
            dassImportAdapDTO.setSoleField(realTimeUserDataDTO.getSoleField());
        }
        //去重范围,根据传入值赋值，默认当天去重
        if (realTimeUserDataDTO.getSoleType() == null) {
            dassImportAdapDTO.setSoleDay(1);
        } else {
            dassImportAdapDTO.setSoleDay(realTimeUserDataDTO.getSoleType());
        }
        List<DataJoinLogDTO> logDTOList = new ArrayList<>();
        logDTOList.add(dataJoinLogFix(
                dassSingleImportDataDTO
                , DistributeTypeEnum.DAAS_REAL_TIME_USER_ONE
                , apiCode
                , dassSingleImportDataDTO.getUid()
                , BrCipherMaker.getInstance().encode(dassSingleImportDataDTO.getPhone())
                , phoneSaleExtendInfo == null ? null : phoneSaleExtendInfo.getSourceId()
                , realTimeUserDataDTO.getDistributeSourceTypeEnum() == null
                        ? DistributeSourceTypeEnum.TRANSFER : realTimeUserDataDTO.getDistributeSourceTypeEnum()
                , phoneSaleExtendInfo == null ? null : phoneSaleExtendInfo.getStatus()
                , dassSingleImportDataDTO.getExtend()));
        // 去重功能记录
        dassImportAdapDTO.setDetailLogList(logDTOList);
        dassImportAdapDTO.setIsSole(true);
        List<DassSingleImportDataDTO> list = new ArrayList<>();
        list.add(dassSingleImportDataDTO);
        dassImportAdapDTO.setData(list);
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
}
