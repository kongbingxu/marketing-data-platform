package com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.intelligentcustomer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.net.ThirdApiResultTransfer;
import com.br.marketing.infrastructure.db.mapper.InterfaceLogMapper;
import com.br.marketing.infrastructure.net.ApiCaller;
import com.br.marketing.infrastructure.net.ApiCallerUtil;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.output.PolicyResultByTaskIdsDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

@Service
public class IntelligentCustomerServiceClient {

    private static final Logger logger = LoggerFactory.getLogger(IntelligentCustomerServiceClient.class);

    @Value("${api.intelligentCustomerService.pushUserUrl:00}")
    private String pushUrl;

    @Value("${api.customerService.apiCode:0}")
    private String customerServiceApiCode;


    @Resource
    RestTemplate restTemplate;

    @Resource
    InterfaceLogMapper interfaceLogMapper;

    @Qualifier("interfaceLogDbpool")
    @Autowired
    ThreadPoolExecutor interfaceLogDbpool;


    // @PrometheusTimeMethod(buckets = {0.02d, 0.05d, 0.2d, 0.5d, 1d}, methodType = MethodType.REMOTE)
    public Result pushUser(PushMarketingUserDTO dto) {
        Result result = new Result();
        dto.setPlatApiCode(customerServiceApiCode);
        try {
            ThirdApiResultTransfer transfer = new ApiCallerUtil(restTemplate, interfaceLogMapper, interfaceLogDbpool)
                    .setUrl(pushUrl).setContentType(MediaType.APPLICATION_FORM_URLENCODED).setRequestParam(dto).setEncode(Boolean.TRUE).postTransferStr();
            JSONObject jsonObject = JSON.parseObject(transfer.getResult());
            if (transfer.getHttpCode() != 200) {
                result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
                return result;
            }
            if ("00".equals(jsonObject.getString("code"))
                    || "900031".equals(jsonObject.getString("code"))) {
                result.setCode(ResultCode.SUCCESS.getValue());
                try {
                    //监控
//                    PushMarketingUserTaskInfoDTO taskInfoDTO = (PushMarketingUserTaskInfoDTO) dto.getJsonData();
//                    BrCounter.count(PrometheusMonitorUtils.COUNT_POLICY_API_METRIC_NAME, dto.getApiCode(), "policy-api",
//                            taskInfoDTO.getData().size());
                } catch (Exception ex) {
                    logger.error("推送决策接口统计异常" + ex.getMessage(), ex);
                }
            } else {
                result.setCode(ResultCode.FAIL.getValue()).setMessage(jsonObject.getString("message"));
            }
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setMessage(ex.getMessage());
        }
        return result;
    }

    public Result<String> getUserStatus(PushMarketingUserDTO dto) {
        dto.setPlatApiCode(customerServiceApiCode);
        Result<String> result = new Result();
        try {
            ThirdApiResultTransfer transfer = new ApiCaller().setUrl(pushUrl)
                    .setContentType(MediaType.MULTIPART_FORM_DATA)
                    .setRequestParam(dto).postTransferStr();
            if (transfer.getHttpCode() != 200) {
                result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setMessage(transfer.getResult());
            } else {
                JSONObject jsonObject = JSON.parseObject(transfer.getResult());
                result.setCode(ResultCode.SUCCESS.getValue()).setDate(jsonObject.getString("code"));
                result.setMessage(jsonObject.getString("data"));
            }
        } catch (Exception ex) {
            result.setCode(ResultCode.FAIL.getValue()).setMessage(ex.getMessage());
        }
        return result;
    }


    public Result<List<PolicyResultByTaskIdsDTO>> getTaskIdsResult(String apiCode, List<String> taskIds) {
        PushMarketingUserDTO dto = new PushMarketingUserDTO();
        JSONObject jsonData = new JSONObject();
        jsonData.put("method", "uploadVerification");
        JSONObject taskIdJsons = new JSONObject();
        taskIdJsons.put("taskIds", taskIds);
        jsonData.put("data", taskIdJsons);
        dto.setJsonData(jsonData);
        dto.setApiCode(apiCode);
        dto.setPlatApiCode(customerServiceApiCode);
        Result<List<PolicyResultByTaskIdsDTO>> result = new Result();
        try {
            ThirdApiResultTransfer transfer = new ApiCaller(restTemplate).setUrl(pushUrl)
                    .setContentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .setEncode(Boolean.TRUE)
                    .setRequestParam(dto).postTransferStr();
            JSONObject jsonObject = JSON.parseObject(transfer.getResult());
            if (transfer.getHttpCode() != 200) {
                result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue()).setMessage(transfer.getResult());
                return result;
            }
            if ("00".equals(jsonObject.getString("code"))) {
                result.setCode(ResultCode.SUCCESS.getValue()).setDate(JSONObject.parseArray(jsonObject.getJSONArray("data").toJSONString(),
                        PolicyResultByTaskIdsDTO.class));
            } else {
                result.setCode(ResultCode.FAIL.getValue()).setMessage(jsonObject.getString("message"));
            }

        } catch (Exception ex) {
            result.setCode(ResultCode.FAIL.getValue()).setMessage(ex.getMessage());
        }
        return result;
    }


}
