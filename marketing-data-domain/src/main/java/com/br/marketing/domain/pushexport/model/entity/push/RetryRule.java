package com.br.marketing.domain.pushexport.model.entity.push;

import lombok.Data;

import java.util.concurrent.TimeUnit;

@Data
public class RetryRule {

    private int retryNowAttempts;
    private int retryDbAttempts;
    private long delay;
    private String delayUnit;

    private boolean rulePrecede = false;

    public boolean isValid() {
        if (retryNowAttempts < 0 || retryDbAttempts < 0 || delay < 0) {
            return false;
        }
        if (delay > 0 && !isValidDelayUnit()) {
            return false;
        }
        return true;
    }

    public boolean isValidDelayUnit() {
        if ("s".equals(delayUnit) || "m".equals(delayUnit) || "h".equals(delayUnit)) {
            return true;
        }
        return false;
    }

    public TimeUnit getFormatDelayUnit() {
        TimeUnit timeUnit;
        switch (this.delayUnit){
            case "h": timeUnit = TimeUnit.HOURS; break;
            case "m": timeUnit = TimeUnit.MINUTES; break;
            case "s":
            default: timeUnit = TimeUnit.SECONDS;
        }
        return timeUnit;
    }
}