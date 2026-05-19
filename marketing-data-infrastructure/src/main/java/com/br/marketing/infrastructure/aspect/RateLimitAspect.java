package com.br.marketing.infrastructure.aspect;

import com.br.marketing.common.annoation.RateLimiter;
import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.push.RateLimiterConfig;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.br.marketing.infrastructure.domain.pushexport.retry.RetryDbProcessor;
import com.br.marketing.infrastructure.domain.pushexport.retry.RetryFactory;
import com.github.rholder.retry.Retryer;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.redisson.api.RRateLimiter;
import org.redisson.api.RateIntervalUnit;
import org.redisson.api.RateType;
import org.redisson.api.RedissonClient;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.annotation.Order;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

@Aspect
@Order(-999) // 异常处理之内
@Component
@Slf4j
public class RateLimitAspect {

    @Resource(name = "redissonRW")
    private RedissonClient redissonClient;

    private static final String TITLE="RateLimitAspect-";

    @Around("@annotation(com.br.marketing.common.annoation.RateLimiter)")
    public Result around(ProceedingJoinPoint jp) {
        Result result = new Result().failure();
        log.warn(TITLE + "enter rateLimit aspect");

        if (!(jp.getSignature() instanceof MethodSignature)) {
            return result;
        }

        MethodSignature signature = (MethodSignature) jp.getSignature();
        Method method = signature.getMethod();

        RateLimiterConfig rateLimiterConfig = parseRateLimiter(method, jp);
        if(rateLimiterConfig == null ){
            log.warn(TITLE + "rateLimiterConfig error");
            return result;
        }
        String name = rateLimiterConfig.getName();
        String mode = rateLimiterConfig.getMode();
        RateType rateType;
        switch (mode){
            case "1":
                rateType = RateType.OVERALL;
                break;
            case "2":
                rateType = RateType.PER_CLIENT;
                break;
            default:
                rateType = null;
        }
        Long rateLong = Long.parseLong(rateLimiterConfig.getRate());
        Long rateInterval = Long.parseLong(rateLimiterConfig.getRateInterval());
        String unitStr = rateLimiterConfig.getRateIntervalUnit();
        RateIntervalUnit rateIntervalUnit;
        switch (unitStr){
            case "s":
                rateIntervalUnit = RateIntervalUnit.SECONDS;
                break;
            case "m":
                rateIntervalUnit = RateIntervalUnit.MINUTES;
                break;
            case "h":
                rateIntervalUnit = RateIntervalUnit.HOURS;
                break;
            default:
                rateIntervalUnit = null;
        }
        RRateLimiter rRateLimiter = redissonClient.getRateLimiter(name);
        rRateLimiter.setRate(rateType, rateLong, rateInterval, rateIntervalUnit);

        Long acquireRateLong = Long.parseLong(rateLimiterConfig.getAcquireRate());
        Long acquireWaitIntervalLong = Long.parseLong(rateLimiterConfig.getAcquireWaitInterval());
        String acquireWaitIntervalUnitStr = rateLimiterConfig.getAcquireWaitIntervalUnit();

        TimeUnit acquireWaitIntervalUnit;
        switch (acquireWaitIntervalUnitStr){
            case "s":
                acquireWaitIntervalUnit = TimeUnit.SECONDS;
                break;
            case "m":
                acquireWaitIntervalUnit = TimeUnit.MINUTES;
                break;
            case "h":
                acquireWaitIntervalUnit = TimeUnit.HOURS;
                break;
            default:
                acquireWaitIntervalUnit = null;
        }
        if(rRateLimiter.tryAcquire(acquireRateLong, acquireWaitIntervalLong, acquireWaitIntervalUnit)) {
            log.warn(TITLE + "tryAcquire success");
            return result.success();
        }
        log.warn(TITLE + "tryAcquire fail");
        return result;
    }

    private SpelExpressionParser expressionParser = new SpelExpressionParser();
    private DefaultParameterNameDiscoverer parameterNameDiscoverer= new DefaultParameterNameDiscoverer();

    public String parseAnnotationParam(String key, ProceedingJoinPoint jp) {
        Expression expression = expressionParser.parseExpression(key);
        EvaluationContext context = new StandardEvaluationContext();
        MethodSignature methodSignature = (MethodSignature) jp.getSignature();
        Object[] args = jp.getArgs();
        String[] paramNames = parameterNameDiscoverer.getParameterNames(methodSignature.getMethod());
        for(int i = 0 ; i < args.length ; i++) {
            if(args[i] == null){
                continue;
            }
            context.setVariable(paramNames[i], args[i]);
        }
        Object value = expression.getValue(context);
        return String.valueOf(value);
    }

    public RateLimiterConfig parseAnnotation(Method method, ProceedingJoinPoint jp) {
        try {
            if(!method.isAnnotationPresent(RateLimiter.class)){
                return null;
            }
            RateLimiter annotation = method.getDeclaredAnnotation(RateLimiter.class);
            String name = parseAnnotationParam(annotation.name(), jp);
            String mode = parseAnnotationParam(annotation.mode(), jp);
            String rate = parseAnnotationParam(annotation.rate(), jp);
            String rateInterval = parseAnnotationParam(annotation.rateInterval(), jp);
            String rateIntervalUnit = parseAnnotationParam(annotation.rateIntervalUnit(), jp);
            String acquireRate = parseAnnotationParam(annotation.acquireRate(), jp);
            String acquireWaitInterval = parseAnnotationParam(annotation.acquireWaitInterval(), jp);
            String acquireWaitIntervalUnit = parseAnnotationParam(annotation.acquireWaitIntervalUnit(), jp);

            RateLimiterConfig rateLimiterConfig = new RateLimiterConfig();
            rateLimiterConfig.setName(name);
            rateLimiterConfig.setMode(mode);
            rateLimiterConfig.setRate(rate);
            rateLimiterConfig.setRateInterval(rateInterval);
            rateLimiterConfig.setRateIntervalUnit(rateIntervalUnit);
            rateLimiterConfig.setAcquireRate(acquireRate);
            rateLimiterConfig.setAcquireWaitInterval(acquireWaitInterval);
            rateLimiterConfig.setAcquireWaitIntervalUnit(acquireWaitIntervalUnit);
            return rateLimiterConfig;
        }catch (Exception e) {
            log.warn(TITLE + "error", e);
            return null;
        }
    }

    public RateLimiterConfig parseRateLimiter(Method method, ProceedingJoinPoint jp) {
        RateLimiterConfig rateLimiterConfig = null;
        Object[] args = jp.getArgs();
        if(args!=null && args.length>=2){
            Object arg = args[args.length - 1];
            if(arg instanceof RateLimiterConfig){
                RateLimiterConfig paramConfig = (RateLimiterConfig) arg;
                rateLimiterConfig = paramConfig;
            }
        }

        if(rateLimiterConfig == null){
            rateLimiterConfig = parseAnnotation(method, jp);
        }
        return rateLimiterConfig;
    }
}
