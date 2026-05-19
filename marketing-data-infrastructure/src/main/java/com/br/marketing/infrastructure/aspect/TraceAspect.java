package com.br.marketing.infrastructure.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.lang.reflect.Method;

@Aspect
@Order(-999) // 异常处理之内
@Component
@Slf4j
public class TraceAspect {

    private static final String TITLE="【TraceAspect】";

//    @Pointcut("execution(public * com.br.marketing.app.rule.flow.dynamic.CommonDynamicQueryFlow.doRoamFlow(..))")
//    public void pointcutMethods() {
//
//    }

    @Before("@annotation(com.br.marketing.common.annoation.Tracing)")
    public void before(JoinPoint joinPoint) {
        log.warn(TITLE + "enter retry aspect");
        // 在这里编写切面逻辑
    }

    @Around("@annotation(com.br.marketing.common.annoation.Tracing)")
    public boolean around(ProceedingJoinPoint jp) throws Throwable {
        log.warn(TITLE + "enter retry aspect");

        if (!(jp.getSignature() instanceof MethodSignature)) {
            return false;
        }

        MethodSignature signature = (MethodSignature) jp.getSignature();
        Method method = signature.getMethod();
        Object[] args = jp.getArgs();

        String retryServiceName = jp.getTarget().getClass().getName();
        String retryMethodName = method.getName();
        jp.proceed();

        log.warn(TITLE + retryServiceName + "," + retryMethodName);
        return true;
    }

    @PostConstruct
    public void init() {
        log.warn(TITLE+"aopCodeSand Bean is initialized.");
    }

}
