package com.br.marketing.infrastructure.aspect;

import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.domain.pushexport.retry.RetryDbProcessor;
import com.br.marketing.infrastructure.domain.pushexport.retry.RetryFactory;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.github.rholder.retry.Retryer;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.annotation.Order;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.lang.reflect.Method;

@Aspect
@Order(-999) // 异常处理之内
@Component
@Slf4j
public class RetryAspect {

    @Resource
    private RetryFactory retryFactory;

    @Resource
    private RetryDbProcessor retryDbProcessor;

    private static final String TITLE="RetryAspect-";

    @Around("@annotation(com.br.marketing.common.annoation.Retryable)")
    public Result around(ProceedingJoinPoint jp) throws Throwable {
        log.warn(TITLE + "enter retry aspect");

        if (!(jp.getSignature() instanceof MethodSignature)) {
            return new Result().failure();
        }

        MethodSignature signature = (MethodSignature) jp.getSignature();
        Method method = signature.getMethod();
        Object[] args = jp.getArgs();

        RetryRule retryRule = parseRetryRule(method, jp);
        if(retryRule == null ){
            log.warn(TITLE + "parseRetryRule error");
            return new Result().failure();
        }

        // 立即重试次数，DB重试次数，均未配置
        if (retryRule.getRetryNowAttempts() <= 0) {
            return new Result().failure();
        }

        String retryServiceName = jp.getTarget().getClass().getName();
        String retryMethodName = method.getName();

        // 执行立即重试
        Retryer<Result> retryer = retryFactory.buildRetryer(retryRule.getRetryNowAttempts(),
                retryRule.getDelay(), retryRule.getFormatDelayUnit());
        Result callResult = null;
        try {
            callResult = retryer.call(() -> {
                try {
                    log.warn(TITLE + "立即重试，exec retryMethodName：{}", retryMethodName);
                    return (Result) jp.proceed();
                } catch (Throwable e) {
                    throw new Exception("");
                }
            });
        } catch (Exception e) {
            // 立即重试结束后未成功，且抛出异常
            log.warn(TITLE + "立即重试结束，method error, retryMethodName: {}", retryMethodName);
            if (retryRule.getRetryDbAttempts() <= 0) {
                return new Result().failure();
            }
            // 立即重试结束后未成功，且配置DB重试，重试信息持久化DB
            retryDbProcessor.retryPersistToDb(retryServiceName, retryMethodName, args, retryRule.getRetryDbAttempts());
            return new Result().failure();
        }

        // 立即重试成功
        if (callResult.isSuccess()) {
            return callResult;
        }

        // 立即重试结束后未成功，且未配置DB重试
        if (retryRule.getRetryDbAttempts() <= 0) {
            return callResult;
        }

        // 立即重试结束后未成功，且配置DB重试，重试信息持久化DB
        retryDbProcessor.retryPersistToDb(retryServiceName, retryMethodName, args, retryRule.getRetryDbAttempts());
        return callResult;
    }

    private SpelExpressionParser spelParser = new SpelExpressionParser();
    private DefaultParameterNameDiscoverer parameterNameDiscoverer= new DefaultParameterNameDiscoverer();

    public String parseAnnotationParam(String key, ProceedingJoinPoint jp) {
        Expression expression = spelParser.parseExpression(key);
        EvaluationContext context = new StandardEvaluationContext();
        MethodSignature methodSignature = (MethodSignature) jp.getSignature();
        Object[] args = jp.getArgs();
        String[] paramNames = parameterNameDiscoverer.getParameterNames(methodSignature.getMethod());
        for(int i = 0 ; i < args.length ; i++) {
            context.setVariable(paramNames[i], args[i]);
        }
        return expression.getValue(context).toString();
    }

    public RetryRule parseRetryable(Method method, ProceedingJoinPoint jp) {
        try {
            Retryable annotation = method.getDeclaredAnnotation(Retryable.class);
            Integer retryNowAttempts = Integer.parseInt(parseAnnotationParam(annotation.retryNowAttempts(), jp));
            Integer retryDbAttempts = Integer.parseInt(parseAnnotationParam(annotation.retryDbAttempts(), jp));
            Long delay = Long.parseLong(parseAnnotationParam(annotation.delay(), jp));
            String delayUnit = parseAnnotationParam(annotation.delayUnit(), jp);

            RetryRule retryRule = new RetryRule();
            retryRule.setRetryNowAttempts(retryNowAttempts);
            retryRule.setRetryDbAttempts(retryDbAttempts);
            retryRule.setDelay(delay);
            retryRule.setDelayUnit(delayUnit);
            return retryRule;
        }catch (Exception e) {
            return null;
        }
    }

    public RetryRule parseRetryRule(Method method, ProceedingJoinPoint jp) {
        RetryRule retryRule = null;
        Object[] args = jp.getArgs();
        if(args!=null && args.length>=2){
            Object arg = args[args.length - 1];
            if(arg instanceof RetryRule){
                RetryRule rule = (RetryRule) arg;
                if(rule.isRulePrecede()){
                    retryRule = (RetryRule) arg;
                }
            }
        }

        if(retryRule == null){
            retryRule = parseRetryable(method, jp);
        }
        return retryRule;
    }
}
