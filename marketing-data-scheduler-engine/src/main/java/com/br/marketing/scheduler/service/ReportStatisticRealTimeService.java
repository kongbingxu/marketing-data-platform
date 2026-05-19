package com.br.marketing.scheduler.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.StringUtils;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.db.mapper.ReportTaskMapper;
import com.br.marketing.infrastructure.db.po.ReportTaskPO;
import com.br.marketing.infrastructure.service.redis.client.MarketingRedisClient;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Description ReportStatisticRealTimeService
 * @Author lixiang
 * @Date 2024-09-23
 */
@Service
@Slf4j
public class ReportStatisticRealTimeService {

    private final static String TITLE = "【ReportStatisticRealTimeService】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private ReportTaskMapper reportTaskMapper;

    @Resource
    private MarketingRedisClient marketingRedisClient;

    @Resource
    private ReportTaskManager reportTaskManager;

    public Result action(String actionDate) {
        Result result = new Result().failure();

        // query reportTaskPOList
        LambdaQueryWrapper<ReportTaskPO> wrapper = new LambdaQueryWrapper();
        // 7, 8, 9, 10, 12, 13
        List<Integer> reportTypeList = mrpCommonConfig.getMrpReportStatisticRealTimeReportType();
        wrapper.in(ReportTaskPO::getReportType, reportTypeList)
                .eq(ReportTaskPO::getStatisticsType, 1)
                .in(ReportTaskPO::getStatus, 0)
                .eq(ReportTaskPO::getIsDel, 1)
                .orderByAsc(ReportTaskPO::getId);
        List<ReportTaskPO> reportTaskPOList = reportTaskMapper.selectList(wrapper);
        if(CollectionUtils.isEmpty(reportTaskPOList)){
            log.warn(TITLE + "未获取到报表任务");
            return result.success();
        }

        for (ReportTaskPO reportTaskPO : reportTaskPOList) {
            processReportTask(reportTaskPO, actionDate);
        }
        return result.success();
    }

    private Result processReportTask(ReportTaskPO reportTaskPO, String actionDate){
        Result result = new Result().failure();

        Long reportTaskId = reportTaskPO.getId();
        String keyPrefix = RedisKeyConstant.REPORT_STATISTIC_REAL_TIME_LOCK;
        String key = keyPrefix.concat("_"+reportTaskId);
        log.info(TITLE + "key: {}", key);
        String lockValue = UUID.randomUUID().toString();
        try {
            // acquire lock
            boolean acquire = marketingRedisClient.lock(key, lockValue, 600000L);
            if (!acquire) {
                log.warn(TITLE + "获取锁失败, {}", reportTaskId);
                return result;
            }
            log.warn(TITLE + "获取锁成功, {}", reportTaskId);

            // verify the task status again after obtaining the lock
            ReportTaskPO taskPo = reportTaskManager.findTask(reportTaskId);
            if(taskPo == null){
                log.warn(TITLE + "报表任务已删除, reportTaskId:{}", reportTaskId);
                return result.success();
            }
            if(taskPo.getStatus()!=0){
                log.warn(TITLE + "报表任务执行中, reportTaskId:{}", reportTaskId);
                return result.success();
            }
            // update task status to 1
            reportTaskManager.updateStatus(reportTaskId, 1);

            // callProcess
            Result callResult = callProcess(reportTaskPO, actionDate);

            // change status
            if (callResult!=null && callResult.isSuccess()){
                reportTaskManager.updateStatus(reportTaskId, 2);
                log.warn(TITLE+"今日更新成功, reportTaskId:{}, actionDate:{}", reportTaskId, actionDate);
            }
        } catch (Exception e) {
            marketingRedisClient.unlock(key, lockValue);
            log.warn(TITLE + "action error", e);
            return result.failure();
        } finally {
            marketingRedisClient.unlock(key, lockValue);
        }
        return result.success();
    }

    private Result callProcess(ReportTaskPO reportTaskPO, String actionDate){
        Result result = new Result().failure();
        try {
            Long reportTaskId = reportTaskPO.getId();
            Integer reportType = reportTaskPO.getReportType();
            String reportRules = reportTaskPO.getReportRules();
            if(StringUtils.isEmpty(reportRules)){
                return result;
            }
            JSONObject jo = JSONObject.parseObject(reportRules);
            if(jo == null){
                return result;
            }
            String statisticsScene = jo.getString("statisticsScene");
            if(StringUtils.isEmpty(statisticsScene)){
                return result;
            }

            String apiCode = "";
            Pattern pattern = Pattern.compile("\\((.*?)\\)");
            Matcher matcher = pattern.matcher(statisticsScene);
            if (matcher.find()) {
                apiCode = matcher.group(1);
            }

            IceRoam roam = new IceRoam();
            roam.put("reportTaskId", reportTaskId);
            roam.put("reportType", reportType);
            roam.put("actionDate", actionDate);
            roam.put("reportRules", reportRules);
            roam.put("apiCode", apiCode);

            IcePack pack = new IcePack();
            pack.setScene(statisticsScene);
            pack.setRoam(roam);

            log.warn(TITLE+"MRP流程执行开始, reportTaskId:{}, actionDate:{}", reportTaskId, actionDate);
            Ice.syncProcess(pack);
            log.warn(TITLE+"MRP流程执行结束, reportTaskId:{}, actionDate:{}", reportTaskId, actionDate);

            return result.success();
        } catch (Exception e) {
            log.error(TITLE+"callProcess error", e);
            return result;
        }
    }

}
