package com.br.marketing.infrastructure.service.business.report.parser;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.util.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * ReportTransferParser
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
public class ReportTransferParser extends AbstractReportRuleParser {

    @Override
    public Map<String, Object> parse(JSONObject transferJo, Map<String, Object> contextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();
        if (transferJo == null) {
            return paramMap;
        }

        String requestStartDate = transferJo.getString("requestStartDate");
        String requestEndDate = transferJo.getString("requestEndDate");
        String statisticDate = transferJo.getString("statisticDate");
        String isSplit = transferJo.getString("isSplit");

        if(StringUtils.isEmpty(requestStartDate) || StringUtils.isEmpty(requestEndDate) ||
                StringUtils.isEmpty(statisticDate) || StringUtils.isEmpty(isSplit)){
            return paramMap;
        }

        paramMap.put(ReportHolderConstants.TRANSFER_JOIN, "left join dws_transfer_valid_d transfer on score.cus_num = transfer.cust_num");
        paramMap.put(ReportHolderConstants.TRANSFER_WHERE_CONDITION, "and transfer.request_data >= '"+requestStartDate
                +"' and transfer.request_data <= '"+requestEndDate+"' and transfer.statistic_date = '"+statisticDate+"'");
        paramMap.put(ReportHolderConstants.TRANSFER_REQUEST_START_DATE, requestStartDate);
        paramMap.put(ReportHolderConstants.TRANSFER_REQUEST_END_DATE, requestEndDate);
        paramMap.put(ReportHolderConstants.TRANSFER_STATISTIC_DATE, statisticDate);
        paramMap.put(ReportHolderConstants.TRANSFER_TRANSFER_IS_SPLIT, isSplit);
        return paramMap;
    }

}

