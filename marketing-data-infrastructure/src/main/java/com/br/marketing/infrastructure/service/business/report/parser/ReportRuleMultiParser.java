package com.br.marketing.infrastructure.service.business.report.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * ReportRuleMultiParser
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
public class ReportRuleMultiParser {

    @Resource
    private ReportListParser reportListParser;

    public Map<String, Object> parseRules(Map<String, Object> context) throws Exception {
        if(StringUtils.isEmpty(context.get("reportRules"))){
            throw new ParamsCheckException("reportRules is null");
        }
        String rules = String.valueOf(context.get("reportRules"));

        Map<String, Object> paramMap = new HashMap<>();
        if(StringUtils.isEmpty(rules)){
            return paramMap;
        }

        JSONObject jo = JSONObject.parseObject(rules);
        if(jo == null){
            return paramMap;
        }

        String apiCode = String.valueOf(context.get("apiCode"));
        String reportTaskId = String.valueOf(context.get("reportTaskId"));
        String reportType = String.valueOf(context.get("reportType"));

        paramMap.put(ReportHolderConstants.API_CODE, apiCode);
        paramMap.put(ReportHolderConstants.TASK_ID, reportTaskId);
        paramMap.put(ReportHolderConstants.REPORT_TYPE, reportType);

        // parseReportList
        JSONArray reportListJa = jo.getJSONArray("reportList");
        reportListParser.parse(reportListJa, paramMap);

        return paramMap;
    }
}

