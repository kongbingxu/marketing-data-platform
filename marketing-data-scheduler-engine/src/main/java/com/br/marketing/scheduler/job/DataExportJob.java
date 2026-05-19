package com.br.marketing.scheduler.job;

import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.br.marketing.scheduler.service.DataExportService;
import com.dangdang.ddframe.job.api.JobExecutionMultipleShardingContext;
import com.dangdang.ddframe.job.plugin.job.type.simple.AbstractSimpleElasticJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;

/**
 * 数据导出任务Job
 * 定时扫描启用的导出任务并执行导出流程
 */
@Component
@Slf4j
public class DataExportJob extends AbstractSimpleElasticJob {

    private final static String TITLE = "【DataExportJob】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private DataExportService dataExportService;

    @Override
    public void process(JobExecutionMultipleShardingContext context) {
        try {
            log.warn(TITLE + "调度开始");
            // 检查开关
            if(!checkJobSwitch()) {
                return;
            }

            // 执行导出
            String actionDate = LocalDate.now().toString();
            Result result = action(actionDate);
            
            if (result.isSuccess()) {
                log.warn(TITLE + "调度成功完成");
            } else {
                log.error(TITLE + "调度执行失败: " + result.getMessage());
            }
        } catch (Exception e) {
            log.error(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_EXPORT_ERROR.getCode(), 
                TITLE + "调度异常: " + e.getMessage()), e);
        }
    }

    private Result action(String actionDate) {
        return dataExportService.action(actionDate);
    }

    private boolean checkJobSwitch(){
        String mrpDataExportJobSwitch = mrpCommonConfig.getMrpDataExportJobSwitch();
        if ("1".equals(mrpDataExportJobSwitch)) {
            log.warn(TITLE + "开关打开");
            return true;
        }
        log.warn(TITLE + "开关关闭");
        return false;
    }
} 