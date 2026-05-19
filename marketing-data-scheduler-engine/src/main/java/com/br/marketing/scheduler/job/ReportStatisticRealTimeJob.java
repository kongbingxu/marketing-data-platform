package com.br.marketing.scheduler.job;

import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.br.marketing.scheduler.service.ReportStatisticRealTimeService;
import com.dangdang.ddframe.job.api.JobExecutionMultipleShardingContext;
import com.dangdang.ddframe.job.plugin.job.type.simple.AbstractSimpleElasticJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class ReportStatisticRealTimeJob extends AbstractSimpleElasticJob {

    private final static String TITLE = "【ReportStatisticRealTimeJob】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private ReportStatisticRealTimeService reportStatisticRealTimeService;

    @Override
    public void process(JobExecutionMultipleShardingContext context) {
        try {
            log.warn(TITLE + "调度开始");
            // switch
            if(!checkJobSwitch()) {
                return;
            }

            // Params
            // List<Map<String, String>> paramList = parseParameter();

            // action
//            for (Map<String, String> paramMap : paramList) {
//                String apiCode = paramMap.get("apiCode");
//                String bizDate = paramMap.get("bizDate");
//                Integer createDate = Integer.parseInt(bizDate);
//                Result<Map<String, Object>> actionResult = action(apiCode, createDate, pageSize);
//            }

            String actionDate = LocalDate.now().toString();
            action(actionDate);
            log.warn(TITLE + "调度结束");
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXCEPTION_REPORT_STATISTIC.getCode(), e.getMessage(), TITLE), e);
        }
    }

    private Result<Map<String, Object>> action(String actionDate) {
        return reportStatisticRealTimeService.action(actionDate);
    }

    private boolean checkJobSwitch(){
        String mrpReportStatisticJobSwitch = mrpCommonConfig.getMrpReportStatisticRealTimeJobSwitch();
        if ("1".equals(mrpReportStatisticJobSwitch)) {
            log.warn(TITLE + "开关打开");
            return true;
        }
        log.warn(TITLE + "开关关闭");
        return false;
    }

    /**
     * 解析Job参数，格式如下：
     * e.g [{"apiCode":"3710155","actionDate":"-6"},{"apiCode":"3710155","bizDate":"-5"}]
     */
    private List<Map<String, String>> parseParameter(){
        List<Map<String, String>> JobParams = mrpCommonConfig.getMrpReportStatisticRealTimeJobParams();
        return null;
    }
}
