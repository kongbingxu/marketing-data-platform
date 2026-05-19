package com.br.marketing.common.annoation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;

/**
 * 重试注解
 */
@Target(value = ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Retryable {
    /**
     * 立即重试次数
     * @return
     */
    String retryNowAttempts() default "3";

    /**
     * DB重试次数
     * @return
     */
    String retryDbAttempts() default "0";

    String delay() default "0";

    String delayUnit() default "s";
}
