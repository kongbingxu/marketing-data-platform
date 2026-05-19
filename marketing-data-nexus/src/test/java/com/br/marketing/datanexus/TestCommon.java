package com.br.marketing.datanexus;


import com.alibaba.fastjson.JSON;
import com.br.common.encryption.Sha256Util;
import com.br.common.util.BrCipherMaker;
import com.br.common.util.BrExecutors;
import com.br.marketing.common.util.DateHelper;
import com.br.marketing.infrastructure.db.mapper.MarketingDataValidConfigMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingTransferSyncMapper;
import com.br.marketing.infrastructure.db.mapper.TransferFileTaskMapper;
import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import com.br.marketing.infrastructure.db.po.MarketingTransferSyncPO;
import com.br.marketing.infrastructure.service.TransferFileTask;
import com.br.marketing.infrastructure.service.grpc.RpcClientProxy;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import org.apache.commons.lang3.StringUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;


@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
public class TestCommon {

    @Autowired
    MarketingCommonConfig marketingCommonConfig;

    @Autowired
    RedisClient redisClient;

    protected final static Logger log = LoggerFactory.getLogger(TestCommon.class);

    @Resource
    private MarketingDataValidConfigMapper marketingDataValidConfigMapper;

    @Resource
    private SyncDataValidityPeriodService validityPeriodService;

    @Resource
    private MarketingTransferSyncMapper marketingTransferSyncUserMapper;

    @Resource
    private TransferFileTaskMapper transferFileTaskMapper;

    @Test
    public void testAll() {
        testSpeed();
        testRedis();
        testGrpc();
    }

    @Test
    public void testSpeed() {
        System.out.println("输出apiLogMark" + marketingCommonConfig.getApiLogMark());
    }

    @Test
    public void testRedis() {
        redisClient.set("data:nexus", "1");
        System.out.println("输出redis" + redisClient.get("data:nexus"));
        redisClient.del("data:nexus");
        System.out.println("删除redis" + (StringUtils.isBlank(redisClient.get("data:nexus"))
                ? "不存在" : redisClient.get("data:nexus")));
    }

    @Test
    public void testGrpc() {
        String decode = RpcClientProxy
                .decode("f562a6157930256cd4e2271faca12022"
                , "cell", "md5", "");
        System.out.println("解密手机号" + decode);
    }


    public String isMyParam(String apiCode, String jobParameter) {
        if (jobParameter.contains(apiCode)) {
            String[] split = jobParameter.split(";");
            for (String s : split) {
                if (s.contains(apiCode)) {
                    return s.split("#")[1];
                }
            }
        }
        return "";
    }

    public String getPath() {
        String nfsPath = marketingCommonConfig.getNfsPath();
        return StringUtils.isBlank(nfsPath) ? "/opt/data/inloan/download/marketing/" : nfsPath;
    }

    private final static String TABLE_HEADER_CUFUJIE = "apicode,taskid,groupType,cust_num,cell,is_turn,is_black" +
            ",clc_usr_lst_app_sta_tim,clc_usr_lst_non_dcp_trs_tim,off_usr_lst_ord_tim_all,clc_usr_avl_lmt_lv0" +
            ",clc_usr_adt_lmt_lv0,createtime,clc_usr_lst_ord_tim_all_wizard,clc_usr_adt_lmt_fst_all,clc_usr_lst_adt_apy_tim_hvy";

    @Test
    public void testValidity(){
        TransferFileTask transferFileTask = new TransferFileTask();
        transferFileTask.setApiCode("7410799");
        String myParam = "7410799#2024-05-16";
        String dd = isMyParam("7410799", myParam);
        transferFileTask.setStartDate(dd);
        String apiCode = transferFileTask.getApiCode();
        String recordDate = transferFileTask.getStartDate();
        boolean isParam = StringUtils.isNotBlank(dd);
        String dateyyyymmddStr = isParam ? dd.replace("-", "") : LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        transferFileTask.setFileName(String.format("%s_cufujie_%s.txt", apiCode, dateyyyymmddStr));
        log.warn("数禾促复借转化数据提取-开始写入文件,apiCode ={}", transferFileTask.getApiCode());
        String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String descPath = getPath().concat("transferToFile/").concat(apiCode).concat("/").concat(date).concat("/");
        File writeDic = new File(descPath);
        if (!writeDic.exists()) {
            writeDic.mkdirs();
        }
        String fileAllPath = descPath.concat(transferFileTask.getFileName());
        transferFileTask.setFilePath(descPath);
        File file = new File(fileAllPath);
        try (Writer fw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));) {
            fw.append(TABLE_HEADER_CUFUJIE);
            fw.append("\r\n");
            writeShuHeCuFuJieTransferToFile(fw,apiCode,transferFileTask, recordDate);
        } catch (Exception ex) {
            log.error(ex.getMessage());
        }
    }

    final static DateTimeFormatter YYYYMMDDSHORTLINE = DateTimeFormatter.ofPattern(DateHelper.LINE_DATE_FORMAT);


    public void writeShuHeCuFuJieTransferToFile(Writer fw, String apiCode, TransferFileTask transferFileTask, String requestDate) {
        Long start = System.currentTimeMillis();
        String tcId = "792";
        Integer page = 0;
        Boolean mark = Boolean.TRUE;
        AtomicInteger totalSize = new AtomicInteger(0);
        long timeout = 5L;
        LocalDate localDate = LocalDate.parse(requestDate, YYYYMMDDSHORTLINE).minusDays(1L);
        String yesterday = localDate.toString();
        LocalDate startDate = localDate.minusDays(30);
        LocalDate endDate = localDate;
        LocalDate today = LocalDate.parse(requestDate, YYYYMMDDSHORTLINE);
        ThreadPoolExecutor threadPool = BrExecutors.getThreadPool(100, 100);
        List<MarketingDataValidConfigPO> validityDataByApiCode = marketingDataValidConfigMapper.getValidityDataByApiCode(apiCode, yesterday);
        if (validityDataByApiCode.size() <= 0){
            log.warn("列表可能为空");
            mark = Boolean.FALSE;
        }
        Optional<MarketingDataValidConfigPO> minDateConfig = validityDataByApiCode.stream()
                .min(Comparator.comparing(MarketingDataValidConfigPO::getValidStartDate));
        if (minDateConfig.isPresent()) {
            startDate = LocalDate.parse(minDateConfig.get().getValidStartDate(), YYYYMMDDSHORTLINE);
        } else {
            log.warn("列表为空，无法获取最小的startDate");
        }
        Optional<MarketingDataValidConfigPO> maxDateConfig = validityDataByApiCode.stream()
                .max(Comparator.comparing(MarketingDataValidConfigPO::getValidEndDate));
        if (maxDateConfig.isPresent()) {
            endDate = LocalDate.parse(maxDateConfig.get().getValidEndDate(), YYYYMMDDSHORTLINE);
            if (endDate.isBefore(today) || endDate.isEqual(today)){
                endDate = today.plusDays(1);
            }
        } else {
            log.warn("列表为空，无法获取最大的ValidEndDate");
        }

        MarketingTransferSyncPO syncUser = new MarketingTransferSyncPO();
        syncUser.setCid(tcId);
        syncUser.setApiCode(apiCode);
        Integer pageSize = 2000;
        while (mark) {
            List<MarketingTransferSyncPO> transferData = marketingTransferSyncUserMapper
                    .getTransferByStartAndEndDate(syncUser, startDate.toString(), endDate.toString(), null, page * pageSize, pageSize);
            if (CollectionUtils.isEmpty(transferData)) {
                break;
            }
            page++;
            Set<String> set = transferData.stream().map(MarketingTransferSyncPO::getCustNum).collect(Collectors.toSet());
            //判断转化数据是否在有效期内
            Map<String, SyncUserValidityPeriodsBO> validityPeriodsByCustNum = validityPeriodService
                    .getValidityPeriodsByCustNum(set, apiCode, yesterday);
            threadPool.submit(() -> {
                for (MarketingTransferSyncPO transferFilterData : transferData) {
                    String custNum = transferFilterData.getCustNum();
                    String cell = "";
                    String taskId = "";
                    String isTurn = "";
                    String isBlack = "";
                    String clcUsrLstAppStaTim = "";
                    String clcUsrLstNonCcpTrsTim = "";
                    String offUsrLstOrdTimAll = "";
                    String clcUsrAvlLmtLv0 = "";
                    String clcUsrAdtLmtLv0 = "";
                    String clcUsrLstOrdTimAllWizard = "";
                    String clcUsrAdtLmtFstAll = "";
                    String clcUsrLstAdtApyTimHvy = "";

                    SyncUserValidityPeriodsBO boMap = validityPeriodsByCustNum.get(custNum);
                    if (boMap == null) {
                        log.warn("{}不满足案件编号“有效期内”条件", custNum);
                        continue;
                    }
                    if (StringUtils.isNotEmpty(transferFilterData.getReserveField1())) {
                        taskId = JSON.parseObject(transferFilterData.getReserveField1()).getString("taskId");
                        String cellLog = JSON.parseObject(transferFilterData.getReserveField1()).getString("cell");
                        cell = Sha256Util.getSHA256Encrypt(BrCipherMaker.getInstance().decode(cellLog));
                        isTurn = JSON.parseObject(transferFilterData.getReserveField1()).getString("is_turn");
                        isBlack = JSON.parseObject(transferFilterData.getReserveField1()).getString("is_black");
                        clcUsrLstAppStaTim = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_lst_app_sta_tim");
                        clcUsrLstNonCcpTrsTim = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_lst_non_dcp_trs_tim");
                        offUsrLstOrdTimAll = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("off_usr_lst_ord_tim_all");
                        clcUsrAvlLmtLv0 = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_avl_lmt_lv0");
                        clcUsrAdtLmtLv0 = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_adt_lmt_lv0");
                        clcUsrLstOrdTimAllWizard = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_lst_ord_tim_all_wizard");
                        clcUsrAdtLmtFstAll = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_adt_lmt_fst_all");
                        clcUsrLstAdtApyTimHvy = JSON.parseObject(transferFilterData.getReserveField1())
                                .getString("clc_usr_lst_adt_apy_tim_hvy");
                    }
                    taskId = StringUtils.isNotEmpty(taskId) ? taskId : "";
                    String userType = StringUtils.isNotEmpty(transferFilterData.getUserType()) ? transferFilterData.getUserType() : "";
                    custNum = StringUtils.isNotEmpty(transferFilterData.getCustNum()) ? transferFilterData.getCustNum() : "";
                    cell = StringUtils.isNotEmpty(cell) ? cell : "";
                    isTurn = StringUtils.isNotEmpty(isTurn) ? isTurn : "";
                    isBlack = StringUtils.isNotEmpty(isBlack) ? isBlack : "";
                    clcUsrLstAppStaTim = StringUtils.isNotEmpty(clcUsrLstAppStaTim) ? clcUsrLstAppStaTim : "";
                    clcUsrLstNonCcpTrsTim = StringUtils.isNotEmpty(clcUsrLstNonCcpTrsTim) ? clcUsrLstNonCcpTrsTim : "";
                    offUsrLstOrdTimAll = StringUtils.isNotEmpty(offUsrLstOrdTimAll) ? offUsrLstOrdTimAll : "";
                    clcUsrAvlLmtLv0 = StringUtils.isNotEmpty(clcUsrAvlLmtLv0) ? clcUsrAvlLmtLv0 : "";
                    clcUsrAdtLmtLv0 = StringUtils.isNotEmpty(clcUsrAdtLmtLv0) ? clcUsrAdtLmtLv0 : "";
                    String createTime = StringUtils.isNotEmpty(transferFilterData.getCreateTime().toString())
                            ? transferFilterData.getCreateTime().toString() : "";
                    clcUsrLstOrdTimAllWizard = StringUtils.isNotEmpty(clcUsrLstOrdTimAllWizard) ? clcUsrLstOrdTimAllWizard : "";
                    clcUsrAdtLmtFstAll = StringUtils.isNotEmpty(clcUsrAdtLmtFstAll) ? clcUsrAdtLmtFstAll : "";
                    clcUsrLstAdtApyTimHvy = StringUtils.isNotEmpty(clcUsrLstAdtApyTimHvy) ? clcUsrLstAdtApyTimHvy : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append(transferFilterData.getApiCode().concat(","))
                            .append(taskId.concat(","))
                            .append(userType.concat(","))
                            .append(custNum.concat(","))
                            .append(cell.concat(","))
                            .append(isTurn.concat(","))
                            .append(isBlack.concat(","))
                            .append(clcUsrLstAppStaTim.concat(","))
                            .append(clcUsrLstNonCcpTrsTim.concat(","))
                            .append(offUsrLstOrdTimAll.concat(","))
                            .append(clcUsrAvlLmtLv0.concat(","))
                            .append(clcUsrAdtLmtLv0.concat(","))
                            .append(createTime.concat(","))
                            .append(clcUsrLstOrdTimAllWizard.concat(","))
                            .append(clcUsrAdtLmtFstAll.concat(","))
                            .append(clcUsrLstAdtApyTimHvy)
                            .append("\r\n");
                    try {
                        fw.append(sb.toString());
                        totalSize.incrementAndGet();
                    } catch (IOException e) {
                        log.error(e.getMessage(), e);
                    }
                }
            });

        }
        threadPool.shutdown();

        try {
            while (!threadPool.awaitTermination(timeout, TimeUnit.SECONDS)) {
                if (log.isInfoEnabled()) {
                    long taskCount = threadPool.getTaskCount();
                    long completedTaskCount = threadPool.getCompletedTaskCount();
                    log.info("数禾促复借转化数据提取写入文件大约总任务数：{}；大约已完成任务数：{}；大约剩余任务数：{}"
                            , taskCount, completedTaskCount, taskCount - completedTaskCount);
                }
            }
            saveUpdateTask(transferFileTask, totalSize.intValue());
            log.warn("数禾促复借转化数据提取-本地文件生成成功,apiCode = {},time = {}ms,total = {}"
                    , apiCode, System.currentTimeMillis() - start, totalSize.intValue());
        } catch (InterruptedException e) {
            log.error("数禾促复借转化数据提取-本地文件生成失败！" , e);
            threadPool.shutdownNow();
            Thread.currentThread().interrupt();
            transferFileTaskMapper.deleteById(transferFileTask.getId());
        }

    }

    private void saveUpdateTask(TransferFileTask transferFileTask, int totalSize) {
        TransferFileTask task = new TransferFileTask();
        task.setId(transferFileTask.getId());
        task.setFileName(transferFileTask.getFileName());
        task.setFilePath(transferFileTask.getFilePath());
        task.setStatus(2);
        task.setTaskNumber(totalSize);
        task.setUpdateTime(new Date());
        transferFileTaskMapper.updateByPrimaryKeySelective(task);
    }



}
