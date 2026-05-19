package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.intelligentcustomer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.db.mapper.CustomerInfoPushLogMapper;
import com.br.marketing.infrastructure.db.mapper.CustomerInfoPushMainMapper;
import com.br.marketing.infrastructure.db.po.CustomerInfoPushMainPO;
import com.br.marketing.infrastructure.domain.pushexport.cilent.Internal.intelligentcustomer.IntelligentCustomerServiceClient;
import com.br.marketing.domain.pushexport.gateway.AbstractSinglePushGateway;
import com.br.marketing.domain.pushexport.model.entity.CustomerInfoPushLog;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.PushRuleStatusEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDTO;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description IntelligentCustomerPushGatewayImpl
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */

@Service("getUserStatusGatewayImpl")
@Slf4j
public class GetUserStatusGatewayImpl extends AbstractSinglePushGateway<String, CustomerInfoPushMainPO> {

    @Autowired
    IntelligentCustomerServiceClient intelligentCustomerServiceClient;

    @Resource
    CustomerInfoPushLogMapper customerInfoPushLogMapper;

    @Resource
    CustomerInfoPushMainMapper customerInfoPushMainMapper;

    @Override
    public Result beforeCall(String dto) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(CustomerInfoPushMainPO customerInfoPushMain, RetryRule retryRule) throws Exception {
        Long mId = customerInfoPushMain.getId();
        Boolean isContinue = Boolean.FALSE;

        ArrayList<String> realStatus = new ArrayList<>();
        // 数据库字段默认值
        realStatus.add("1");
        // 900013-数据正在导入
        realStatus.add("900013");
        List<CustomerInfoPushLog> customerInfoPushLogs = customerInfoPushLogMapper.getPushLog(mId, realStatus);
        for (CustomerInfoPushLog t : customerInfoPushLogs) {
            PushMarketingUserDTO pushMarketingUserDTO = new PushMarketingUserDTO();
            pushMarketingUserDTO.setApiCode(customerInfoPushMain.getmApiCode());
            pushMarketingUserDTO.setPlatApiCode("");
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("method", "uploadResult");
            jsonObject.put("accessNumber", t.getBatch());
            pushMarketingUserDTO.setJsonData(jsonObject);
            Result<String> userStatus = intelligentCustomerServiceClient.getUserStatus(pushMarketingUserDTO);
            if (ResultCode.SUCCESS.getValue().equals(userStatus.getCode())) {
                CustomerInfoPushLog updateLog = new CustomerInfoPushLog();
                updateLog.setId(t.getId());
                updateLog.setRealStauts(userStatus.getData());
                if ("900013".equals(userStatus.getData())) {
                    isContinue = Boolean.TRUE;
                } else if ("900016".equals(userStatus.getData())) {
                    if (StringUtils.isNotBlank(userStatus.getMessage())) {
                        updateLog.setErrorContent(userStatus.getMessage());
                        JSONObject error = JSONObject.parseObject(userStatus.getMessage());
                        if (error != null && error.keySet() != null) {
                            updateLog.setFailNum(error.keySet().size());
                        }
                    }
                } else if("900006".equals(userStatus.getData())){
                    if (StringUtils.isNotBlank(userStatus.getMessage())) {
                        updateLog.setErrorContent(userStatus.getMessage());
                        JSONObject error = JSONObject.parseObject(userStatus.getMessage());
                        if (error != null && error.keySet() != null) {
                            updateLog.setFailNum(error.keySet().size());
                        }
                    }
                    log.error("推送决策后，查询决策结果出错，原始参数:{}--查询参数:{}",JSON.toJSONString(t),pushMarketingUserDTO);
                }
                if (StringUtils.isNotBlank(userStatus.getMessage())) {
                    updateLog.setErrorContent(userStatus.getMessage());
                }
                customerInfoPushLogMapper.updateByPrimaryKeySelective(updateLog);
            } else {
                isContinue = Boolean.TRUE;
            }
        }
        if (!isContinue) {
            List<CustomerInfoPushLog> pushLog = customerInfoPushLogMapper.getPushLog(mId, null);
            long count = pushLog.stream().filter(t -> !"00".equals(t.getRealStauts())).count();
            CustomerInfoPushMainPO updateMain = new CustomerInfoPushMainPO();
            updateMain.setId(mId);
            updateMain.setmStatus(count > 0 ? PushRuleStatusEnum.CONFIRMED_FAIL.getValue() : PushRuleStatusEnum.CONFIRMED_SUCCESS.getValue());
            customerInfoPushMainMapper.updateByPrimaryKeySelective(updateMain);
        }
        return new Result<Boolean>().setCode(ResultCode.SUCCESS.getValue()).setDate(isContinue);
    }



    @Override
    public Result<CustomerInfoPushMainPO> mappingPushData(String pushInData, PushMappingRule pushMappingRule) throws Exception {
        CustomerInfoPushMainPO pushTransferDataDTO = OrikaBeanMapperUtil.map(pushInData, String.class, CustomerInfoPushMainPO.class, pushMappingRule.getMappingList());
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushTransferDataDTO);
    }

    @Override
    public Result afterCall(String pushInData, CustomerInfoPushMainPO pushTransferDataDTO, Result pushResult) {
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }
}
