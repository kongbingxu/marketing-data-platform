package com.br.marketing.app.dispacher.handler;

import com.alibaba.fastjson.JSONObject;
import com.br.common.util.BrExecutors;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class LoopPageActionHandler implements ProcessActionHandler{

    @Resource
    MrpCommonDynamicDbService mrpCommonDynamicDbService;

    public Result handle(ActionContext actionContext) {
        Result result = new Result().failure();
        try {
            Result loopResult = loopQuery(actionContext);
            if(loopResult==null || loopResult.isSuccess()){
                return result;
            }
            return result.success();
        } catch (Exception e) {
            log.error("handle error", e);
            return result.failure();
        }
    }

    private Result loopQuery(ActionContext actionContext){
        String content = actionContext.getContent();
        Map<String, Object> contentMap = JSONObject.parseObject(content, Map.class);

        Integer pageSize = Integer.parseInt(String.valueOf(contentMap.get("pageSize")));
        String sqlContent = String.valueOf(contentMap.get("sqlContent"));

        // futureList
        ThreadPoolExecutor processPool = BrExecutors.getThreadPool(12, 12);
        List<Future<Result<Integer>>> futureList = new ArrayList<>();

        Long indexId = null;
        while(true) {
            final List<Map<String, Object>> pageList = mrpCommonDynamicDbService.queryByPageAndIndexId(sqlContent, indexId, pageSize);
            if (CollectionUtils.isEmpty(pageList)) {
                break;
            }

            indexId = (Long) pageList.get(pageList.size() - 1).get("id");

            log.warn("loopQuery, 加入processPool");
            futureList.add(CompletableFuture.supplyAsync(()-> processData(actionContext, contentMap, pageList), processPool));
        }
        CompletableFuture.allOf(futureList.toArray(new CompletableFuture[0])).join();
        shutdownThreadPool(processPool);

        return new Result().success();
    }

    private Result processData(ActionContext actionContext, Map<String, Object> contentMap, List<Map<String, Object>> pageList){
        Result result = new Result().failure();
        try {
            String traceId = actionContext.getTraceId();
            String scene = actionContext.getScene();

            IceRoam roam = new IceRoam();
            roam.put(RomaContextConstants.TRACE_ID, traceId);
            roam.put(RomaContextConstants.CONTENT, contentMap);

            IcePack pack = new IcePack();
            pack.setScene(scene);
            pack.setRoam(roam);

            Ice.syncProcess(pack);
        } catch (Exception e) {
            log.error("loopQuery-processData, error");
            return result;
        }
        return result.success();
    }

    public static void shutdownThreadPool(ThreadPoolExecutor executor) {
        log.warn("shutdownThreadPool开始");
        long taskCount =-1;
        executor.shutdown();
        try {
            while (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                long completedTaskCount = executor.getCompletedTaskCount();
                if (taskCount == completedTaskCount) {
                    log.warn("业务线程等待超时");
                    break;
                }
                taskCount = completedTaskCount;
            }
        } catch (InterruptedException e) {
            Thread.interrupted();
        } catch (Throwable ex) {
            log.warn("ThreadPoolManager shutdown executor has error : ", ex);
        }
        log.warn("shutdownThreadPool结束");
    }
}
