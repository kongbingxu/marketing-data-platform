package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.robotai;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.common.util.BrCipherMaker;
import com.br.common.util.DateUtils;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncInfoMapper;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.robotai.RobotaiApiServiceClient;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.pushexport.gateway.AbstractBatPushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.TransferJsonDataDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.TransferRobotOutboundDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.TransferRobotOutboundVO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.TransferSyncUserToRobotAiVO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.UnsuccessfulData;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description marketingPushUploadGateway
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("unsuccessfulDataPushRobotaiGatewayImpl")
@Slf4j
public class UnsuccessfulDataPushRobotaiGatewayImpl extends AbstractBatPushGateway<MarketingTransferUserEntity, TransferRobotOutboundDTO> {

    @Resource
    private RobotaiApiServiceClient robotaiApiServiceClient;

    @Resource
    MarketingSyncInfoMapper marketingSyncInfoMapper;

    final static String hasTransfer = "1";

    final static String noHasTransfer = "0";

    @Override
    public Result<TransferRobotOutboundDTO> mappingPushData(List<MarketingTransferUserEntity> subPushInDataList,
                                                            PushContext pushContext, PushMappingRule pushMappingRule) throws Exception {
        TransferRobotOutboundDTO robotOutboundDTO = new TransferRobotOutboundDTO();
        String apiCode = pushContext.get("apiCode").toString();
        String requestId = pushContext.get("requestId").toString();
        Set<String> set = subPushInDataList.stream().map(MarketingTransferUserEntity::getCustNum).collect(Collectors.toSet());
        List<MarketingSyncUserEntity> preUserByTask = marketingSyncInfoMapper.getPreUserByInCust(apiCode, set);
        // TODO 编译有问题，待更新
        Map<String, MarketingSyncUserEntity> map = new HashMap<>();
//        Map<String, MarketingSyncUserEntity> map = preUserByTask.stream().collect(Collectors.toMap(
//                MarketingSyncUserEntity::getCustNum, syncUser -> syncUser
//                , (v1, v2) -> StringUtils.isNotBlank(v2.getCell()) && !ObjectUtils.isEmpty(v2.getCreateTime())
//                        && v2.getCreateTime().isAfter(v1.getCreateTime()) ? v2 : v1));
        Assert.notNull(preUserByTask, "'MarketingSyncUser'不可为null");
        List<ConversionData> conversionDataArray = new ArrayList<>();
        subPushInDataList.forEach(transfer -> {
            ConversionData conversionData = new ConversionData();
            conversionData.setDataId(transfer.getId().toString());
            conversionData.setCid(transfer.getCid());
            conversionData.setCaseNum(transfer.getCustNum());
            conversionData.setGroupType(transfer.getUserType());
            conversionData.setInversionStatus(hasTransfer.equals(transfer.getIfTransform())
                    ? "0"
                    : (noHasTransfer.equals(transfer.getIfTransform()) ? "1" : transfer.getIfTransform()));
            conversionData.setPartnerProcessDate(DateUtils.format(transfer.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
            if (map.containsKey(transfer.getCustNum())) {
                MarketingSyncUserEntity marketingSyncUser = map.get(transfer.getCustNum());
                conversionData.setPhone(BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
                conversionData.setTaskId(marketingSyncUser.getCusBatch());
            } else {
                conversionData.setPhone("");
                conversionData.setTaskId("");
            }
            TransferSyncUserToRobotAiVO vo = new TransferSyncUserToRobotAiVO();
            BeanUtils.copyProperties(transfer, vo);
            conversionData.setInversionInfo(JSON.toJSONString(vo));
            conversionDataArray.add(conversionData);
        });
        robotOutboundDTO.setApiCode(apiCode);
        robotOutboundDTO.setTransferInfoId(Long.parseLong(requestId));
        robotOutboundDTO.setJsonData(new TransferJsonDataDTO(conversionDataArray));
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(robotOutboundDTO);
    }

    @Override
    @Retryable(retryNowAttempts = "#retryRule.retryNowAttempts", retryDbAttempts = "3", delay = "2", delayUnit = "'s'")
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(TransferRobotOutboundDTO dto, RetryRule retryRule) throws Exception {
        TransferRobotOutboundVO<UnsuccessfulData> outboundVO = null;
        try {
            outboundVO = robotaiApiServiceClient.pushRobotai(dto, dto.getTransferInfoId().toString());
            if (outboundVO.getCode().equals("00")) {
                Object o = (outboundVO.getData());
                JSONObject object = JSON.parseObject(o.toString());
                Object unsuccessfulData = object.get("unsuccessfulData");
                JSONArray array = JSON.parseArray(unsuccessfulData.toString());
                if (array.size() < 1) {
                    outboundVO.setAccessNumber("-1");
                }
                return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(outboundVO);
            } else if (outboundVO.getCode().equals("9999")) {
                outboundVO.setCode("");
                outboundVO.setAccessNumber("");
                outboundVO.setData(new UnsuccessfulData());
                return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(outboundVO);
            } else {
                if (outboundVO.getAccessNumber() == null) {
                    outboundVO.setAccessNumber("");
                }
                if (outboundVO.getData() == null) {
                    outboundVO.setData(new UnsuccessfulData());
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        log.error("调用客服接口失败 - {}", JSON.toJSONString(outboundVO));
        //调用客户转化接口失败，记录数据入库，定时任务重试
        return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setDate(outboundVO);
    }

    @Override
    public Result afterPush(List<MarketingTransferUserEntity> subPushInDataList, TransferRobotOutboundDTO parentDTO) throws Exception {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
