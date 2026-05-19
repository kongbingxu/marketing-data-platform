package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.marketing;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.net.ThirdApiResultTransfer;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.marketing.MarketingApiServiceClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.internal.marketingapi.input.UploadDataDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Description marketingPushUploadGateway
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("marketingPushUploadGateway")
@Slf4j
public class MarketingPushUploadGatewayImpl extends AbstractSinglePushGateway<String, UploadDataDTO> {

    @Resource
    private MarketingApiServiceClient marketingApiServiceClient;

    @Override
    public Result beforeCall(String dto) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(UploadDataDTO dto, RetryRule retryRule) throws Exception {
        try{
            ThirdApiResultTransfer res = marketingApiServiceClient.pushUpload(dto);
            if (Integer.valueOf(200).equals(res.getHttpCode())) {
                JSONObject jsonObject = JSON.parseObject(res.getResult());
                String code = jsonObject.getString("code");
                if (!"00".equals(code)) {
                    return new Result().setCode(ResultCode.FAIL.getValue());
                }
                return new Result().setCode(ResultCode.SUCCESS.getValue());
            }else{
                return new Result<>().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
            }
        }catch (Exception ex){
            log.error("调用营销上传接口报错："+ex.getMessage(),ex);
            return new Result<>().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
        }
    }

    @Override
    public Result<UploadDataDTO> mappingPushData(String pushInData, PushMappingRule pushMappingRule) throws Exception {
        UploadDataDTO uploadDataDTO = OrikaBeanMapperUtil.map(pushInData, String.class, UploadDataDTO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(uploadDataDTO);
    }

    @Override
    public Result afterCall(String pushInData, UploadDataDTO uploadDataDTO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
