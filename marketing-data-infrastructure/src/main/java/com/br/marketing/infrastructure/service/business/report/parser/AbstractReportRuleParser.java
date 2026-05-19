package com.br.marketing.infrastructure.service.business.report.parser;

import com.alibaba.fastjson.JSONObject;

import java.util.Map;

/**
 * <p>
 * AbstractReportRuleParser
 * </p>
 *
 * @author LiXiang
 * @since 2024-09-14
 */
public abstract class AbstractReportRuleParser {

    public abstract Map<String, Object> parse(JSONObject jo, Map<String, Object> contextMap) throws Exception;

}
