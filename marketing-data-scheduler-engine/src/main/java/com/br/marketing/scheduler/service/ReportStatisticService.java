package com.br.marketing.scheduler.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.StringUtils;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.db.mapper.ReportTaskMapper;
import com.br.marketing.infrastructure.db.po.ReportTaskActionPO;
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
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Description ReportStatisticService
 * @Author lixiang
 * @Date 2024-08-27
 */
@Service
@Slf4j
public class ReportStatisticService {

    private final static String TITLE = "【ReportStatisticService】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private ReportTaskMapper reportTaskMapper;

    @Resource
    private MarketingRedisClient marketingRedisClient;

    @Resource
    private ReportTaskActionManager reportTaskActionManager;

    public Result action(String actionDate) {
        Result result = new Result().failure();

        // query reportTaskPOList
        String curLocalTime = LocalTime.now().toString();
        LambdaQueryWrapper<ReportTaskPO> wrapper = new LambdaQueryWrapper();
        // 2, 3, 4, 5, 6, 11
        List<Integer> reportTypeList = mrpCommonConfig.getMrpReportStatisticReportType();
        wrapper.in(ReportTaskPO::getReportType, reportTypeList)
                .eq(ReportTaskPO::getStatisticsType, 2)
                .eq(ReportTaskPO::getIsDel, 1)
                .le(ReportTaskPO::getStatisticsTime, curLocalTime)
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
        String keyPrefix = RedisKeyConstant.REPORT_STATISTIC_LOCK;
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

            // action
            ReportTaskActionPO action = reportTaskActionManager.getAction(reportTaskId, actionDate);
            if (action != null) {
                Integer actionStatus = action.getActionStatus();
                log.warn(TITLE+"任务执行记录已存在, reportTaskId:{}, actionDate:{}, actionStatus:{}", reportTaskId, actionDate, actionStatus);
                return result.success();
            }

            action = reportTaskActionManager.saveAction(reportTaskId, actionDate);
            if (action.getId() == null) {
                log.warn(TITLE+ "新增失败, reportTaskId:{}, actionDate:{}", reportTaskId, actionDate);
                return result.failure();
            }

            // callProcess
            Result callResult = callProcess(reportTaskPO, actionDate);

            if (callResult!=null && callResult.isSuccess()){
                reportTaskActionManager.updateActionStatus(action.getId(), 2);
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
