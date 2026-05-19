package com.br.marketing.app.rule.flow.business.extrafile;

import cn.hutool.core.util.ObjectUtil;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.enums.ThreadPoolNameEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.common.util.regex.RegexUtil;
import com.br.marketing.common.util.thread.ThreadPoolConfig;
import com.br.marketing.domain.extraction.model.entity.config.DynaRangeDataExtraFileConfig;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskActionPO;
import com.br.marketing.infrastructure.db.po.TransferFileTaskPO;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.br.marketing.infrastructure.service.business.dynamic.impl.PlaceHolderProcessor;
import com.br.marketing.infrastructure.service.business.extra.CommonExtraDataToFileService;
import com.ice.core.Ice;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import com.middleheaven.tpdynamicmetric.executor.TpDynamicExecutor;
import com.middleheaven.tpdynamicmetric.executor.TpDynamicExecutorFactory;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.stream.Collectors;

@Data
@Slf4j
public class DynaRangeExtraDataToFileFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【DynaRangeExtraDataToFileFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

    @Resource
    @IceIgnore
    private CommonExtraDataToFileService commonExtraDataToFileService;

    @Resource
    @IceIgnore
    private PlaceHolderProcessor placeHolderProcessor;

    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            DynaRangeDataExtraFileConfig config = conditionFactory.applyAndValidate(condition, DynaRangeDataExtraFileConfig.class);

            // enhanceParams
            if (!enhanceParams(config, roam)) {
                log.warn(TITLE + "参数校验不正确");
                return false;
            }

            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            // applyPlaceholder
            String applySqlContent = placeHolderProcessor.applyPlaceholder(config.getSqlContent(), context.getContext());

            List<String> idConfig = config.getIdConfig();
            Map<String, Long> idMap = new HashMap<>();
            if (ObjectUtil.isNotEmpty(idConfig)) {
                idMap = (Map<String, Long>) roam.get(idConfig.get(0));
            }
            List<String> effectiveConfig = config.getEffectiveConfig();
            if (ObjectUtil.isNotEmpty(effectiveConfig)) {
                String validStartDate = effectiveConfig.get(0);
                String validEndDate = effectiveConfig.get(1);
                applySqlContent = applySqlContent.replace("${" + validStartDate + "}", roam.get(validStartDate).toString());
                applySqlContent = applySqlContent.replace("${" + validEndDate + "}", roam.get(validEndDate).toString());
            }

            config.setSqlContent(applySqlContent);

            // loopProcess
            String traceId = String.valueOf(roam.get(RomaContextConstants.TRACE_ID));

            Result<Long> loopResult = loopProcess(traceId, config, idMap);
            if(loopResult == null || !loopResult.isSuccess()){
                return false;
            }
            Long dataExtraFileTotal = loopResult.getData();

            // addTransferFileTask
            ExtraFileTaskActionPO extraFileTaskActionPO = (ExtraFileTaskActionPO) roam.get("extraFileTaskActionPO");
            TransferFileTaskPO transferFileTaskPO = commonExtraDataToFileService.addTransferFileTask(extraFileTaskActionPO, dataExtraFileTotal);
            roam.put("transferFileTaskPO", transferFileTaskPO);

            String resultName = config.getResultName();
            roam.put(resultName, dataExtraFileTotal);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(DynaRangeDataExtraFileConfig config, IceRoam roam) {
        // contextItems
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            config.setContextItems(new ArrayList<>());
        }

        // sqlContent
        String sqlContent = config.getSqlContent();
        Matcher matcher1 = RegexUtil.matchWord(sqlContent, "select");
        if(!matcher1.find()) {
            log.warn(TITLE + "sql脚本不包含select");
            return false;
        }
        int startIndex = matcher1.end();
        Matcher matcher2 = RegexUtil.matchWord(sqlContent, "from");
        if(!matcher2.find()) {
            log.warn(TITLE + "sql脚本不包含from");
            return false;
        }
        int endIndex = matcher2.start();

        String validateString = sqlContent.substring(startIndex, endIndex);
        if(!validateString.contains("a.id")){
            log.warn(TITLE + "sql脚本不包含id条件");
            return false;
        }

        // tableHeader
        List<Map<String, String>> tableHeader = config.getTableHeader();
        String tableHeaderExtend = config.getTableHeaderExtend();
        if(!StringUtils.isBlank(tableHeaderExtend)){
            List<Map<String, String>> tableHeaderExtendList = (List<Map<String, String>>) roam.get(tableHeaderExtend);
            if(!CollectionUtils.isEmpty(tableHeaderExtendList)){
                tableHeader.addAll(tableHeaderExtendList);
            }
        }
        config.setTableHeader(tableHeader);

        // pageSize
        Integer pageSize = config.getPageSize();
        if (pageSize == null || pageSize < 0) {
            config.setPageSize(2000);
        }

        // filePath
        String filePathConfig = config.getFilePath();
        if(StringUtils.isBlank(filePathConfig)){
            if(StringUtils.isEmpty(roam.get("filePath"))){
                log.warn(TITLE + "filePath不能为空");
                return false;
            }
            config.setFilePath(String.valueOf(roam.get("filePath")));
        }else {
            roam.put("filePath", filePathConfig);
        }

        // fileName
        String fileNameConfig = config.getFileName();
        if(StringUtils.isBlank(fileNameConfig)){
            if(StringUtils.isEmpty(roam.get("fileName"))){
                log.warn(TITLE + "fileName不能为空");
                return false;
            }
            config.setFileName(String.valueOf(roam.get("fileName")));
        } else{
            roam.put("fileName", fileNameConfig);
        }

        // processPoolConfig
        ThreadPoolConfig processPoolConfig = config.getProcessPoolConfig();
        Integer coreSize = 12;
        Integer maxSize = 12;
        if(processPoolConfig != null){
            if(processPoolConfig.getCoreSize()!=null){
                coreSize = processPoolConfig.getCoreSize();
            }
            if(processPoolConfig.getMaxSize()!=null){
                maxSize = processPoolConfig.getMaxSize();
            }
        }
        processPoolConfig.setCoreSize(coreSize);
        processPoolConfig.setMaxSize(maxSize);
        return true;
    }

    private Result<Long> loopProcess(String traceId, DynaRangeDataExtraFileConfig dataExtraFileConfig, Map<String, Long> idMap) {
        Result<Long> result = new Result().failure();
        Writer writer = null;
        try {
            Integer pageSize = dataExtraFileConfig.getPageSize();
            String sqlContent = dataExtraFileConfig.getSqlContent();
            String filePath = dataExtraFileConfig.getFilePath();
            String fileName = dataExtraFileConfig.getFileName();
            ThreadPoolConfig processPoolConfig = dataExtraFileConfig.getProcessPoolConfig();
            Integer coreSize = processPoolConfig.getCoreSize();
            Integer maxSize = processPoolConfig.getMaxSize();
            List<Map<String, String>> tableHeaderList = dataExtraFileConfig.getTableHeader();

            // futureList
            TpDynamicExecutor processPool = TpDynamicExecutorFactory.getThreadPool(
                    ThreadPoolNameEnum.MRP_EXTRA_DATA_TO_FILE.getName(), coreSize, maxSize);
            List<CompletableFuture<Result>> futureList = new ArrayList<>();
            List<Long> resultList = Collections.synchronizedList(new ArrayList<>(20));

            // tableHeader
            File writeDic = new File(filePath);
            if (!writeDic.exists()) {
                boolean mkdirs = writeDic.mkdirs();
                if (!mkdirs) {
                    log.warn(TITLE + "文件路径创建失败");
                    return result;
                }
            }

            String fileFullPath = filePath.concat(fileName);
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileFullPath), "UTF-8"));
            List<String> keyList = new ArrayList<>();
            for (Map<String, String> headMap : tableHeaderList) {
                Set<String> keySet = headMap.keySet();
                for (String key : keySet) {
                    keyList.add(key);
                }
            }
            String tableHeader = keyList.stream().map(String::valueOf).collect(Collectors.joining(","));
            writer.append(tableHeader);
            writer.append("\r\n");

            // loop query
            if (ObjectUtil.isNotEmpty(idMap)) {
                Long beginId = idMap.get(dataExtraFileConfig.getIdConfig().get(2));
                Long endId = idMap.get(dataExtraFileConfig.getIdConfig().get(1));
                Long middleId;
                Boolean continueFlag = Boolean.TRUE;
                while (continueFlag) {
                    middleId = beginId + pageSize;
                    if (middleId >= endId) {
                        middleId = endId + 1;
                        continueFlag = Boolean.FALSE;
                    }
                    final List<Map<String, Object>> pageList =
                            mrpCommonDynamicDbService.queryByBeginIdAndEndId(sqlContent, beginId, middleId);
                    beginId = middleId;
                    if (CollectionUtils.isEmpty(pageList)) {
                        continue;
                    }
                    log.warn(TITLE + "loopProcess, 加入processPool");
                    log.warn(TITLE + "processPool, coreSize: {}, maxSize: {}", processPool.getCorePoolSize(), processPool.getMaximumPoolSize());
                    Writer finalWriter = writer;
                    futureList.add(CompletableFuture.supplyAsync(() -> process(traceId, pageList, finalWriter, dataExtraFileConfig), processPool)
                            .whenComplete((processResult, throwable) -> {
                                if (processResult == null || !processResult.isSuccess()) {
                                    resultList.add(0L);
                                    return;
                                }
                                resultList.add((Long) processResult.getData());
                                if (throwable != null) {
                                    log.error(TITLE+"completableFuture error:{}", throwable);
                                }
                            })
                    );
                }
            } else {
                Long indexId = null;
                while (true) {
                    final List<Map<String, Object>> pageList = mrpCommonDynamicDbService.queryByPageAndIndexId(sqlContent, indexId, pageSize);
                    if (CollectionUtils.isEmpty(pageList)) {
                        break;
                    }

                    indexId = (Long) pageList.get(pageList.size() - 1).get("id");
                    log.warn(TITLE + "loopProcess, 加入processPool");
                    log.warn(TITLE + "processPool, coreSize: {}, maxSize: {}", processPool.getCorePoolSize(), processPool.getMaximumPoolSize());
                    Writer finalWriter = writer;
                    futureList.add(CompletableFuture.supplyAsync(() -> process(traceId, pageList, finalWriter, dataExtraFileConfig), processPool)
                            .whenComplete((processResult, throwable) -> {
                                if (processResult == null || !processResult.isSuccess()) {
                                    resultList.add(0L);
                                    return;
                                }
                                resultList.add((Long) processResult.getData());
                                if (throwable != null) {
                                    log.error(TITLE+"completableFuture error:{}", throwable);
                                }
                            })
                    );
                }
            }

            CompletableFuture.allOf(futureList.toArray(new CompletableFuture[0])).join();
            log.warn(TITLE + "all process complete");

            Long dataExtraFileSum = 0L;
            for (Long total :resultList) {
                dataExtraFileSum += total;
            }

            shutdownThreadPool(processPool);

            return new Result().success().setDate(dataExtraFileSum);
        } catch (Exception e) {
            log.warn(TITLE + "loopProcess error", e);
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

    private Result process(String traceId, List<Map<String, Object>> pageList, Writer writer, DynaRangeDataExtraFileConfig dataExtraFileConfig) {
        Result result = new Result().failure();
        try {
            String subScene = dataExtraFileConfig.getSubScene();

            IceRoam roam = new IceRoam();
            roam.put(RomaContextConstants.TRACE_ID, traceId);
            roam.put(RomaContextConstants.EXTRA_DATA_LIST, pageList);
            roam.put(RomaContextConstants.FILE_WRITER, writer);
            roam.put(RomaContextConstants.DATA_EXTRA_FILE_CONFIG, dataExtraFileConfig);

            IcePack pack = new IcePack();
            pack.setScene(subScene);
            pack.setRoam(roam);

            Ice.syncProcess(pack);

            Result processResult = (Result) roam.get(RomaContextConstants.PUSH_RESULT);
            if(processResult == null || !processResult.isSuccess() || processResult.getData()==null){
                return result;
            }
            Long dataExtraFileTotal= (Long) processResult.getData();
            return result.success().setDate(dataExtraFileTotal);
        } catch (Exception e) {
            log.error(TITLE+"processData error", e);
            return result;
        }
    }

    public static void shutdownThreadPool(ThreadPoolExecutor executor) {
        log.warn(TITLE+"shutdownThreadPool开始");
        long taskCount = -1;
        executor.shutdown();
        try {
            while (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                long completedTaskCount = executor.getCompletedTaskCount();
                if (taskCount == completedTaskCount) {
                    log.warn(TITLE+"业务线程等待超时");
                    break;
                }
                taskCount = completedTaskCount;
            }
        } catch (InterruptedException e) {
            Thread.interrupted();
        } catch (Throwable e) {
            log.warn(TITLE+"ThreadPoolManager shutdown executor has error : ", e);
        }
        log.warn(TITLE+"shutdownThreadPool结束");
    }
}
