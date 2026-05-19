package com.br.marketing.common.annoation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimiter {

    String name() default "'rateLimiter'";
    String mode() default "'1'";
    String rate() default "'10'";
    String rateInterval() default "'1'";
    String rateIntervalUnit() default "'s'";

    String acquireRate() default "'1'";
    String acquireWaitInterval() default "'0'";
    String acquireWaitIntervalUnit() default "'s'";
}
