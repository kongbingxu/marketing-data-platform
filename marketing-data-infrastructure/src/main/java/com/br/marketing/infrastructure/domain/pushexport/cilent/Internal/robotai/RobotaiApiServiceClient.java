package com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.robotai;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.br.marketing.common.util.net.ThirdApiResultTransfer;
import com.br.marketing.infrastructure.db.mapper.InterfaceLogMapper;
import com.br.marketing.infrastructure.net.ApiCaller;
import com.br.marketing.infrastructure.net.ApiCallerUtil;
import com.br.marketing.infrastructure.service.AlarmApiClient;
import com.br.marketing.infrastructure.service.InterfaceLog;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.*;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.*;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ThreadPoolExecutor;

@Service
@Slf4j
public class RobotaiApiServiceClient {

    @Value("${api.robotAiApiService.robotOutboundUrl:00}")
    private String robotOutboundUrl;

    @Value("${api.customerService.apiCode:0}")
    private String customerServiceApiCode;

    @Autowired
    RestTemplate restTemplate;

    @Qualifier("logDbpool")
    @Autowired
    public ThreadPoolExecutor logDbpool;

    @Autowired
    InterfaceLogMapper interfaceLogMapper;

    @Autowired
    AlarmApiClient alarmApiClient;

    public TransferRobotOutboundVO<UnsuccessfulData> pushRobotai(TransferRobotOutboundDTO dto,String requestId){
        dto.getJsonData().setPlatApiCode(customerServiceApiCode);
        try{
            ThirdApiResultTransfer transfer = new ApiCallerUtil(restTemplate,interfaceLogMapper,logDbpool).setUrl(robotOutboundUrl)
                    .setContentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .setRequestParam(dto).postTransferStr();
            if(!Integer.valueOf(200).equals(transfer.getHttpCode())){
                throw new RuntimeException("客服中心：".concat(String.valueOf(transfer.getHttpCode())));
            }
            TransferRobotOutboundVO<UnsuccessfulData> result = JSON.parseObject(transfer.getResult()
                    ,new TypeReference<TransferRobotOutboundVO>(){}.getType());
            try {
                //调用数量监控
//                BrCounter.count(PrometheusMonitorUtils.COUNT_ROBOTAI_TRANSFER_METRIC_NAME, dto.getApiCode(), "transferData-api",
//                        dto.getJsonData().getConversionData().size());
            } catch (Exception ex) {
                log.error("推送客服转化接口统计异常" + ex.getMessage(), ex);
            }
            return result;
        }catch (Exception ex){
            log.warn(ex.getMessage(), ex);
            TransferRobotOutboundVO<UnsuccessfulData> result = new TransferRobotOutboundVO();
            result.setCode("9999");
            result.setMessage(ex.getMessage());
            return result;
        }
    }

//    @PrometheusTimeMethod(buckets = {0.02d, 0.05d, 0.2d, 0.5d, 1d}, methodType = MethodType.REMOTE)
    public TransferRobotOutboundVO<TransferRobotDataVO> pushRobotai(TransferRobotOutboundDTO dto){
        dto.getJsonData().setPlatApiCode(customerServiceApiCode);
        try{
            ThirdApiResultTransfer transfer = new ApiCallerUtil(restTemplate,interfaceLogMapper,logDbpool)
                    .setUrl(robotOutboundUrl).setEncode(Boolean.TRUE)
                    .setContentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .setRequestParam(dto).postTransferStr();
            if(!Integer.valueOf(200).equals(transfer.getHttpCode())){
                throw new RuntimeException("客服中心：".concat(String.valueOf(transfer.getHttpCode())));
            }
            try {
                //调用数量监控
//                BrCounter.count(PrometheusMonitorUtils.COUNT_ROBOTAI_TRANSFER_METRIC_NAME, dto.getApiCode(), "transferData-api",
//                        dto.getJsonData().getConversionData().size());
            } catch (Exception ex) {
                log.error("推送客服转化接口统计异常" + ex.getMessage(), ex);
            }
            TransferRobotOutboundVO<TransferRobotDataVO> result = JSON.parseObject(transfer.getResult()
                    ,new TypeReference<TransferRobotOutboundVO<TransferRobotDataVO>>(){}.getType());
            return result;
        }catch (Exception ex){
            log.warn(ex.getMessage(), ex);
            TransferRobotOutboundVO<TransferRobotDataVO> result = new TransferRobotOutboundVO();
            result.setCode("9999");
            result.setMessage(ex.getMessage());
            return result;
        }
    }

//    @PrometheusTimeMethod(buckets = {0.02d, 0.05d, 0.2d, 0.5d, 1d}, methodType = MethodType.REMOTE)
    public ReqBlackPhoneVO pushBlack(ReqBlackPhoneParentDTO parentDTO){
        ReqBlackPhoneDTO dto = parentDTO.getDto();
        InterfaceLog interfaceLog = new InterfaceLog();
        interfaceLog.setExtendInfo(null);
        interfaceLog.setRequestId(UUID.randomUUID().toString());
        interfaceLog.setUrl(robotOutboundUrl);
        interfaceLog.setCreateTime(new Date());
        interfaceLog.setRequestParam(JSON.toJSONString(dto));
        interfaceLog.setExtendInfo(parentDTO.getExtendInfo());
        Long start = System.currentTimeMillis();
        try{
            ThirdApiResultTransfer transfer = new ApiCaller(restTemplate).setUrl(robotOutboundUrl)
                    .setContentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .setRequestParam(dto).postTransferStr();
            Long end = System.currentTimeMillis();
            interfaceLog.setResult(JSON.toJSONString(transfer));
            interfaceLog.setHttpCode(transfer.getHttpCode());
            interfaceLog.setExpire(String.valueOf(end - start));
            if(!Integer.valueOf(200).equals(transfer.getHttpCode())){
                throw new RuntimeException("推送黑名单：".concat(String.valueOf(transfer.getHttpCode())));
            }
            ReqBlackPhoneVO result = JSON.parseObject(transfer.getResult()
                    ,new TypeReference<ReqBlackPhoneVO>(){}.getType());
            logDbpool.submit(() -> {
                try {
                    interfaceLogMapper.insertSelective(interfaceLog);
                } catch (Exception ex) {
                    log.error(String.format("调用转化接口插入接口日志报错:%s", ex.getMessage()), ex);
                }
            });
            try {
                //调用数量监控
//                BrCounter.count(PrometheusMonitorUtils.COUNT_ROBOTAI_BLACK_METRIC_NAME, dto.getApiCode(), "blackData-api",
//                        parentDTO.getBlackDetailDTOList().size());
            } catch (Exception ex) {
                log.error("推送客服黑名单接口统计异常" + ex.getMessage(), ex);
            }
            return result;
        }catch (Exception ex){
            log.error(ex.getMessage(), ex);
            interfaceLog.setResult(ex.getMessage().length()>450? ex.getMessage().substring(0,450) : ex.getMessage());
            Long end = System.currentTimeMillis();
            interfaceLog.setExpire(String.valueOf(end - start));
            logDbpool.submit(() -> {
                try {
                    interfaceLogMapper.insertSelective(interfaceLog);
                } catch (Exception e) {
                    log.error(String.format("调用转化接口插入接口日志报错:%s", e.getMessage()), e);
                }
            });
            ReqBlackPhoneVO result = new ReqBlackPhoneVO();
            result.setCode("9999");
            result.setMessage(ex.getMessage());
            return result;
        }

    }


}
