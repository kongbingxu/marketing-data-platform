package com.br.marketing.common.annoation;

import java.lang.annotation.*;

/**
 * 模拟http响应
 *
 * @author Guo Zeqiang
 * @date 2024-05-25 14:01
 */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MockResponse {

    /**
     * 2024-05-25 14:57
     * 成功响应体
     * json 字符串
     */
    String successJsonBody() default "";

    /**
     * 2024-05-25 14:57
     * 失败响应体
     */
    String failJsonBody() default "";

    /**
     * 2024-05-25 15:27
     * 启用状态
     */
    boolean enable() default false;

    /**
     * 2024-05-25 15:41
     * 最大耗时，毫秒
     */
    int maxTimeConsuming() default 0;

    /**
     * 2024-05-25 15:41
     * 最小耗时，毫秒
     */
    int minTimeConsuming() default 0;

    /**
     * 2024-05-25 16:19
     * 结果类型
     */
    ResultType resultType() default ResultType.SUCCESS;
}
