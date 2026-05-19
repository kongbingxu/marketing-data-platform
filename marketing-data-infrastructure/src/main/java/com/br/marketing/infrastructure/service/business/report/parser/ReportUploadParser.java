package com.br.marketing.infrastructure.service.business.report.parser;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.db.mapper.MrpCommonDynamicMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ReportUploadParser
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
@Slf4j
public class ReportUploadParser extends AbstractReportRuleParser {

    @Resource
    private MrpCommonDynamicMapper mrpCommonDynamicMapper;

    @Override
    public Map<String, Object> parse(JSONObject uploadJo, Map<String, Object> contextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();
        if(uploadJo == null){
            return paramMap;
        }

        String apiCode = String.valueOf(contextMap.get(ReportHolderConstants.API_CODE));
        String dimensionsField = uploadJo.getString("dimensionsField");
        JSONArray dimensionsValueJa = uploadJo.getJSONArray("dimensionsValue");
        String userType = uploadJo.getString("userType");

        List<String> fieldValueList = new ArrayList<>();
        if(dimensionsValueJa == null){
            dimensionsValueJa = new JSONArray();
        }
        for(Object obj : dimensionsValueJa){
            JSONObject jo = (JSONObject) obj;
            String fieldValue = jo.getString("code");
            fieldValueList.add(fieldValue);
        }

        String uploadJoin = "left join ods_upload_half_hourly upload on score.cus_num = upload.cust_num";
        String uploadWhereCondition = "and upload.api_code = '"+apiCode+"'";

        paramMap.putAll(parseTask(contextMap, paramMap));
        String uploadTaskCondition = String.valueOf(paramMap.get(ReportHolderConstants.UPLOAD_TASK_CONDITION));
        uploadWhereCondition = uploadWhereCondition + uploadTaskCondition;

        if(StringUtils.isEmpty(dimensionsField) || "defaultNone".equals(dimensionsField)){
            uploadJoin = "";
            uploadWhereCondition = "";
        }

        paramMap.put(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD, dimensionsField);
        paramMap.put(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST, fieldValueList);
        paramMap.put(ReportHolderConstants.SCORE_USERTYPE, userType);
        paramMap.put(ReportHolderConstants.UPLOAD_USERTYPE, userType);
        paramMap.put(ReportHolderConstants.UPLOAD_JOIN, uploadJoin);
        paramMap.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION, uploadWhereCondition);

        switch (dimensionsField){
            case "ifLogin" :
                paramMap.putAll(parseIfLogin(contextMap, paramMap));
                break;
            case "contrast" :
            case "data_packet2" :
                paramMap.putAll(parseContrast(contextMap, paramMap));
                break;
            case "data_packet" :
            case "dataPacket" :
            case "data_Packet" :
                paramMap.putAll(parseDataPacket(contextMap, paramMap));
                break;
            case "isPolicy" :
                paramMap.putAll(parseIsPolicy(contextMap, paramMap));
                break;
            default:
                paramMap.putAll(parseNonDivide(contextMap, paramMap));
                break;
        }
        return paramMap;
    }

    public Map<String, Object> parseIfLogin(Map<String, Object> contextMap, Map<String, Object> parseContextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();

        String dimensionsField = String.valueOf(parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD));
        List<String> fieldValueList = (List<String>) parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST);

        List<Map<String, Object>> mapList = new ArrayList<>();
        for(String fieldValue : fieldValueList) {
            Map<String, Object> map = new HashMap<>();
            map.put(ReportHolderConstants.UPLOAD_FIELD_VALUE, fieldValue);
            map.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION
                    , " and get_json_string(upload.reserve_field1, '$."+dimensionsField+"') = '"+fieldValue+"'");
            mapList.add(map);
        }

        paramMap.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION_LIST, mapList);
        return paramMap;
    }

    public Map<String, Object> parseContrast(Map<String, Object> contextMap, Map<String, Object> parseContextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();

        String dimensionsField = String.valueOf(parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD));
        List<String> fieldValueList = (List<String>) parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST);

        List<Map<String, Object>> mapList = new ArrayList<>();
        for(String fieldValue : fieldValueList) {
            Map<String, Object> map = new HashMap<>();
            map.put(ReportHolderConstants.UPLOAD_FIELD_VALUE, fieldValue);
            map.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION
                    , " and get_json_string(upload.reserve_field1, '$."+dimensionsField+"') = '"+fieldValue+"'");
            mapList.add(map);
        }

        paramMap.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION_LIST, mapList);
        return paramMap;
    }

    public Map<String, Object> parseDataPacket(Map<String, Object> contextMap, Map<String, Object> parseContextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();

        String dimensionsField = String.valueOf(parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD));
        List<String> fieldValueList = (List<String>) parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST);

        List<Map<String, Object>> mapList = new ArrayList<>();
        for(String fieldValue : fieldValueList) {
            Map<String, Object> map = new HashMap<>();
            map.put(ReportHolderConstants.UPLOAD_FIELD_VALUE, fieldValue);
            map.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION
                    , " and get_json_string(upload.reserve_field1, '$."+dimensionsField+"') = '"+fieldValue+"'");
            mapList.add(map);
        }

        paramMap.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION_LIST, mapList);
        return paramMap;
    }

    public Map<String, Object> parseIsPolicy(Map<String, Object> contextMap, Map<String, Object> parseContextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();

        String dimensionsField = String.valueOf(parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD));
        List<String> fieldValueList = (List<String>) parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST);

        List<Map<String, Object>> mapList = new ArrayList<>();
        for(String fieldValue : fieldValueList) {
            Map<String, Object> map = new HashMap<>();
            map.put(ReportHolderConstants.UPLOAD_FIELD_VALUE, fieldValue);
            map.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION
                    , " and get_json_string(upload.reserve_field1, '$."+dimensionsField+"') = '"+fieldValue+"'");
            mapList.add(map);
        }

        paramMap.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION_LIST, mapList);
        return paramMap;
    }

    public Map<String, Object> parseNonDivide(Map<String, Object> contextMap, Map<String, Object> parseContextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();

        List<String> fieldValueList = (List<String>) parseContextMap.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD_VALUE_LIST);

        List<Map<String, Object>> mapList = new ArrayList<>();
        for(String fieldValue : fieldValueList) {
            Map<String, Object> map = new HashMap<>();
            map.put(ReportHolderConstants.UPLOAD_FIELD_VALUE, fieldValue);
            map.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION , "");
            mapList.add(map);
        }

        paramMap.put(ReportHolderConstants.UPLOAD_WHERE_CONDITION_LIST, mapList);
        return paramMap;
    }

    public Map<String, Object> parseTask(Map<String, Object> contextMap, Map<String, Object> parseContextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();
        String batchNumber = String.valueOf(contextMap.get(ReportHolderConstants.SCORE_BATCH_NUMBER));
        String sql = "select b.data_condition from b_marketing_task as a join b_marketing_task_extend as b on a.id = b.task_id "
                + "where a.batch_number = '"+batchNumber+"'";
        List<Map<String, Object>> mapList = mrpCommonDynamicMapper.queryBySqlContent(sql);
        if(CollectionUtils.isEmpty(mapList)){
            return paramMap;
        }

        String data_condition = String.valueOf(mapList.get(0).get("data_condition"));
        List<Map> conditionList = JSONObject.parseArray(data_condition, Map.class);
        List<String> conditionSqlList = new ArrayList<>();
        for(Map<String, Object> condition : conditionList){
            String logicalOperation = String.valueOf(condition.get("logicalOperation"));
            List<Map<String, Object>> operationFactorList = (List<Map<String, Object>>) condition.get("operationFactor");
            String content = operationFactorList.stream().map((Map<String, Object> operationFactorMap)->{
                String fieldName = String.valueOf(operationFactorMap.get("fieldName"));
                String fieldNameLine = StrUtil.toUnderlineCase(fieldName);
                String operation = String.valueOf(operationFactorMap.get("operation"));
                String fieldValue = String.valueOf(operationFactorMap.get("fieldValue"));
                String str = "upload." + fieldNameLine + operation + "'" + fieldValue + "'";
                return str;
            }).collect(Collectors.joining(" "+logicalOperation+" "));
            conditionSqlList.add("("+content+")");
        }
        String conditionSql = conditionSqlList.stream().collect(Collectors.joining(" or "));
        conditionSql = " and ("+conditionSql+")";
        paramMap.put(ReportHolderConstants.UPLOAD_TASK_CONDITION, conditionSql);
        return paramMap;
    }

    public static void main(String[] args) {
        String data_condition = "[{\"logicalOperation\":\"and\",\"operationFactor\":[{\"fieldName\":\"appletDate\"," +
                "\"fieldValue\":\"2024-09-18\",\"operation\":\"=\"},{\"fieldName\":\"userType\",\"fieldValue\":\"2\",\"operation\":\"=\"}]}]";
        List<Map> conditionList = JSONObject.parseArray(data_condition, Map.class);
        List<String> conditionSqlList = new ArrayList<>();
        for(Map<String, Object> condition : conditionList){
            String logicalOperation = String.valueOf(condition.get("logicalOperation"));
            List<Map<String, Object>> operationFactorList = (List<Map<String, Object>>) condition.get("operationFactor");
            String content = operationFactorList.stream().map((Map<String, Object> operationFactorMap)->{
                String fieldName = String.valueOf(operationFactorMap.get("fieldName"));
                String fieldNameLine = StrUtil.toUnderlineCase(fieldName);
                String operation = String.valueOf(operationFactorMap.get("operation"));
                String fieldValue = String.valueOf(operationFactorMap.get("fieldValue"));
                String str = "upload." + fieldNameLine + operation + "'" + fieldValue + "'";
                return str;
            }).collect(Collectors.joining(" "+logicalOperation+" "));
            conditionSqlList.add("("+content+")");
        }
        String conditionSql = conditionSqlList.stream().collect(Collectors.joining(" or "));
        conditionSql = " and ("+conditionSql+")";
        log.warn(conditionSql);
    }

}

