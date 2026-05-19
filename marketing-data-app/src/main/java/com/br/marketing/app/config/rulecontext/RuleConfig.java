package com.br.marketing.app.config.rulecontext;

import java.util.List;
import lombok.Data;

@Data
public class RuleConfig {

    /**
     * 输入参数
     */
    private List<String> input;

    /**
     * 输出参数
     */
    private List<String> output;

}
