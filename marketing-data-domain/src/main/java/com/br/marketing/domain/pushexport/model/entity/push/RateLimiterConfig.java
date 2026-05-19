package com.br.marketing.domain.pushexport.model.entity.push;

import lombok.Data;

@Data
public class RateLimiterConfig {

    private String name;
    private String mode;
    private String rate;
    private String rateInterval;
    private String rateIntervalUnit;
    private String acquireRate;
    private String acquireWaitInterval;
    private String acquireWaitIntervalUnit;
}