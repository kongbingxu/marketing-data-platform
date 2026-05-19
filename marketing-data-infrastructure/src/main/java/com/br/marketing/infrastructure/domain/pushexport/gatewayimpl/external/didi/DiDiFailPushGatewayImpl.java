package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.external.didi;

import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.mapper.DidiDataMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncMapper;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.external.didi.DiDiReqVO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.DidiData;
import com.br.marketing.domain.pushexport.model.entity.external.didi.output.DiDiFailUserVO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.infrastructure.domain.pushexport.cilent.external.didi.DiDiClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Description diDiPushFailGateway
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("diDiFailPushGateway")
@Slf4j
public class DiDiFailPushGatewayImpl extends AbstractSinglePushGateway<DidiData, DiDiReqVO> {

    @Resource
    private DiDiClient diDiClient;

    @Resource
    private DidiDataMapper didiDataMapper;

    @Resource
    private MarketingSyncMapper marketingSyncMapper;

    @Override
    public Result beforeCall(DidiData didiData) {
        DidiData updateEntity = new DidiData();
        updateEntity.setId(didiData.getId());
        updateEntity.setStatus(5);
//        int diSize = didiDataMapper.updateByPrimaryKeySelective(updateEntity);
//        if(diSize<=0){
//            log.warn(String.format("未更新到流量准入数据 didiDataId：%d",didiData.getId()));
//        }
//        Integer syncSize = marketingSyncUserMapper.updateStatus(didiData.getApiCode(), didiData.getCell(), didiData.getPushDate());
//        if(syncSize<=0){
//            log.warn(String.format("未更新到上传数据 apiCode:%s,custNum:%s,appletDate:%s",didiData.getApiCode(),didiData.getCell(),didiData.getPushDate()));
//        }
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(DiDiReqVO diDiReqVO, RetryRule retryRule) throws Exception {
//        DiDiReqVO diDiReqVO = new DiDiReqVO();
//        diDiReqVO.setCustMobileMd5(didiData.getCell());
//        diDiReqVO.setMediaName(didiData.getMediaName());
        Result<DiDiFailUserVO> diDiFailUserVOResult = diDiClient.call(diDiReqVO);
        if(!ResultCode.SUCCESS.getValue().equals(diDiFailUserVOResult.getCode())){
            throw new Exception("调用滴滴营销失败接口失败");
        }
        return null;
    }

    @Override
    public Result<DiDiReqVO> mappingPushData(DidiData pushInData, PushMappingRule pushMappingRule) throws Exception {
        DiDiReqVO diDiReqVO = OrikaBeanMapperUtil.map(pushInData, DidiData.class, DiDiReqVO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(diDiReqVO);
    }

    @Override
    public Result afterCall(DidiData didiData, DiDiReqVO diDiReqVO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
