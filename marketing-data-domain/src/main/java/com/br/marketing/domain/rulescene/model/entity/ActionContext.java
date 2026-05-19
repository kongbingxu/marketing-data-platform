package com.br.marketing.domain.rulescene.model.entity;

import lombok.Data;

import java.util.Date;

/**
 * ActionContext
 */
@Data
public class ActionContext {

    private String traceId;
    private String sourceCode;
    private String strategyCode;
    private Date requestTime;
    private String scene;
    private String content;

}
