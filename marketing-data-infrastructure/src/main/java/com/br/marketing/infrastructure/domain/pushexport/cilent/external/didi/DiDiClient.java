package com.br.marketing.infrastructure.domain.pushexport.cilent.external.didi;

import com.alibaba.fastjson.JSON;
import com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.MockConfigServiceImpl;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.pushexport.model.entity.external.didi.DiDiReqVO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.input.DiDiReachBO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.input.DiDiReachRequestTO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.output.DiDiFailUserVO;
import com.br.marketing.domain.pushexport.model.entity.external.didi.output.DiDiResponseTO;
import com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.HttpProxyClient;
import com.br.marketing.common.util.MD5Util;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description diDiPushClient
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("diDiClient")
@Slf4j
public class DiDiClient {

    @Value("${api.didi.smsUrl:https://admarketing-manhattan.xiaojukeji.com/crow/collision/bairong}")
    String smsUrl;
    @Value("${api.didi.reachUrl:https://admarketing-manhattan.xiaojukeji.com/crow/user/success/bairong}")
    String reachUrl;
    @Value("${api.didi.jmassSUrl:https://admarketing-manhattan.xiaojukeji.com/model/sample/bairong}")
    String jmassSUrl;
    @Value("${api.didi.failedUrl:https://admarketing-manhattan.xiaojukeji.com/crow/faileduser/mediaName}")
    String failUserUrl;

    @Value("${api.didi.token:DK&SgWl!fZ%WVSXe}")
    String token;

    @Value("${api.didi.scas:0001}")
    String scas;

    @Value("${api.didi.channelId:3140738836439875}")
    String channelId;

    @Value("#{${api.didi.channelIdMap:{bairong:'3140738836439875',bairongA:'3140738898634899'}}}")
    private Map<String, String> channelIdMap;

    @Value("${api.didi.isProxy:false}")
    Boolean isProxy;

    @Autowired
    MarketingCommonConfig marketingCommonConfig;

    @Autowired
    MockConfigServiceImpl mockConfigService;

    @Autowired
    HttpProxyClient httpProxyClient;

    public static final String PUSH_SMS_TRAFFIC_ACCESS = "pushSmsTrafficAccess";
    public static final String PUSH_REACH_SUCCESS = "pushReachSuccess";
    public static final String PUSH_JMASS = "pushJMASS";
    public static final String PUSH_FAIL = "pushFail";

    public Result call(DiDiReqVO smsReqVO) {
        try {
            // 获取是否记录日志
            HashMap<String, List<Boolean>> isLog = getIsLog();
            List<Boolean> islogs = isLog.get(PUSH_FAIL);

            // 构建请求参数
            HashMap<String,String> reqMap = new HashMap<>();
            reqMap.put("sign",smsReqVO.getCustMobileMd5());
            String timestamp = String.valueOf(System.currentTimeMillis());
            reqMap.put("timestamp",timestamp);
            reqMap.put("signature",getSignature(smsReqVO.getCustMobileMd5(), timestamp));

            HashMap<String, String> resMap = new HashMap<>();
            // 获取挡板开关
            if (marketingCommonConfig.getDidiMockSwitch().get(PUSH_FAIL)) {
                resMap.put("content", "{\"errorCode\":10000,\"errorMessage\":\"成功\",\"data\":{\"result\":true}}");
                resMap.put("httpcode", "200");
                mockConfigService.disappearTime(100, 50);
            } else {
                String failUrl = failUserUrl;
                if (marketingCommonConfig.getDidiMediaNm() != null && StringUtils.isNotBlank(marketingCommonConfig.getDidiMediaNm().get(PUSH_FAIL))) {
                    failUrl = failUrl.replace("mediaName", marketingCommonConfig.getDidiMediaNm().get(PUSH_FAIL));
                }
                // 发送请求
                resMap = httpProxyClient.sendByCodeWithLog(reqMap, failUrl, isProxy,
                        MediaType.APPLICATION_JSON_UTF8_VALUE,
                        JSON.toJSONString(smsReqVO), islogs.get(0), islogs.get(1));
            }

            // 1.httpcode不为200，需要重试
            if (!"200".equals(resMap.get("httpcode")) || StringUtils.isBlank(resMap.get("content"))) {
                if (!islogs.get(1)) {
                    log.error("调用滴滴营销失败接口异常-请求参数:{};返回:{}", JSON.toJSONString(smsReqVO), JSON.toJSONString(resMap));
                }
                return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
            }

            // 解析返回结果
            DiDiFailUserVO failReq = JSON.parseObject(resMap.get("content"), DiDiFailUserVO.class);

            // 2.errorCode=20000，需要重试
            if ("20000".equals(failReq.getErrorCode())) {
                if (!islogs.get(1)) {
                    log.error("调用滴滴营销失败接口异常-请求参数:{};返回:{}", JSON.toJSONString(smsReqVO), JSON.toJSONString(resMap));
                }
                return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
            }

            if(new Integer(10000).equals(failReq.getErrorCode())){
                return new Result().setCode(ResultCode.SUCCESS.getValue());
            }else{
                return new Result().setCode(ResultCode.FAIL.getValue()).setDate(failReq);
            }
        } catch (Exception e) {
            // 4.异常，需要重试
            log.error("调用滴滴营销失败接口异常" + e.getMessage(), e);
            return new Result().setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
        }
    }

    /**
     * 获取签名串
     * MD5(sign + timestamp + token) 32位小写
     *
     * @param sign      手机号的md5值
     * @param timestamp 时间戳
     * @return 签名串
     */
    private String getSignature(String sign, String timestamp) {
        StringBuilder sb = new StringBuilder();
        sb.append(sign).append(timestamp).append(token);
        return MD5Util.encode(String.valueOf(sb));
    }

    /**
     * {"pushSmsTrafficAccess":[false,true],"pushReachSuccess":[false,true],"pushJMASS":[false,true]}
     *
     * @return
     */
    private HashMap<String, List<Boolean>> getIsLog() {
        HashMap<String, List<Boolean>> res = new HashMap<>();
        HashMap<String, List<Boolean>> apiLogMark = marketingCommonConfig.getApiLogMark();
        if(apiLogMark!=null){
            res.putAll(apiLogMark);
        }
        if (apiLogMark == null || !apiLogMark.containsKey(PUSH_SMS_TRAFFIC_ACCESS)) {
            ArrayList<Boolean> mark = new ArrayList<>();
            mark.add(false);
            mark.add(true);
            res.put(PUSH_SMS_TRAFFIC_ACCESS, mark);
        }
        if (apiLogMark == null || !apiLogMark.containsKey(PUSH_REACH_SUCCESS)) {
            ArrayList<Boolean> mark = new ArrayList<>();
            mark.add(false);
            mark.add(true);
            res.put(PUSH_REACH_SUCCESS, mark);
        }
        if (apiLogMark == null || !apiLogMark.containsKey(PUSH_JMASS)) {
            ArrayList<Boolean> mark = new ArrayList<>();
            mark.add(false);
            mark.add(true);
            res.put(PUSH_JMASS, mark);
        }
        return res;
    }

    /**
     * 触达成功接口
     *
     * @return
     */
    public Result<DiDiResponseTO> pushReachSuccess(DiDiReachBO diDiReachBO) {
        Result<DiDiResponseTO> result = new Result<>();
        try {
            // 获取是否记录日志
            HashMap<String, List<Boolean>> isLog = getIsLog();
            List<Boolean> islogs = isLog.get(PUSH_REACH_SUCCESS);
            DiDiReqVO reqVO = diDiReachBO.getDiDiReqVO();
            // 构建请求参数
            DiDiReachRequestTO reachRequest = diDiReachBO.getDiDiReachRequestTO();
            reachRequest.setSign(reqVO.getCustMobileMd5());
            String timestamp = String.valueOf(System.currentTimeMillis());
            reachRequest.setTimestamp(timestamp);
            String signature = getSignature(reqVO.getCustMobileMd5(), timestamp);
            reachRequest.setSignature(signature);
            reachRequest.setChannelId(channelIdMap.getOrDefault(reqVO.getMediaName(), channelIdMap.get("bairongA")));
            HashMap<String, String> resMap = new HashMap<>();
            String httpcode = "200";
            String codeKey = "httpcode";
            String contentKey = "content";
            // 获取挡板开关
//            if (marketingCommonConfig.getDidiMockSwitch().get(PUSH_REACH_SUCCESS)) {
            if (marketingCommonConfig.getDidiMockSwitch().get(PUSH_REACH_SUCCESS)) {
                resMap.put(contentKey, "{\"errorCode\":10000,\"errorMessage\":\"成功\",\"data\":\"\"}");
                resMap.put(codeKey, httpcode);
                mockConfigService.disappearTime(80, 30);
            } else {
                String url = reachUrl.replace("bairong", reqVO.getMediaName());
                // 发送请求
                resMap = httpProxyClient.sendByCodeWithLog(reachRequest, url, isProxy,
                        MediaType.APPLICATION_JSON_UTF8_VALUE,
                        JSON.toJSONString(reqVO), islogs.get(0), islogs.get(1));
            }

            // 1.httpcode不为200，需要重试
            if (!httpcode.equals(resMap.get(codeKey)) || StringUtils.isBlank(resMap.get(contentKey))) {
                if (!islogs.get(1)) {
                    log.error("调用滴滴触达成功接口异常-请求参数:{};返回:{}", JSON.toJSONString(reqVO), JSON.toJSONString(resMap));
                }
                result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
                return result;
            }
            // 解析返回结果
            DiDiResponseTO smsResponseTO = JSON.parseObject(resMap.get(contentKey), DiDiResponseTO.class);
            // 2.errorCode=20000，需要重试
            if ("20000".equals(smsResponseTO.getErrorCode())) {
                if (!islogs.get(1)) {
                    log.error("调用滴滴触达成功接口异常-请求参数:{};返回:{}", JSON.toJSONString(reqVO)
                            , JSON.toJSONString(resMap));
                }
                result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
                return result;
            }

            // 3.返回成功，无需重试
            result.setCode(ResultCode.SUCCESS.getValue());
            result.setDate(smsResponseTO);
            return result;
        } catch (Exception e) {
            // 4.异常，需要重试
            log.error("调用滴滴触达成功接口异常" + e.getMessage(), e);
            result.setCode(ResultCode.INTERNAL_SERVER_ERROR.getValue());
            return result;
        }
    }
}
