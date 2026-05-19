package com.br.marketing.app.rule.none.contextconfig;

import com.br.marketing.app.config.rulecontext.RuleConfig;
import lombok.Data;


@Data
public class SyncDataValidityPeriodConfig extends RuleConfig {

    private String judgeMethod;
    private String userType;
    private String requestRelativeDate;
    private String requestDate;
    private String apiCode;
    private String outValidUserKey;
    private String resultName;
    private String collectKeyNm;
}
