package com.br.marketing.infrastructure.service.business.report.parser;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ReportRuleParser
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
public class ReportRuleParser {

    @Resource
    private ReportScoreParser reportScoreParser;

    @Resource
    private ReportUploadParser reportUploadParser;

    @Resource
    private ReportTransferParser reportTransferParser;

    @Resource
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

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
        String formatTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        String reportId = reportTaskId + formatTime;

        paramMap.put(ReportHolderConstants.API_CODE, apiCode);
        paramMap.put(ReportHolderConstants.TASK_ID, reportTaskId);
        paramMap.put(ReportHolderConstants.REPORT_ID, reportId);

        // parseScore
        JSONObject scoreJo = jo.getJSONObject("score");
        Map<String, Object> parseScoreMap = reportScoreParser.parse(scoreJo, paramMap);
        paramMap.putAll(parseScoreMap);

        // parseUpload
        JSONObject uploadJo = jo.getJSONObject("upload");
        Map<String, Object> parseUploadMap = reportUploadParser.parse(uploadJo, paramMap);
        paramMap.putAll(parseUploadMap);

        // parseTransfer
        JSONObject transferJo = jo.getJSONObject("transfer");
        Map<String, Object> parseTransferMap = reportTransferParser.parse(transferJo, paramMap);
        paramMap.putAll(parseTransferMap);

        // addReportStatisticTransfer
        addReportStatisticTransfer(paramMap, context);

        return paramMap;
    }

    public void addReportStatisticTransfer(Map<String, Object> parseMap, Map<String, Object> context){
        String sql = "INSERT INTO marketing.b_report_statistic_transfer ";
        sql = sql.concat("(report_id, report_task_id, report_type, score_field, dimension_field, dimension_value, "
                + "multi_head_field, report_status, report_date) ");

        String reportTaskId = String.valueOf(parseMap.get(ReportHolderConstants.TASK_ID));
        String reportId = String.valueOf(parseMap.get(ReportHolderConstants.REPORT_ID));

        List<Map<String, Object>> scoreStepList = (List<Map<String, Object>>) parseMap.get(ReportHolderConstants.SCORE_STEP_LIST);
        List<Map<String, Object>> stepList = new ArrayList<>();
        for(Map<String, Object> scoreStepMap : scoreStepList){
            Map<String, Object> stepMap = new HashMap();
            stepMap.put("field", scoreStepMap.get("field"));
            stepMap.put("step", scoreStepMap.get("step"));
            stepList.add(stepMap);
        }

        String scoreField = JSONObject.toJSONString(stepList);
        String reportType = String.valueOf(context.get("reportType"));

        String dimensionField = (String) parseMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD);
        List<Map<String, Object>> dimensionValueList = (List<Map<String, Object>>) parseMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST);
        String dimensionValue = JSONObject.toJSONString(dimensionValueList);

        List<Map<String, Object>> multiHeadFieldList = (List<Map<String, Object>>) parseMap.get(ReportHolderConstants.SCORE_MULTI_HEAD_FIELD_LIST);
        String multiHeadField = JSONObject.toJSONString(multiHeadFieldList);

        String reportStatus = "0";
        String reportDate = "";
        List<String> zhongAnReportType = mrpCommonConfig.getMrpReportZhongAnReportType();
        if (zhongAnReportType.contains(reportType)) {
            String statisticDate = String.valueOf(parseMap.get(ReportHolderConstants.TRANSFER_STATISTIC_DATE));
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate date = LocalDate.parse(statisticDate, formatter);
            reportDate = date.toString();
        } else {
            reportDate = LocalDate.now().toString();
        }

        sql = sql.concat("VALUES('"+reportId+"', '"+reportTaskId+"', '"+reportType+"', '"+scoreField+"', '"+dimensionField+"', '"+dimensionValue+"', "
                +"'"+multiHeadField+"', '"+reportStatus+"', '"+reportDate+"')");
        mrpCommonDynamicDbService.insertBySqlContent(sql);
    }


}

