package com.br.marketing.app.rule.flow.business.transferuser.contextconfig;

import java.util.regex.Pattern;

import com.br.marketing.app.config.rulecontext.RuleConfig;

import lombok.Data;

@Data
public class MarketingTransferUserFlowConfig extends RuleConfig {

    private String repReserveCell;

    private String reqCellKeyNm;
}
