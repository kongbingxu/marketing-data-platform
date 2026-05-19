package com.br.marketing.infrastructure.domain.pushexport.retry;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.infrastructure.db.mapper.MrpRetryOperateLogMapper;
import com.br.marketing.infrastructure.db.mapper.MrpRetryOperateMapper;
import com.br.marketing.infrastructure.db.po.MrpRetryOperateLogPO;
import com.br.marketing.infrastructure.db.po.MrpRetryOperatePO;
import com.br.marketing.infrastructure.service.redis.client.MarketingRedisClient;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class RetryDbProcessor {

    @Resource
    private MrpRetryOperateMapper mrpRetryOperateMapper;

    @Resource
    private MrpRetryOperateLogMapper mrpRetryOperateLogMapper;

    @Resource
    private MarketingRedisClient marketingRedisClient;

    private static final String TITLE="RetryDbProcessor-";

    public void processRetryOperate() {
        log.warn(TITLE+"start");
        LambdaQueryWrapper<MrpRetryOperatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MrpRetryOperatePO::getRetryStatus, "1")
                .orderByAsc(MrpRetryOperatePO::getCreateTime)
                .last("limit 1");
        MrpRetryOperatePO operatePO = mrpRetryOperateMapper.selectOne(wrapper);
        if (operatePO == null) {
            return;
        }
        Long minId = operatePO.getId();

        while (true) {
            LambdaQueryWrapper<MrpRetryOperatePO> listWrapper = new LambdaQueryWrapper<>();
            listWrapper.eq(MrpRetryOperatePO::getRetryStatus, "1")
                    .orderByAsc(MrpRetryOperatePO::getCreateTime)
                    .ge(MrpRetryOperatePO::getId, minId)
                    .last("limit 500");
            List<MrpRetryOperatePO> operatePOs = mrpRetryOperateMapper.selectList(listWrapper);

            if (operatePOs == null || operatePOs.size() < 1) {
                break;
            }

            minId = operatePOs.get(operatePOs.size() - 1).getId() + 1;
            for (MrpRetryOperatePO retryOperatePO : operatePOs) {
                MrpRetryOperatePO updateOperatePO = new MrpRetryOperatePO();
                updateOperatePO.setId(retryOperatePO.getId());
                Result result = new Result();
                if (Integer.valueOf(1).equals(retryOperatePO.getRetryType())) {
                    result = executeRetryMethod(retryOperatePO);
                }
                updateOperatePO.setRetryTotalAttempts(retryOperatePO.getRetryTotalAttempts() + 1);
                if (result.isSuccess()) {
                    updateOperatePO.setRetryStatus(2);
                } else {
                    if (updateOperatePO.getRetryTotalAttempts() >= retryOperatePO.getRetryMaxAttempts()) {
                        updateOperatePO.setRetryStatus(3);
                    }
                }
                mrpRetryOperateMapper.updateById(updateOperatePO);
            }
        }
        log.warn(TITLE+"end");
    }

    public Result executeRetryMethod(MrpRetryOperatePO operatePO) {
        log.warn(TITLE+"executeRetryMethod start");
        Result executeResult = new Result<>();

        String retryMethod = operatePO.getRetryMethod();
        String retryService = operatePO.getRetryService();
        String retryParam = operatePO.getRetryParams();

        MrpRetryOperateLogPO operateLogPO = new MrpRetryOperateLogPO();
        operateLogPO.setOperateId(operatePO.getId());
        try {
            Class<?> paramType = Class.forName(operatePO.getRetryParamsType());
            Object retryParamObject = JSON.parseObject(retryParam, paramType);
            Object bean = SpringContextUtil.getBean(Class.forName(retryService));
            if (bean == null) {
                throw new RuntimeException("找不到对应的bean");
            }
            Method method;
            Result invokeResult;
            method = bean.getClass().getMethod(retryMethod, paramType, RetryRule.class);

            RetryRule retryRule = new RetryRule();
            retryRule.setRetryNowAttempts(1);
            retryRule.setRetryDbAttempts(0);
            retryRule.setDelay(0L);
            retryRule.setDelayUnit("s");
            retryRule.setRulePrecede(true);
            invokeResult = (Result) method.invoke(bean, retryParamObject, retryRule);

            if (invokeResult.isSuccess()) {
                executeResult.setCode(ResultCode.SUCCESS.getValue());
                operateLogPO.setRetryStatus(1);
            } else {
                executeResult.setCode(ResultCode.FAIL.getValue());
                operateLogPO.setRetryStatus(2);
            }
            operateLogPO.setRetryResult(JSON.toJSONString(invokeResult));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            executeResult.setCode(ResultCode.FAIL.getValue());
            operateLogPO.setRetryStatus(2);
            operateLogPO.setRetryResult(e.getMessage());
        }
        mrpRetryOperateLogMapper.insert(operateLogPO);
        log.warn(TITLE+"executeRetryMethod end");
        return executeResult;
    }

    public void retryPersistToDb(String retryServiceName, String retryMethodName, Object[] retryParams, Integer retryDbAttempts) {
        MrpRetryOperatePO operatePO = new MrpRetryOperatePO();
        operatePO.setRetryType(1);
        operatePO.setRetryService(retryServiceName);
        operatePO.setRetryMethod(retryMethodName);
        for(Object param :retryParams){
            String type = param.getClass().getName();
            if(!RetryRule.class.getName().equals(type)){
                operatePO.setRetryParamsType(type);
                operatePO.setRetryParams(JSONObject.toJSONString(param));
            }
        }
        operatePO.setRetryTotalAttempts(0);
        operatePO.setRetryMaxAttempts(retryDbAttempts);
        operatePO.setRetryStatus(1);
        mrpRetryOperateMapper.insert(operatePO);
    }

    private String fullClassNameToServiceName(String fullClassName){
        if(StringUtils.isEmpty(fullClassName)){
            return "";
        }
        StringBuilder build = new StringBuilder();
        int i = fullClassName.lastIndexOf(".");
        if(i !=-1){
            build.append(fullClassName.substring(i+1));
        }else {
            build.append(fullClassName);
        }
        // 修改首字符为小写
        build.setCharAt(0, Character.toLowerCase(build.charAt(0)));
        return build.toString();
    }
}
