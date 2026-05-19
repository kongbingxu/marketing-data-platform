package com.br.marketing.scheduler.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.util.StringUtils;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.db.mapper.ExtraFileTaskMapper;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskActionPO;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskPO;
import com.br.marketing.infrastructure.service.redis.client.MarketingRedisClient;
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

/**
 * @Description ExtraDataToFileService
 * @Author LiXiang
 * @Date 2024-09-02
 */
@Service
@Slf4j
public class ExtraDataToFileService {

    private final static String TITLE = "【ExtraDataToFileService】";

    @Resource
    private ExtraFileTaskMapper extraFileTaskMapper;

    @Resource
    private MarketingRedisClient marketingRedisClient;

    @Resource
    private ExtraFileTaskActionManager extraFileTaskActionManager;

    public Result action(String actionDate) {
        Result result = new Result().failure();

        // query extraTaskPOList
        String curLocalTime = LocalTime.now().toString();
        LambdaQueryWrapper<ExtraFileTaskPO> wrapper = new LambdaQueryWrapper();
        wrapper.le(ExtraFileTaskPO::getExtraTime, curLocalTime)
                .eq(ExtraFileTaskPO::getDeleteFlag, 0)
                .orderByAsc(ExtraFileTaskPO::getId);
        List<ExtraFileTaskPO> extraFileTaskPOList = extraFileTaskMapper.selectList(wrapper);
        if(CollectionUtils.isEmpty(extraFileTaskPOList)){
            return result.success();
        }

        for (ExtraFileTaskPO extraFileTaskPO : extraFileTaskPOList) {
            processTask(extraFileTaskPO, actionDate);
        }
        return result.success();
    }

    private Result processTask(ExtraFileTaskPO extraFileTaskPO, String actionDate){
        Result result = new Result().failure();

        Long taskId = extraFileTaskPO.getId();
        String keyPrefix = RedisKeyConstant.EXTRA_DATA_TO_FILE_LOCK;
        String key = keyPrefix.concat("_" + taskId);
        log.info(TITLE + "key: {}", key);
        String lockValue = UUID.randomUUID().toString();
        try {
            // acquire lock
            boolean acquire = marketingRedisClient.lock(key, lockValue, 600000L);
            if (!acquire) {
                log.warn(TITLE + "获取锁失败, {}", taskId);
                return result;
            }
            log.warn(TITLE + "获取锁成功, {}", taskId);

            // action
            ExtraFileTaskActionPO action = extraFileTaskActionManager.getAction(taskId, actionDate);
            if (action != null) {
                Integer actionStatus = action.getActionStatus();
                log.warn(TITLE+"任务执行记录已存在, taskId:{}, actionDate:{}, actionStatus:{}", taskId, actionDate, actionStatus);
                return result.success();
            }

            action = extraFileTaskActionManager.saveAction(extraFileTaskPO, actionDate);
            if (action.getId() == null) {
                log.warn(TITLE+ "新增失败, taskId:{}, actionDate:{}", taskId, actionDate);
                return result.failure();
            }

            // callProcess
            Result callResult = callProcess(extraFileTaskPO, action, actionDate);

            if (callResult!=null && callResult.isSuccess()){
                extraFileTaskActionManager.updateActionStatus(action.getId(), 2);
                log.warn(TITLE+"今日更新成功, taskId:{}, actionDate:{}", taskId, actionDate);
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

    private Result callProcess(ExtraFileTaskPO extraFileTaskPO, ExtraFileTaskActionPO extraFileTaskActionPO, String actionDate){
        Result result = new Result().failure();
        try {
            Long extraTaskId = extraFileTaskPO.getId();
            String apiCode = extraFileTaskPO.getApiCode();
            String filePath = extraFileTaskActionPO.getFilePath();
            String fileName = extraFileTaskActionPO.getFileName();
            String fileFullPath = filePath.concat(fileName);
            String taskRule = extraFileTaskPO.getTaskRule();
            if(StringUtils.isEmpty(taskRule)){
                return result;
            }
            JSONObject jo = JSONObject.parseObject(taskRule);
            if(jo == null){
                return result;
            }
            String extraScene = jo.getString("extraScene");
            if(StringUtils.isEmpty(extraScene)){
                return result;
            }

            IceRoam roam = new IceRoam();
            roam.put("apiCode", apiCode);
            roam.put("filePath", filePath);
            roam.put("fileName", fileName);
            roam.put("fileFullPath", fileFullPath);
            roam.put("extraTaskId", extraTaskId);
            roam.put("actionDate", actionDate);
            roam.put("extraFileTaskActionPO", extraFileTaskActionPO);

            IcePack pack = new IcePack();
            pack.setScene(extraScene);
            pack.setRoam(roam);

            log.warn(TITLE+"MRP流程执行开始, extraTaskId:{}, actionDate:{}", extraTaskId, actionDate);
            Ice.syncProcess(pack);
            log.warn(TITLE+"MRP流程执行结束, extraTaskId:{}, actionDate:{}", extraTaskId, actionDate);

            return result.success();
        } catch (Exception e) {
            log.error(TITLE+"callProcess error", e);
            return result;
        }
    }

}
