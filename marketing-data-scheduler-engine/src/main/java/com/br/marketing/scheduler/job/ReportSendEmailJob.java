package com.br.marketing.scheduler.job;

import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.br.marketing.scheduler.service.EmailSendService;
import com.dangdang.ddframe.job.api.JobExecutionMultipleShardingContext;
import com.dangdang.ddframe.job.plugin.job.type.simple.AbstractSimpleElasticJob;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @ClassName ReportEmailJob
 * @Author hang.zhou
 * @Date 2025/8/11
 */
@Component
@Slf4j
public class ReportSendEmailJob extends AbstractSimpleElasticJob {

    private static final Logger logger = LoggerFactory.getLogger(ReportSendEmailJob.class);

    private static final String TITLE = "【ReportEmailJob】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private EmailSendService emailSendService;

    @Override
    public void process(JobExecutionMultipleShardingContext shardingContext) {
        try {
            logger.warn(TITLE + "调度开始");
            if (!checkJobSwitch()) {
                return;
            }
            emailSendService.action();
            logger.warn(TITLE + "调度结束");
        } catch (Exception e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.REPORT_EMAIL_ERROR.getCode(), e.getMessage(), TITLE), e);
        }
    }

    private boolean checkJobSwitch() {
        String mrpReportStatisticJobSwitch = mrpCommonConfig.getMrpExtraDataToFileJobSwitch();
        if ("1".equals(mrpReportStatisticJobSwitch)) {
            log.warn(TITLE + "开关打开");
            return true;
        }
        log.warn(TITLE + "开关关闭");
        return false;
    }
}
