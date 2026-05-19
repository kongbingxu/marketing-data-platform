package com.br.marketing.infrastructure.service.business.report.assembler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.ReportSqlAssembleConfig;
import com.br.marketing.infrastructure.service.business.report.assembler.CustomerPlaceHolderAssembler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * ReportSqlAssembler
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
@Slf4j
public class ReportSqlAssembler {

    @Resource
    private CustomerPlaceHolderAssembler customerPlaceHolderAssembler;

    public List<String> assemble(ReportSqlAssembleConfig config, Map<String, Object> context) throws Exception {
        List<String> sqlList = new ArrayList<>();
        String sqlContent = config.getSqlContent();
        if(StringUtils.isEmpty(sqlContent)){
            return sqlList;
        }

        String taskId = String.valueOf(context.get(ReportHolderConstants.TASK_ID));
        sqlContent = sqlContent.replace("${"+ReportHolderConstants.TASK_ID+"}", taskId);

        String reportId = String.valueOf(context.get(ReportHolderConstants.REPORT_ID));
        sqlContent = sqlContent.replace("${"+ReportHolderConstants.REPORT_ID+"}", reportId);

        String apiCode = String.valueOf(context.get(ReportHolderConstants.API_CODE));
        sqlContent = sqlContent.replace("${"+ReportHolderConstants.API_CODE+"}", apiCode);

        List<String> sqlContentList = new ArrayList<>();
        sqlContentList.add(sqlContent);

        // assembleScore
        List<String> assembleScoreList = assembleScore(sqlContentList, context);

        // assembleMultiHead
        List<String> assembleMultiHeadList = assembleMultiHead(assembleScoreList, context);

        // assembleUpload
        List<String> assembleUploadList = assembleUpload(assembleMultiHeadList, context);

        // assembleTransfer
        List<String> assembleTransferList = assembleTransfer(assembleUploadList, context);

        // assembleTransfer
        List<String> assembleCustomerList = customerPlaceHolderAssembler.assemble(assembleTransferList, context);

        sqlList.addAll(assembleCustomerList);
        return sqlList;
    }

    private List<String> assembleScore(List<String> sqlList, Map<String, Object> context) {
        List<String> resList = new ArrayList<>();
        // REPORT_HOLDER_SCORE_BATCH_NUMBER
        String scoreBatchNumber = (String) context.get(ReportHolderConstants.SCORE_BATCH_NUMBER);
        if(StringUtils.isEmpty(scoreBatchNumber)){
            scoreBatchNumber = "";
        }
        String scoreUsertype = (String) context.get(ReportHolderConstants.SCORE_USERTYPE);
        if(StringUtils.isEmpty(scoreUsertype)){
            scoreUsertype = "";
        }
        for (String sql : sqlList) {
            String sqlLevel1 = sql.replace("${" + ReportHolderConstants.SCORE_BATCH_NUMBER + "}", scoreBatchNumber);
            sqlLevel1 = sqlLevel1.replace("${" + ReportHolderConstants.SCORE_USERTYPE + "}", scoreUsertype);
            // step
            List<Map<String, Object>> stepList = (List<Map<String, Object>>) context.get(ReportHolderConstants.SCORE_STEP_LIST);
            if (CollectionUtils.isEmpty(stepList)) {
                resList.add(sqlLevel1);
                continue;
            }
            for (Map<String, Object> stepMap : stepList) {
                String field = (String) stepMap.get("field");
                Integer step = (Integer) stepMap.get("step");
                String scoreIntervalTable = String.valueOf(stepMap.get("scoreIntervalTable"));
                String sqlLevel2 = sqlLevel1.replace("${" + ReportHolderConstants.SCORE_FIELD + "}", String.valueOf(field));
                sqlLevel2 = sqlLevel2.replace("${" + ReportHolderConstants.SCORE_STEP + "}", String.valueOf(step));
                sqlLevel2 = sqlLevel2.replace("${" + ReportHolderConstants.SCORE_SCORE_INTERVAL_TABLE + "}", scoreIntervalTable);
                resList.add(sqlLevel2);
            }
        }
        return resList;
    }

    private List<String> assembleMultiHead(List<String> sqlList, Map<String, Object> context) {
        List<String> resList = new ArrayList<>();
        List<Map<String, Object>> multiHeadList = (List<Map<String, Object>>) context.get(ReportHolderConstants.SCORE_MULTI_HEAD_WHERE_CONDITION_LIST);
        if(CollectionUtils.isEmpty(multiHeadList)){
            resList.addAll(sqlList);
            return resList;
        }
        for (String sql : sqlList) {
            for (Map<String, Object> multiHeadMap : multiHeadList) {
                String multiHeadWhereCondition = (String) multiHeadMap.get(ReportHolderConstants.SCORE_MULTI_HEAD_WHERE_CONDITION);
                String multiHead = String.valueOf(multiHeadMap.get(ReportHolderConstants.SCORE_MULTI_HEAD_VALUE));

                String sqlLevel2 = sql.replace("${" + ReportHolderConstants.SCORE_MULTI_HEAD_WHERE_CONDITION + "}", multiHeadWhereCondition);
                sqlLevel2 = sqlLevel2.replace("${" + ReportHolderConstants.SCORE_MULTI_HEAD_VALUE + "}", multiHead);
                resList.add(sqlLevel2);
            }
        }
        return resList;
    }

    private List<String> assembleUpload(List<String> sqlList, Map<String, Object> context) {
        List<String> resList = new ArrayList<>();
        String upload_dimensionsField = (String) context.get(ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD);
        if(upload_dimensionsField == null){
            resList.addAll(sqlList);
            return resList;
        }

        String upload_join = (String) context.get(ReportHolderConstants.UPLOAD_JOIN);
        String uploadWhereCondition = (String) context.get(ReportHolderConstants.UPLOAD_WHERE_CONDITION);
        String upload_usertype = (String) context.get(ReportHolderConstants.UPLOAD_USERTYPE);
        List<Map<String, Object>> conditionList = (List<Map<String, Object>>) context.get(ReportHolderConstants.UPLOAD_WHERE_CONDITION_LIST);

        for (String sql : sqlList) {
            String sqlLevel1 = sql.replace("${"+ReportHolderConstants.UPLOAD_DIMENSIONS_FIELD+"}", upload_dimensionsField);
            sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.UPLOAD_USERTYPE+"}", upload_usertype);
            sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.UPLOAD_JOIN+"}", upload_join);
            if(CollectionUtils.isEmpty(conditionList)){
                sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.UPLOAD_WHERE_CONDITION+"}", uploadWhereCondition);
                resList.add(sqlLevel1);
                continue;
            }
            for (Map<String, Object> conditionMap : conditionList) {
                String fieldValue = (String) conditionMap.get(ReportHolderConstants.UPLOAD_FIELD_VALUE);
                String whereCondition = (String) conditionMap.get(ReportHolderConstants.UPLOAD_WHERE_CONDITION);
                String concatWhereCondition = uploadWhereCondition + whereCondition;

                String sqlLevel2 = sqlLevel1.replace("${"+ReportHolderConstants.UPLOAD_FIELD_VALUE+"}", fieldValue);
                sqlLevel2 = sqlLevel2.replace("${"+ReportHolderConstants.UPLOAD_WHERE_CONDITION+"}", concatWhereCondition);
                resList.add(sqlLevel2);
            }
        }
        return resList;
    }

    private List<String> assembleTransfer(List<String> sqlList, Map<String, Object> context) {
        List<String> resList = new ArrayList<>();
        String transfer_join = (String) context.get(ReportHolderConstants.TRANSFER_JOIN);

        if(StringUtils.isEmpty(transfer_join)){
            resList.addAll(sqlList);
            return resList;
        }

        String transfer_where_condition = (String) context.get(ReportHolderConstants.TRANSFER_WHERE_CONDITION);
        String requestStartDate = (String) context.get(ReportHolderConstants.TRANSFER_REQUEST_START_DATE);
        String requestEndDate = (String) context.get(ReportHolderConstants.TRANSFER_REQUEST_END_DATE);
        String statisticDate = (String) context.get(ReportHolderConstants.TRANSFER_STATISTIC_DATE);
        String transfer_isSplit = (String) context.get(ReportHolderConstants.TRANSFER_TRANSFER_IS_SPLIT);

        for (String sql : sqlList) {
            String sqlLevel1 = sql.replace("${"+ReportHolderConstants.TRANSFER_JOIN+"}", transfer_join);
            if("0".equals(transfer_isSplit)){
                sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.TRANSFER_REQUEST_START_DATE+"}", requestStartDate);
                sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.TRANSFER_REQUEST_END_DATE+"}", requestEndDate);
                sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.TRANSFER_STATISTIC_DATE+"}", statisticDate);
                sqlLevel1 = sqlLevel1.replace("${"+ReportHolderConstants.TRANSFER_WHERE_CONDITION+"}", transfer_where_condition);
                resList.add(sqlLevel1);
                continue;
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate endLocalDate = LocalDateTimeUtil.parseDate(requestEndDate, formatter);
            LocalDate curLocalDate = LocalDateTimeUtil.parseDate(requestStartDate, formatter);
            while(curLocalDate.compareTo(endLocalDate) <= 0){
                LocalDate endDate = curLocalDate.plusDays(1);
                String whereCondition = "and transfer.request_data >= '"+curLocalDate +"' "
                        + "and transfer.request_data <= '"+endDate+"' "
                        + "and transfer.statistic_date = '"+statisticDate+"'";
                String sqlLevel2 = sqlLevel1.replace("${"+ReportHolderConstants.TRANSFER_WHERE_CONDITION+"}", whereCondition);
                sqlLevel2 = sqlLevel2.replace("${"+ReportHolderConstants.TRANSFER_REQUEST_START_DATE+"}", curLocalDate.toString());
                sqlLevel2 = sqlLevel2.replace("${"+ReportHolderConstants.TRANSFER_REQUEST_END_DATE+"}", endDate.toString());
                sqlLevel2 = sqlLevel2.replace("${"+ReportHolderConstants.TRANSFER_STATISTIC_DATE+"}", statisticDate);
                resList.add(sqlLevel2);
                curLocalDate = curLocalDate.plusDays(1);
            }
        }
        return resList;
    }
}

