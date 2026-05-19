package com.br.marketing.infrastructure.aspect;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import com.br.marketing.common.annoation.MockResponse;
import com.br.marketing.common.annoation.ResultType;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.MockConfigServiceImpl;
import io.etcd.jetcd.shaded.javax.annotation.Resource;
import lombok.SneakyThrows;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

/**
 * 模拟响应处理
 *
 * @author Guo Zeqiang
 * @date 2024-05-25 16:30
 */
@Aspect
@Order(-1)
@Component
public class MockResponseAspect {

    @Resource
    private MockConfigServiceImpl mockConfigService;


//    @Pointcut("@target(com.br.marketing.common.annoation.MockResponse)")
//    private void mockRespObj() {
//    }

    @Pointcut("@annotation(com.br.marketing.common.annoation.MockResponse)")
    private void mockResp() {
    }


    @Around("mockResp()")
    public <T> Object around(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object target = proceedingJoinPoint.getTarget();
        Signature signature = proceedingJoinPoint.getSignature();
        MethodSignature methodSignature = (MethodSignature) signature;
        MockResponse mockResponse = methodSignature.getMethod().getAnnotation(MockResponse.class);
        if (mockResponse.enable()) {
            String body;
            switch (mockResponse.resultType()) {
                case FAIL:
                    body = mockResponse.failJsonBody();
                    illegalBodyCheck(body, ResultType.FAIL);
                    break;
                case RANDOM:
                    boolean bool = new SecureRandom().nextInt(2) == 0;
                    body = bool ? mockResponse.successJsonBody() : mockResponse.failJsonBody();
                    illegalBodyCheck(body, bool ? ResultType.SUCCESS : ResultType.FAIL);
                    if (JSON.isValid(body)) {
                        throw new IllegalArgumentException("模拟" + (bool ? "成功" : "失败") + "响应内容非法");
                    }
                    break;
                case SUCCESS:
                default:
                    body = mockResponse.successJsonBody();
                    illegalBodyCheck(body, ResultType.SUCCESS);
            }
            Object object;
            Class<?> returnType = methodSignature.getReturnType();
            Type genericReturnType = methodSignature.getMethod().getGenericReturnType();
            if (genericReturnType instanceof ParameterizedType) {
                // 返回值是泛型
                ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
                Type actualTypeArgument = parameterizedType.getActualTypeArguments()[0];
                // 已知泛型
                if (returnType.isAssignableFrom(Result.class)) {
                    TypeReference<Result<T>> tTypeReference = new TypeReference<Result<T>>(actualTypeArgument) {
                    };
                    return JSON.parseObject(body, tTypeReference);
                }
                // 只支持一层泛型
                ParameterizedTypeImpl type = new ParameterizedTypeImpl(new Type[]{actualTypeArgument}
                        , parameterizedType.getOwnerType(), parameterizedType.getRawType());
                object = JSON.parseObject(body, type);
            } else {
                object = JSON.parseObject(body, returnType);
            }
            disappearTime(mockResponse.maxTimeConsuming(), mockResponse.minTimeConsuming());
            return object;
        } else {
            return proceedingJoinPoint.proceed();
        }
    }

    /**
     * 2024-05-25 18:50
     * 非法body检查
     */
    private void illegalBodyCheck(String body, ResultType resultType) {
        if (!JSON.isValid(body)) {
            throw new IllegalArgumentException("模拟[" + resultType + "]响应内容非法,body:" + body);
        }
    }

    /**
     * 消失的时间（耗时）
     *
     * @param maxTimeConsuming 最大耗时 单位：毫秒
     * @param minTimeConsuming 最少耗时 单位：毫秒
     * @author Guo Zeqiang
     * @date 2023-08-09 22:13
     */
    @SneakyThrows
    public void disappearTime(int maxTimeConsuming, int minTimeConsuming) {
        if (minTimeConsuming < 0 || minTimeConsuming > maxTimeConsuming) {
            throw new IllegalArgumentException();
        }
        if (maxTimeConsuming == 0) {
            return;
        }
        SecureRandom secureRandom = new SecureRandom();
        int tt = (secureRandom.nextInt(maxTimeConsuming - minTimeConsuming) + minTimeConsuming);
        TimeUnit.MILLISECONDS.sleep(tt);
    }


}
