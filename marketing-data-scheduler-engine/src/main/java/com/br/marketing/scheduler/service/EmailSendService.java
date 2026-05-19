package com.br.marketing.scheduler.service;

import com.br.common.util.StringUtils;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.result.Result;
import com.br.marketing.infrastructure.db.po.MarketingEmailTaskPO;
import com.br.marketing.infrastructure.db.po.MarketingEmailTaskRecordPO;
import com.br.marketing.infrastructure.enums.EmailSendStatusEnum;
import com.br.marketing.infrastructure.service.email.EmailTaskService;
import com.br.marketing.infrastructure.service.redis.client.MarketingRedisClient;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * 报表邮件发送服务
 *
 * @Author hang.zhou
 * @Date 2025/8/11
 */
@Service
@Slf4j
public class EmailSendService {

    private static final Logger logger = LoggerFactory.getLogger(EmailSendService.class);

    private static final String TITLE = "【ReportEmailService】";

    @Resource
    private MarketingRedisClient marketingRedisClient;

    @Resource
    private EmailTaskService emailTaskService;

    /**
     * 执行邮件发送任务
     *
     * @return 执行结果
     */
    public Result action() {
        List<MarketingEmailTaskPO> emailTaskList = emailTaskService.getEmailTasks();

        if (CollectionUtils.isEmpty(emailTaskList)) {
            logger.warn("{}未获取到邮件任务", TITLE);
            return new Result().success().setMessage("未获取到邮件任务");
        }

        Result finalResult = new Result().success();
        String sendDate = LocalDate.now().toString();
        for (MarketingEmailTaskPO emailTask : emailTaskList) {
            Result taskResult = processReportTask(emailTask, sendDate);
            if (!taskResult.isSuccess()) {
                finalResult = taskResult;
                logger.warn("{}邮件任务处理失败: emailTaskId:{}，message:{}", TITLE, emailTask.getId(), taskResult.getMessage());
            }
        }

        return finalResult;
    }

    /**
     * 处理单个邮件任务
     */
    public Result processReportTask(MarketingEmailTaskPO emailTask, String sendDate) {
        Result result = new Result().failure();
        if (emailTask == null) {
            return new Result().failure().setMessage("邮件任务为空");
        }

        Long emailTaskId = emailTask.getId();
        String keyPrefix = RedisKeyConstant.REPORT_SEND_EMAIL_LOCK;
        String key = keyPrefix.concat("_" + emailTaskId);
        logger.info(TITLE + "key: {}", key);
        String lockValue = UUID.randomUUID().toString();
        try {
            // acquire lock
            boolean acquire = marketingRedisClient.lock(key, lockValue, 600000L);
            if (!acquire) {
                logger.warn(TITLE + "获取锁失败, {}", emailTaskId);
                return result;
            }
            logger.warn(TITLE + "获取锁成功, {}", emailTaskId);

            String emailSubject = emailTask.getEmailSubject();

            logger.warn("{}开始处理邮件任务: {}, 主题: {}", TITLE, emailTaskId, emailSubject);

            // 检查是否已发送
            MarketingEmailTaskRecordPO record = emailTaskService.getRecord(emailTaskId, sendDate);
            if (record != null) {
                return handleExistingRecord(record, emailTask, sendDate);
            }

            // 创建新记录并执行发送
            return createAndExecuteTask(emailTask, sendDate);
        } catch (Exception e) {
            marketingRedisClient.unlock(key, lockValue);
            logger.warn(TITLE + "action error", e);
            return result.failure();
        } finally {
            marketingRedisClient.unlock(key, lockValue);
        }
    }

    /**
     * 处理已存在的记录
     */
    private Result handleExistingRecord(MarketingEmailTaskRecordPO record, MarketingEmailTaskPO emailTask, String sendDate) {
        Long emailTaskId = emailTask.getId();
        String emailSubject = emailTask.getEmailSubject();
        Integer sendStatus = record.getSendStatus();
        return switch (sendStatus) {
            case 0, 1, 2, 3, 5 -> retryTask(record, emailTask, sendDate);
            case 4 -> {
                logger.warn("{}今日已发送过邮件, emailTaskId:{}, emailSubject:{}, sendDate:{}",
                        TITLE, emailTaskId, emailSubject, sendDate);
                yield new Result().success().setMessage("今日已发送过邮件");
            }
            default -> new Result().failure().setMessage("未知的发送状态: " + sendStatus);
        };
    }

    /**
     * 重试任务
     */
    private Result retryTask(MarketingEmailTaskRecordPO record, MarketingEmailTaskPO emailTask, String sendDate) {
        Result result = callProcess(emailTask, record, sendDate);
        String statusMsg = result.isSuccess() ? "重试成功" : "重试失败";
        logger.warn("{}邮件发送重试结果: {}, emailTaskId:{}, emailSubject:{}",
                TITLE, statusMsg, emailTask.getId(), emailTask.getEmailSubject());

        return result;
    }

    /**
     * 创建新记录并执行任务
     */
    private Result createAndExecuteTask(MarketingEmailTaskPO emailTask, String sendDate) {
        MarketingEmailTaskRecordPO record = emailTaskService.saveRecord(emailTask.getId(), sendDate);
        Result result = callProcess(emailTask, record, sendDate);
        String statusMsg = result.isSuccess() ? "发送成功" : "发送失败";
        logger.warn("{}邮件发送结果: {}, emailTaskId:{}, emailSubject:{}",
                TITLE, statusMsg, emailTask.getId(), emailTask.getEmailSubject());

        return result;
    }

    /**
     * 调用流程处理
     */
    public Result callProcess(MarketingEmailTaskPO emailTask, MarketingEmailTaskRecordPO record, String sendDate) {
        if (emailTask == null) {
            return new Result().failure().setMessage("邮件任务为空");
        }

        Long emailTaskId = emailTask.getId();
        String ruleName = emailTask.getRuleName();

        if (StringUtils.isEmpty(ruleName)) {
            logger.warn("{}ruleName为空，无法执行流程, emailTaskId:{}", TITLE, emailTaskId);
            return new Result().failure().setMessage("规则名称为空");
        }

        try {
            IceRoam roam = createIceRoam(emailTask, record, sendDate);
            IcePack pack = createIcePack(ruleName, roam);

            logger.info("{}MRP流程执行开始, emailTaskId:{}, sendDate:{}", TITLE, emailTaskId, sendDate);
            Ice.syncProcess(pack);
            logger.info("{}MRP流程执行结束, emailTaskId:{}, sendDate:{}", TITLE, emailTaskId, sendDate);

            EmailSendStatusEnum emailSendStatusEnum = checkProcessResult(roam);
            Integer sendStatus = emailSendStatusEnum.getValue();
            emailTaskService.updateRecordStatus(record.getId(), sendStatus);
            if (EmailSendStatusEnum.SUCCESS.getValue().equals(sendStatus)) {
                return new Result().success();
            } else {
                return new Result().failure().setMessage(emailSendStatusEnum.getDesc());
            }
        } catch (Exception e) {
            logger.error("{}callProcess异常, emailTaskId:{}, sendDate:{}", TITLE, emailTaskId, sendDate, e);
            return new Result().failure().setMessage("流程执行异常: " + e.getMessage());
        }
    }

    /**
     * 创建IceRoam对象
     */
    private IceRoam createIceRoam(MarketingEmailTaskPO emailTask, MarketingEmailTaskRecordPO record, String sendDate) {
        IceRoam roam = new IceRoam();
        roam.put("emailTaskId", emailTask.getId());
        roam.put("recordId", record.getId());
        roam.put("apiCode", emailTask.getApiCode());
        roam.put("isFlatten", emailTask.getFlatten());
        roam.put("emailSubject", emailTask.getEmailSubject());
        roam.put("emailContent", emailTask.getEmailContent());
        roam.put("emailReceivers", emailTask.getEmailReceivers());
        roam.put("emailCc", emailTask.getEmailCc());
        roam.put("sendDate", sendDate);
        return roam;
    }

    /**
     * 创建IcePack对象
     */
    private IcePack createIcePack(String ruleName, IceRoam roam) {
        IcePack pack = new IcePack();
        pack.setScene(ruleName);
        pack.setRoam(roam);
        return pack;
    }

    /**
     * 检查流程执行结果
     */
    private EmailSendStatusEnum checkProcessResult(IceRoam roam) {
        try {
            // 检查邮件状态
            Object emailStatus = roam.get("emailStatus");
            return (EmailSendStatusEnum) emailStatus;
        } catch (Exception e) {
            logger.error("{}检查流程执行结果时出错", TITLE, e);
            return EmailSendStatusEnum.FAILED;
        }
    }
}