package com.br.marketing.domain.pushexport.model.entity.mock;

import com.br.marketing.common.annoation.ResultType;
import lombok.Data;

/**
 * mock 规则
 * @author Guo Zeqiang
 * @date 2024-07-01 14:45
 */
@Data
public class MockResponseRule {
    /**
     * 2024-05-25 14:57
     * 成功响应体
     * json 字符串
     */
    String successJsonBody;

    /**
     * 2024-05-25 14:57
     * 失败响应体
     */
    String failJsonBody;

    /**
     * 2024-05-25 15:27
     * 启用状态
     */
    boolean enable;

    /**
     * 2024-05-25 15:41
     * 最大耗时，毫秒
     */
    int maxTimeConsuming;

    /**
     * 2024-05-25 15:41
     * 最小耗时，毫秒
     */
    int minTimeConsuming;

    /**
     * 2024-05-25 16:19
     * 结果类型
     */
    ResultType resultType;
}
