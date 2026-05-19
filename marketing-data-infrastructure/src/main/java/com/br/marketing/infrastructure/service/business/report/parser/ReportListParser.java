package com.br.marketing.infrastructure.service.business.report.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.infrastructure.db.mapper.ReportStatisticRuleMapper;
import com.br.marketing.infrastructure.db.po.ReportStatisticRulePO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.*;

/**
 * ReportListParser
 * @author LiXiang
 * @since 2024-11-19
 */
@Service
@Slf4j
public class ReportListParser {

    @Resource
    private ReportStatisticRuleMapper reportStatisticRuleMapper;

    public Map<String, Object> parse(JSONArray reportListJa, Map<String, Object> contextParamMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();
        if (reportListJa == null || reportListJa.size() < 1) {
            return paramMap;
        }

        // String apiCode = String.valueOf(contextParamMap.get("apiCode"));
        String reportTaskId = String.valueOf(contextParamMap.get(ReportHolderConstants.TASK_ID));
        String reportType = String.valueOf(contextParamMap.get(ReportHolderConstants.REPORT_TYPE));

        List<ReportStatisticRulePO> reportList = new ArrayList<>();
        for (int i=0; i< reportListJa.size(); i++) {
            JSONObject reportJo = (JSONObject) reportListJa.get(i);
            ReportStatisticRulePO po = new ReportStatisticRulePO();
            String uuid = UUID.randomUUID().toString().replace("-", "");
            String reportId = reportTaskId + uuid;
            po.setReportId(reportId);
            po.setReportTaskId(reportTaskId);
            po.setReportType(reportType);
            po.setReportOrder(i+1+"");
            po.setReportRule(reportJo.toJSONString());
            po.setReportStatus("0");
            po.setReportDate(LocalDate.now().toString());
            reportList.add(po);
        }

        addReportStatisticRule(reportList);
        paramMap.put(ReportHolderConstants.REPORT_LIST, reportList);
        return paramMap;
    }

    public void addReportStatisticRule(List<ReportStatisticRulePO> reportList) throws Exception {
        int i = reportStatisticRuleMapper.batchAdd(reportList);
        if(i<reportList.size()){
            throw new Exception("保存ReportStatisticRule异常");
        }
    }

}

