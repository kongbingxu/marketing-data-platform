package com.br.marketing.scheduler.job;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ProcessFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.domain.pushexport.retry.RetryDbProcessor;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.dangdang.ddframe.job.api.JobExecutionMultipleShardingContext;
import com.dangdang.ddframe.job.plugin.job.type.simple.AbstractSimpleElasticJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class RetryMethodJob extends AbstractSimpleElasticJob {

    private final static String TITLE = "【RetryMethodJob】";

    @Resource
    public RetryDbProcessor retryDbProcessor;

    @Override
    public void process(JobExecutionMultipleShardingContext context) {
        try {
            log.warn(TITLE + "重试方法调度开始");
            retryDbProcessor.processRetryOperate();
            log.warn(TITLE + "重试方法调度结束");
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXCEPTION_REPORT_STATISTIC.getCode(), e.getMessage(), TITLE), e);
        }
    }
}
