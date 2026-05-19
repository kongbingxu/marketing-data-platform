package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.external.didi;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.mapper.DidiCallRecordMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncMapper;
import com.br.marketing.infrastructure.db.po.DidiCallRecordPO;
import com.br.marketing.infrastructure.domain.pushexport.cilent.external.didi.DiDiClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.external.didi.DiDiReqVO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.input.DiDiReachBO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.input.DiDiReachRequestTO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.output.DiDiResponseTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @Description diDiSuccessPushGateway
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("diDiSuccessPushGateway")
@Slf4j
public class DiDiSuccessPushGatewayImpl extends AbstractSinglePushGateway<DidiCallRecordPO, DiDiReachBO> {

    @Resource
    private DiDiClient diDiPushClient;

    @Resource
    private DidiCallRecordMapper didiCallRecordMapper;

    @Resource
    private MarketingSyncMapper marketingSyncMapper;

    @Override
    public Result beforeCall(DidiCallRecordPO pushInData) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    public Result<DiDiReachBO> mappingPushData(DidiCallRecordPO pushInData, PushMappingRule pushMappingRule) throws Exception {
//        DiDiReqVO diDiReqVO = new DiDiReqVO();
//        diDiReqVO.setMediaName(pushInData.getMediaName());
//        diDiReqVO.setCustMobileMd5(pushInData.getCustNum());
        DiDiReqVO diDiReqVO = OrikaBeanMapperUtil.map(pushInData, DidiCallRecordPO.class, DiDiReqVO.class, pushMappingRule.getMappingList());
//        boolean isNotError;
//        Result<DiDiResponseTO> resResultResult;
        DiDiReachBO diDiReachBO = new DiDiReachBO();
        DiDiReachRequestTO diDiReachRequestTO = new DiDiReachRequestTO();
        diDiReachRequestTO.setScas(pushInData.getScas());
        diDiReachBO.setDiDiReachRequestTO(diDiReachRequestTO);
        diDiReachBO.setDiDiReqVO(diDiReqVO);
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(diDiReachBO);
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(DiDiReachBO diDiReachBO, RetryRule retryRule) throws Exception {
        Result<DiDiResponseTO> diDiResponseTOResult = diDiPushClient.pushReachSuccess(diDiReachBO);
        if(!ResultCode.SUCCESS.getValue().equals(diDiResponseTOResult.getCode())){
            throw new Exception("调用滴滴营销接口失败");
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    public Result afterCall(DidiCallRecordPO pushInData, DiDiReachBO pushOutData, Result pushResult) {
        LambdaUpdateWrapper<DidiCallRecordPO> wrapper = new LambdaUpdateWrapper<DidiCallRecordPO>()
                .eq(DidiCallRecordPO::getId, pushInData.getId());

        DidiCallRecordPO updateDidiCallRecord = new DidiCallRecordPO();
        updateDidiCallRecord.setId(pushInData.getId());
        updateDidiCallRecord.setStatus(3);
        updateDidiCallRecord.setUpdateTime(new Date());

        int update = didiCallRecordMapper.update(updateDidiCallRecord, wrapper);
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
