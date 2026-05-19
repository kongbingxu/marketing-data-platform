package com.br.marketing.app.dispacher.handler;

import com.alibaba.fastjson.JSONObject;
import com.br.common.util.BrExecutors;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.DataExtraFileConfig;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
@Slf4j
public class LoopConditionActionHandler implements ProcessActionHandler{

    @Resource
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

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

    private Result loopQuery(ActionContext actionContext) {
        Result result = new Result().failure();
        FileWriter writer = null;
        try {
            String content = actionContext.getContent();
            Map<String, Object> contentMap = JSONObject.parseObject(content, Map.class);
            DataExtraFileConfig dataExtraFileConfig = JSONObject.parseObject(content, DataExtraFileConfig.class);

            Integer pageSize = dataExtraFileConfig.getPageSize();
            String sqlContent = dataExtraFileConfig.getSqlContent();
            String filePath = dataExtraFileConfig.getFilePath();
            List<Map<String, String>> tableHeaderList = dataExtraFileConfig.getTableHeader();

            // futureList
            ThreadPoolExecutor processPool = BrExecutors.getThreadPool(12, 12);
            List<Future<Result<Integer>>> futureList = new ArrayList<>();

            Long indexId = null;
            writer = new FileWriter(filePath);
            List<String> keyList = new ArrayList<>();
            for(Map<String, String> headMap : tableHeaderList){
                Set<String> keySet = headMap.keySet();
                for(String key : keySet){
                    keyList.add(key);
                }
            }
            String tableHeader = keyList.stream().map(String::valueOf).collect(Collectors.joining(","));
            writer.append(tableHeader);
            writer.append("\r\n");
            while (true) {
                final List<Map<String, Object>> pageList = mrpCommonDynamicDbService.queryByPageAndIndexId(sqlContent, indexId, pageSize);
                if (CollectionUtils.isEmpty(pageList)) {
                    break;
                }

                indexId = (Long) pageList.get(pageList.size() - 1).get("id");

                log.warn("loopQuery, 加入processPool");
                FileWriter finalWriter = writer;
                futureList.add(CompletableFuture.supplyAsync(() -> process(actionContext, contentMap, pageList, finalWriter, dataExtraFileConfig), processPool));
            }

            CompletableFuture.allOf(futureList.toArray(new CompletableFuture[0])).join();
            shutdownThreadPool(processPool);

            return new Result().success();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }

    private Result process(ActionContext actionContext, Map<String, Object> contentMap
            , List<Map<String, Object>> pageList, FileWriter writer, DataExtraFileConfig dataExtraFileConfig){
        Result result = new Result().failure();
        try {
            String traceId = actionContext.getTraceId();
            String scene = actionContext.getScene();

            IceRoam roam = new IceRoam();
            roam.put(RomaContextConstants.TRACE_ID, traceId);
            roam.put(RomaContextConstants.CONTENT, contentMap);
            roam.put(RomaContextConstants.FILE_WRITER, writer);
            roam.put(RomaContextConstants.DATA_EXTRA_FILE_CONFIG, dataExtraFileConfig);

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
