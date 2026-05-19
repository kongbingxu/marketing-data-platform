package com.br.marketing.domain.rulescene.model.dto;

import lombok.Data;

/**
 * @Description MQ消息基类
 * @Author hong.chen
 * @CreateTime 2025/12/04
 */
@Data
public class BaseMqFact {
    private Long idempotentKey;
}
