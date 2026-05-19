package com.br.marketing.scheduler.job;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ProcessFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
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
public class ActiveProcessJob extends AbstractSimpleElasticJob {

    private final static String TITLE = "【ActiveProcessJob】";

    @Resource
    private ProcessFactory processFactory;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Override
    public void process(JobExecutionMultipleShardingContext context) {
        try {
            log.warn(TITLE + "调度开始");
            // switch
            if (!checkJobSwitch()) {
                return;
            }
            // parseParameter
            String jobParameter = context.getJobParameter();
            List<Map<String, String>> paramList = parseParameter(jobParameter);

            // action
            action(paramList);
            log.warn(TITLE + "调度结束");
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXCEPTION_REPORT_STATISTIC.getCode(), e.getMessage(), TITLE), e);
        }
    }

    private Result action(List<Map<String, String>> paramList) {
        if(CollectionUtils.isEmpty(paramList)){
            return new Result().failure();
        }
        for (Map<String, String> paramMap : paramList) {
            String reportTaskId = paramMap.get("reportTaskId");
            if (!StringUtils.isEmpty(reportTaskId)) {
                processFactory.processByReportTaskId(Long.valueOf(reportTaskId));
                continue;
            }
            String iceId = paramMap.get("iceId");
            if (!StringUtils.isEmpty(iceId)) {
                processFactory.processByIceId(Long.valueOf(iceId));
                continue;
            }
            String scene = paramMap.get("scene");
            if (!StringUtils.isEmpty(scene)) {
                processFactory.processByScene(scene);
                continue;
            }
            log.warn(TITLE + "请检查参数");
        }
        return new Result().success();
    }

    private boolean checkJobSwitch() {
        String mrpReportStatisticJobSwitch = mrpCommonConfig.getMrpReportStatisticJobSwitch();
        if ("1".equals(mrpReportStatisticJobSwitch)) {
            log.warn(TITLE + "开关打开");
            return true;
        }
        log.warn(TITLE + "开关关闭");
        return false;
    }

    /**
     * 解析Job参数，格式如下：
     * e.g [{"scene":"报表统计_携程(3710058)_测试示例"},{"iceId":"39"},{"reportTaskId":"30066"}]
     */
    private List<Map<String, String>> parseParameter(String parameter) {
        List<Map<String, String>> list = new ArrayList<>();
        JSONArray jsonArray = JSONObject.parseArray(parameter);
        if(CollectionUtils.isEmpty(jsonArray)){
            return list;
        }
        for (Object obj : jsonArray) {
            JSONObject jo = (JSONObject) obj;
            Map<String, String> map = new HashMap<>();
            for (String key : jo.keySet()) {
                map.put(key, jo.getString(key));
            }
            list.add(map);
        }
        return list;
    }
}
