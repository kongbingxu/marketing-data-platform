package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.MQConstants;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.infrastructure.service.TableCreateServiceImpl;
import com.br.marketing.infrastructure.service.event.rabbitmq.IRabbitMqProducer;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.domain.pushexport.gateway.AbstractMqPushGateway;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description RobotAITransferPushGateway
 * @Author guangxiu.li
 * @CreateTime 2024-04-09
 */
@Service("batchMessageDelayGatewayImpl")
@Slf4j
public class BatchMessageDelayGatewayImpl extends AbstractMqPushGateway<MrpMqFact, PushContext> {

    @Resource
    private IRabbitMqProducer producer;

    @Resource
    private MarketingCommonConfig marketingCommonConfig;

    //消息过期时间 1h
    private static final String EXPIRE_TIME = "3600000";

    private static final String cidKey = "marketing:innerapi:transfer:cid:";


    @Resource
    private TableCreateServiceImpl tableCreateService;

    @Resource
    RedisClient redisChgService;


    @Override
    @MockResponse(enable = true, resultType = ResultType.FAIL, successJsonBody = "{\"code\":0}", failJsonBody = "{\"code\":500}")
    public Result push(List<MrpMqFact> mqFacts, PushExportConfig pushExportConfig, PushContext context) throws Exception {
        try {
            String expireTime = StringUtils.hasText(marketingCommonConfig.getMessageQueueExpireTime())
                    ?marketingCommonConfig.getMessageQueueExpireTime():EXPIRE_TIME;

            /**
             * eg:{"last": 0,"tcId": 772,"ids": [607772,607771,607770,607769,607768],"apiCode": "7410430"}
             */

            boolean b = mqFacts.get(0).getIncludeRules() != null && mqFacts.get(0).getIncludeRules().size() > 0;
            Set<String> set = new HashSet<>();
            if(b){
                set = mqFacts.get(0).getIncludeRules();
            }else{
                HashMap<String, List<String>> ppdCustomerType = marketingCommonConfig.getPpdCustomerType();
                // 拍拍贷处理规则
                if (ppdCustomerType.get("transform").contains(context.get("apiCode").toString())){
                    set.add("PPD_TransferData_ArtificialBatch");
                }else{
                    //宜信处理规则
                    set.add("YiXin_RealTimeData_ArtificialBatchRealTimeData");
                }
            }
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("apiCode",context.get("apiCode").toString());
            jsonObject.put("ids",mqFacts.stream().map(MrpMqFact::getSourceId).collect(Collectors.toSet()));
            jsonObject.put("tcId",getTcIdFromRedis(context.get("apiCode").toString()));

            MrpMqFact mqFact = new MrpMqFact();
            mqFact.setSourceId(Long.parseLong(context.get("transferInfoId").toString()));
            mqFact.setIsDelay(1);
            mqFact.setIncludeRules(set);
            mqFact.setMessage(jsonObject.toJSONString());
            mqFact.setSource(SceneTypeEnum.TRANSFER_DATA_SET_PUSH.getValue());
            String message = JSON.toJSONString(mqFact);
            producer.sendByExpiration(MQConstants.ROUTING_KEY_UNIVERSAL_TRANSFER_RECEIVE_DELAY,message,expireTime);
        } catch (NumberFormatException e) {
            log.error(e.getMessage());
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }


    public String getTcIdFromRedis(String apiCode) {
        // 1 获取分表后缀
        String key = cidKey.concat(apiCode);
        String tcId;
        try {
            tcId = redisChgService.get(key);
            if (org.apache.commons.lang3.StringUtils.isEmpty(tcId)) {
                tcId = tableCreateService.getTcId(apiCode);
                // 缓存一周
                redisChgService.setex(key, tcId, 7 * 24 * 3600);
            }
        } catch (Exception e) {
            tcId = tableCreateService.getTcId(apiCode);
            log.error("根据客户apiCode -- {} 查询tcId失败 --", apiCode, e);
        }
        return tcId;
    }


}


