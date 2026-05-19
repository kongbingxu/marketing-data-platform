package com.br.marketing.app.rule.flow.business.extraction;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.enums.ThreadPoolNameEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.common.util.regex.RegexUtil;
import com.br.marketing.common.util.thread.ThreadPoolConfig;
import com.br.marketing.domain.extraction.model.entity.config.DataExtraFileConfig;
import com.br.marketing.domain.extraction.model.entity.config.DataExtractionConfig;
import com.br.marketing.infrastructure.db.mapper.TransferFileTaskMapper;
import com.br.marketing.infrastructure.db.po.DataExportTaskPO;
import com.br.marketing.infrastructure.db.po.TransferFileTaskPO;
import com.br.marketing.infrastructure.enums.DataSourceEnum;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.br.marketing.infrastructure.service.business.dynamic.impl.PlaceHolderProcessor;
import com.br.marketing.infrastructure.service.business.extra.CommonExtraDataToFileService;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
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
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.stream.Collectors;

@Data
@Slf4j
public class DataExtractionFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【DataExtractionFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

    @Resource
    @IceIgnore
    private TransferFileTaskMapper transferFileTaskMapper;

    @Resource
    @IceIgnore
    private CommonExtraDataToFileService commonExtraDataToFileService;

    @Resource
    @IceIgnore
    private PlaceHolderProcessor placeHolderProcessor;


    @Resource
    @IceIgnore
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    @IceIgnore
    private MarketingCommonConfig marketingCommonConfig;

    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            DataExtractionConfig config = conditionFactory.applyAndValidate(condition, DataExtractionConfig.class);

            // enhanceParams
            if (!enhanceParams(config, roam)) {
                log.warn(TITLE + "参数校验不正确");
                return false;
            }

            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            // applyPlaceholder
            String applySqlContent = placeHolderProcessor.applyPlaceholder(config.getSqlContent(), context.getContext());
            config.setSqlContent(applySqlContent);

            // loopProcess
            String apiCode = StringUtils.defaultString(roam.get("custApiCode"), config.getApiCode());
            String filePath = mrpCommonConfig.getMrpExtraDataToFileLocalPathPrefix().concat(apiCode).concat("/")
                    .concat(LocalDate.now().toString().replace("-","")).concat("/");
            roam.put("apiCode", apiCode);
            roam.put("filePath", filePath);
            config.setFilePath(filePath);

            String dataSource = roam.get("dataSource").toString();
            String traceId = String.valueOf(roam.get(RomaContextConstants.TRACE_ID));
            Result<Long> loopResult = loopProcess(traceId, config, dataSource);
            if(loopResult == null || !loopResult.isSuccess()){
                return false;
            }
            Long dataExtractionTotal = loopResult.getData();

            // addTransferFileTask
            DataExportTaskPO extraFileTaskActionPO = (DataExportTaskPO) roam.get("dataExportTaskPO");

            TransferFileTaskPO transferFileTaskPO =
                    commonExtraDataToFileService.saveTransferFileTask(extraFileTaskActionPO, dataExtractionTotal,
                            dataSource, apiCode, filePath);
            roam.put("transferFileTaskPO", transferFileTaskPO);

            String resultName = config.getResultName();
            roam.put(resultName, dataExtractionTotal);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXTRA_DATA_TO_FILE.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(DataExtractionConfig config, IceRoam roam) throws ParamsCheckException {
        // contextItems
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            config.setContextItems(new ArrayList<>());
        }
        String apiCode = config.getApiCode();
        String sqlContent = config.getSqlContent();
        String dataSource = roam.get("dataSource").toString();
        String taskName = roam.get("taskName").toString();

        if(StringUtils.isBlank(apiCode)|| StringUtils.isBlank(sqlContent)){
            return false;
        }
        Map<String, Object> sqlQueryConditio = config.getSqlQueryConditio();
        List<String> listLike = config.getListLike();
        String queryCondition = roam.get("queryCondition").toString();
        if (DataSourceEnum.MARKETING_LINK.getSourceCode().equals(dataSource)) {
            sqlContent = getLinnkFinalSql(sqlContent,sqlQueryConditio, taskName);
        } else {
            sqlContent = getFinalSql(sqlContent, sqlQueryConditio, queryCondition, listLike);
        }

        String sqlGroupConditio = config.getSqlGroupConditio();

        if (StringUtils.isNotEmpty(sqlGroupConditio)) {
            sqlContent += sqlGroupConditio;
        }

        // sqlContent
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
        config.setSqlContent(sqlContent);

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


        // fileName
        String fileNameConfig = config.getFileName();
        if(StringUtils.isBlank(fileNameConfig)){
            if(StringUtils.isEmpty(roam.get("fileNameTemplate"))){
                log.warn(TITLE + "fileName不能为空");
                return false;
            }
            config.setFileName(String.valueOf(roam.get("fileNameTemplate")));
            roam.put("fileName", String.valueOf(roam.get("fileNameTemplate")));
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

    private Result<Long> loopProcess(String traceId, DataExtractionConfig dataExtractionConfig, String dataSource) {
        Result<Long> result = new Result().failure();
        Writer writer = null;
        try {
            Integer pageSize = dataExtractionConfig.getPageSize();
            String sqlContent = dataExtractionConfig.getSqlContent();
            String filePath = dataExtractionConfig.getFilePath();
            String fileName = dataExtractionConfig.getFileName();
            ThreadPoolConfig processPoolConfig = dataExtractionConfig.getProcessPoolConfig();
            Integer coreSize = processPoolConfig.getCoreSize();
            Integer maxSize = processPoolConfig.getMaxSize();
            List<Map<String, String>> tableHeaderList = dataExtractionConfig.getTableHeader();
            DataExtraFileConfig dataExtraFileConfig = new DataExtraFileConfig();
            dataExtraFileConfig.setContextItems(dataExtractionConfig.getContextItems());
            dataExtraFileConfig.setSqlContent(dataExtractionConfig.getSqlContent());
            dataExtraFileConfig.setPageSize(dataExtractionConfig.getPageSize());
            dataExtraFileConfig.setFilePath(dataExtractionConfig.getFilePath());
            dataExtraFileConfig.setFileName(dataExtractionConfig.getFileName());
            dataExtraFileConfig.setTableHeader(dataExtractionConfig.getTableHeader());
            dataExtraFileConfig.setTableHeaderExtend(dataExtractionConfig.getTableHeaderExtend());
            dataExtraFileConfig.setSubScene(dataExtractionConfig.getSubScene());
            dataExtraFileConfig.setProcessPoolConfig(dataExtractionConfig.getProcessPoolConfig());
            dataExtraFileConfig.setResultName(dataExtractionConfig.getResultName());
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

            if (DataSourceEnum.MARKETING_LINK.getSourceCode().equals(dataSource)) {
                final List<Map<String, Object>> pageList = mrpCommonDynamicDbService.marketingLinkDataByPageAndIndexId(sqlContent);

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
            } else {
                // loop query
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

            Long dataExtractionSum = 0L;
            for (Long total :resultList) {
                dataExtractionSum += total;
            }

            shutdownThreadPool(processPool);

            return new Result().success().setDate(dataExtractionSum);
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

    private Result process(String traceId, List<Map<String, Object>> pageList, Writer writer, DataExtraFileConfig dataExtractionConfig) {
        Result result = new Result().failure();
        try {
            String subScene = dataExtractionConfig.getSubScene();

            IceRoam roam = new IceRoam();
            roam.put(RomaContextConstants.TRACE_ID, traceId);
            roam.put(RomaContextConstants.EXTRA_DATA_LIST, pageList);
            roam.put(RomaContextConstants.FILE_WRITER, writer);
            roam.put(RomaContextConstants.DATA_EXTRA_FILE_CONFIG, dataExtractionConfig);

            IcePack pack = new IcePack();
            pack.setScene(subScene);
            pack.setRoam(roam);

            Ice.syncProcess(pack);

            Result processResult = (Result) roam.get(RomaContextConstants.PUSH_RESULT);
            if(processResult == null || !processResult.isSuccess() || processResult.getData()==null){
                return result;
            }
            Long dataExtractionTotal= (Long) processResult.getData();
            return result.success().setDate(dataExtractionTotal);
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

    private String getFinalSql(String sqlContent, Map<String, Object> sqlQueryConditioMap, String queryCondition, List<String> listLike) {
        // 处理条件
        Map<String, Object> queryConditionMap = JSONObject.parseObject(queryCondition, Map.class);

        // 组装 WHERE 条件
        StringBuilder whereClause = new StringBuilder();
        if (!CollectionUtils.isEmpty(sqlQueryConditioMap) && !CollectionUtils.isEmpty(queryConditionMap)) {
            List<String> conditions = new ArrayList<>();
            for (Map.Entry<String, Object> entry : sqlQueryConditioMap.entrySet()) {
                String field = entry.getKey();
                String operator = String.valueOf(entry.getValue());
                Object value = queryConditionMap.get(field);

                // 新增：如果field为search，遍历listLike生成or连接的like条件
                if ("search".equals(field)) {
                    if (!CollectionUtils.isEmpty(listLike) && value != null) {
                        List<String> likeConds = new ArrayList<>();
                        for (String likeField : listLike) {
                            likeConds.add(String.format("%s like concat('%%', '%s', '%%')", likeField, value));
                        }
                        String condition = "(" + String.join(" or ", likeConds) + ")";
                        conditions.add(condition);
                    }
                    continue;
                }


                if (value != null) {
                    String condition;
                    switch (operator.toLowerCase()) {
                        case "like":
                            condition = String.format("%s LIKE '%%%s%%'", field, value);
                            break;
                        case "in":
                            if (value instanceof List) {
                                List<?> values = (List<?>) value;
                                String inValues = values.stream()
                                        .map(v -> "'" + v + "'")
                                        .collect(Collectors.joining(","));
                                condition = String.format("%s IN (%s)", field, inValues);
                            } else {
                                if ("clue_push_channel".equals(field)) {
                                    value = getValueByKey(value.toString()).get(0);
                                }
                                condition = String.format("%s = '%s'", field, value);
                            }
                            break;
                        case "between":
                            if (value instanceof List && ((List<?>) value).size() == 2) {
                                List<?> values = (List<?>) value;
                                condition = String.format("%s BETWEEN '%s' AND '%s'",
                                        field, values.get(0), values.get(1));
                            } else {
                                condition = String.format("%s = '%s'", field, value);
                            }
                            break;
                        default:
                            condition = String.format("%s %s '%s'", field, operator, value);
                    }
                    conditions.add(condition);
                }
            }
            if (!conditions.isEmpty()) {
                whereClause.append(String.join(" AND ", conditions));
            }
        }

        // 如果没有任何条件，添加默认条件 1=1
        if (whereClause.length() == 0) {
            whereClause.append(" 1=1");
        }

        sqlContent += whereClause.toString();
        return sqlContent;
    }

    private String getLinnkFinalSql(String sqlContent, Map<String, Object> sqlQueryConditioMap, String taskName) {

        // 组装 WHERE 条件
        StringBuilder whereClause = new StringBuilder();
        if (!StringUtils.isEmpty(taskName)) {
            List<String> conditions = new ArrayList<>();
            for (Map.Entry<String, Object> entry : sqlQueryConditioMap.entrySet()) {
                String field = entry.getKey();
                String operator = String.valueOf(entry.getValue());
                Object value = taskName;

                if (value != null) {
                    String condition;
                    switch (operator.toLowerCase()) {
                        case "like":
                            condition = String.format("%s LIKE '%%%s%%'", field, value);
                            break;
                        case "in":
                            if (value instanceof List) {
                                List<?> values = (List<?>) value;
                                String inValues = values.stream()
                                        .map(v -> "'" + v + "'")
                                        .collect(Collectors.joining(","));
                                condition = String.format("%s IN (%s)", field, inValues);
                            } else {
                                condition = String.format("%s = '%s'", field, value);
                            }
                            break;
                        case "between":
                            if (value instanceof List && ((List<?>) value).size() == 2) {
                                List<?> values = (List<?>) value;
                                condition = String.format("%s BETWEEN '%s' AND '%s'",
                                        field, values.get(0), values.get(1));
                            } else {
                                condition = String.format("%s = '%s'", field, value);
                            }
                            break;
                        default:
                            condition = String.format("%s %s '%s'", field, operator, value);
                    }
                    conditions.add(condition);
                }
            }
            if (!conditions.isEmpty()) {
                whereClause.append(String.join(" AND ", conditions));
            }
        }

        // 如果没有任何条件，添加默认条件 1=1
        if (whereClause.length() == 0) {
            whereClause.append(" 1=1");
        }

        sqlContent += whereClause.toString();
        return sqlContent;
    }


    public List<String>  getValueByKey(String key) {
        try {
            Map<String, Object> carClueApiCodeMapping = marketingCommonConfig.getCarClueApiCodeMapping();
            Map<String, List> channel = (Map<String, List>) carClueApiCodeMapping.get("channel");
            if (ObjectUtil.isEmpty(channel)) {
                log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXTRA_DATA_TO_FILE.getCode(),
                        "渠道不存在！"));
            }
            List<String> carClueApiCodes = channel.get(key);
            return ObjectUtil.isNotEmpty(carClueApiCodes) ? carClueApiCodes : new ArrayList<>();
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXTRA_DATA_TO_FILE.getCode(),
                    "获取推送渠道映射失败！错误信息：" + e.getMessage()), e);
            return new ArrayList<>();
        }
    }
}