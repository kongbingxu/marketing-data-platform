package com.br.marketing.scheduler.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.StringUtils;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.db.mapper.DataExportTaskMapper;
import com.br.marketing.infrastructure.db.mapper.DataExportLogMapper;
import com.br.marketing.infrastructure.db.po.DataExportTaskPO;
import com.br.marketing.infrastructure.db.po.DataExportLogPO;
import com.br.marketing.infrastructure.service.redis.client.MarketingRedisClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import com.alibaba.fastjson.JSONObject;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * 数据导出服务
 * 负责扫描和执行数据导出任务
 */
@Service
@Slf4j
public class DataExportService {

    private final static String TITLE = "【DataExportService】";

    @Resource
    private DataExportTaskMapper dataExportTaskMapper;

    @Resource
    private DataExportLogMapper dataExportLogMapper;

    @Resource
    private MarketingRedisClient marketingRedisClient;

    /**
     * 执行导出任务
     */
    public Result action(String actionDate) {
        return scanAndExecuteAllEnabledTasks(actionDate);
    }

    /**
     * 扫描并执行所有启用的导出任务
     */
    public Result scanAndExecuteAllEnabledTasks(String actionDate) {
        Result result = new Result().failure();
        
        try {
            // 获取今日开始时间和结束时间
            LocalDateTime todayStart = LocalDateTime.now().toLocalDate().atStartOfDay();
            LocalDateTime todayEnd = todayStart.plusDays(1).minusSeconds(1);
            
            // 查询今天创建的启用导出任务
            LambdaQueryWrapper<DataExportTaskPO> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(DataExportTaskPO::getStatus, 1)
                   .between(DataExportTaskPO::getCreateTime, todayStart, todayEnd)
                   .orderByAsc(DataExportTaskPO::getId);
            
            List<DataExportTaskPO> taskList = dataExportTaskMapper.selectList(wrapper);
            if (CollectionUtils.isEmpty(taskList)) {
                log.info(TITLE + "未找到今天创建的启用导出任务");
                return result.success();
            }
            
            log.info(TITLE + "找到{}个今天创建的启用导出任务", taskList.size());
            
            // 逐个执行任务
            for (DataExportTaskPO task : taskList) {
                executeTask(task, actionDate);
            }
            
            return result.success();
        } catch (Exception e) {
            log.error(TITLE + "扫描执行导出任务失败", e);
            return result.failure().setMessage("扫描执行导出任务失败: " + e.getMessage());
        }
    }

    /**
     * 执行具体的导出任务
     */
    private Result executeTask(DataExportTaskPO task, String actionDate) {
        Result result = new Result().failure();
        
        Long taskId = task.getId();
        String keyPrefix = RedisKeyConstant.DATA_EXPORT_LOCK;
        String key = keyPrefix + "_" + taskId;
        String lockValue = UUID.randomUUID().toString();
        
        try {
            // 获取分布式锁
            boolean acquire = marketingRedisClient.lock(key, lockValue, 600000L);
            if (!acquire) {
                log.warn(TITLE + "获取锁失败，taskId: {}, key: {}", taskId, key);
                return result.setMessage("获取分布式锁失败");
            }
            
            log.info(TITLE + "获取锁成功，开始执行任务，taskId: {}, lockValue: {}", taskId, lockValue);
            
            // 检查任务执行状态
            TaskExecutionStatus status = checkTaskExecutionStatus(taskId);
            if (status == TaskExecutionStatus.ALREADY_EXECUTED) {
                log.info(TITLE + "任务今日已成功执行过，跳过执行，taskId: {}", taskId);
                return result.success();
            } else if (status == TaskExecutionStatus.FAILED) {
                log.info(TITLE + "任务今日执行失败，重新执行，taskId: {}", taskId);
            }

            // 生成批次号
            String batchNo = generateBatchNo(taskId);
            
            // 创建执行日志
            DataExportLogPO logPO = createExecuteLog(taskId, batchNo);
            
            // 执行数据导出流程
            Result executeResult = executeDataExportProcess(task, logPO, batchNo);
            
            if (executeResult != null && executeResult.isSuccess()) {
                // 更新日志状态为成功
                updateLogStatus(logPO.getId(), 1, null);
                log.info(TITLE + "任务执行成功，taskId: {}, batchNo: {}", taskId, batchNo);
                result = result.success();
            } else {
                // 更新日志状态为失败
                String errorMsg = executeResult != null ? executeResult.getMessage() : "执行失败";
                updateLogStatus(logPO.getId(), 2, errorMsg);
                log.error(TITLE + "任务执行失败，taskId: {}, batchNo: {}, error: {}", taskId, batchNo, errorMsg);
                result = result.setMessage(errorMsg);
            }
            
            return result;
            
        } catch (Exception e) {
            log.error(TITLE + "执行任务异常，taskId: {}", taskId, e);
            result = result.setMessage("执行任务异常: " + e.getMessage());
        } finally {
            try {
                marketingRedisClient.unlock(key, lockValue);
            } catch (Exception e) {
                log.error(TITLE + "释放锁异常，taskId: {}", taskId, e);
            }
        }
        
        return result;
    }

    /**
     * 任务执行状态
     */
    private enum TaskExecutionStatus {
        // 已成功执行
        ALREADY_EXECUTED,
        // 执行失败
        FAILED,
        // 未执行
        NOT_EXECUTED
    }

    /**
     * 检查任务执行状态
     */
    private TaskExecutionStatus checkTaskExecutionStatus(Long taskId) {
        try {
            // 获取今日开始时间和结束时间
            LocalDateTime todayStart = LocalDateTime.now().toLocalDate().atStartOfDay();
            LocalDateTime todayEnd = todayStart.plusDays(1).minusSeconds(1);
            
            // 查询今日的执行记录
            LambdaQueryWrapper<DataExportLogPO> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(DataExportLogPO::getTaskId, taskId)
                   .between(DataExportLogPO::getCreateTime, todayStart, todayEnd)
                   .orderByDesc(DataExportLogPO::getCreateTime);
            
            List<DataExportLogPO> logs = dataExportLogMapper.selectList(wrapper);
            if (CollectionUtils.isEmpty(logs)) {
                return TaskExecutionStatus.NOT_EXECUTED;
            }
            
            // 检查最近一次执行状态
            DataExportLogPO lastLog = logs.get(0);
            if (lastLog.getExecuteStatus() == 1) {
                return TaskExecutionStatus.ALREADY_EXECUTED;
            } else {
                return TaskExecutionStatus.FAILED;
            }
        } catch (Exception e) {
            log.error(TITLE + "检查任务执行状态异常，taskId: {}", taskId, e);
            return TaskExecutionStatus.NOT_EXECUTED;
        }
    }

    /**
     * 生成批次号
     */
    private String generateBatchNo(Long taskId) {
        return String.format("%d_%s", taskId, LocalDateTime.now().toString().replace(":", "").replace("-", ""));
    }

    /**
     * 创建执行日志
     */
    private DataExportLogPO createExecuteLog(Long taskId, String batchNo) {
        DataExportLogPO logPO = new DataExportLogPO();
        logPO.setTaskId(taskId);
        logPO.setBatchNo(batchNo);
        // 初始状态
        logPO.setExecuteStatus(0);
        logPO.setStartTime(LocalDateTime.now());
        logPO.setCreateTime(LocalDateTime.now());
        logPO.setEndTime(LocalDateTime.now());
        dataExportLogMapper.insert(logPO);
        return logPO;
    }

    /**
     * 更新日志状态
     */
    private void updateLogStatus(Long logId, Integer executeStatus, String errorMsg) {
        DataExportLogPO logPO = new DataExportLogPO();
        logPO.setId(logId);
        logPO.setExecuteStatus(executeStatus);
        logPO.setErrorMsg(errorMsg);
        logPO.setEndTime(LocalDateTime.now());
        dataExportLogMapper.updateById(logPO);
    }

    /**
     * 执行数据导出流程
     */
    private Result executeDataExportProcess(DataExportTaskPO task, DataExportLogPO logPO, String batchNo) {
        Result result = new Result().failure();
        try {
            log.info(TITLE + "开始执行数据导出流程，taskId: {}, batchNo: {}", task.getId(), batchNo);
            
            String taskRule = task.getTaskRule();
            if (StringUtils.isEmpty(taskRule)) {
                log.error(TITLE + "任务规则为空，taskId: {}", task.getId());
                return result.setMessage("任务规则为空");
            }
            
            JSONObject jo = JSONObject.parseObject(taskRule);
            if (jo == null) {
                log.error(TITLE + "任务规则解析失败，taskId: {}", task.getId());
                return result.setMessage("任务规则解析失败");
            }
            
            String exportScene = jo.getString("extraScene");
            if (StringUtils.isEmpty(exportScene)) {
                log.error(TITLE + "导出场景为空，taskId: {}", task.getId());
                return result.setMessage("导出场景为空");
            }
            
            IceRoam roam = new IceRoam();
            roam.put("dataSource", task.getDataSource());
            roam.put("taskName", task.getTaskName());
            roam.put("exportScene", task.getTaskRule());
            roam.put("queryCondition", task.getQueryCondition());
            roam.put("fileNameTemplate", task.getFileNameTemplate());
            roam.put("dataExportTaskPO", task);
            roam.put("logPO", logPO);
            
            IcePack pack = new IcePack();
            pack.setScene(exportScene);
            pack.setRoam(roam);
            
            log.info(TITLE + "开始执行MRP流程，taskId: {}, batchNo: {}", task.getId(), batchNo);
            Ice.syncProcess(pack);
            log.info(TITLE + "MRP流程执行完成，taskId: {}, batchNo: {}", task.getId(), batchNo);
            
            return result.success();
        } catch (Exception e) {
            log.error(TITLE + "执行数据导出流程异常，taskId: {}, batchNo: {}", task.getId(), batchNo, e);
            return result.setMessage("执行数据导出流程异常: " + e.getMessage());
        }
    }
} 