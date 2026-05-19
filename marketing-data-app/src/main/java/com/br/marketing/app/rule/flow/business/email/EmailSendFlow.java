package com.br.marketing.app.rule.flow.business.email;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.EmailConfig;
import com.br.marketing.infrastructure.db.mapper.MarketingEmailTaskRecordMapper;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.enums.EmailSendStatusEnum;
import com.br.marketing.infrastructure.service.email.MailService;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


/**
 * 邮件发送流程
 *
 * @Author hang.zhou
 * @Date 2025/8/11
 */
@Data
public class EmailSendFlow extends BaseLeafRoamFlow {

    private String condition;

    private static final Logger logger = LoggerFactory.getLogger(EmailSendFlow.class);

    @IceIgnore
    private static final String TITLE = "【EmailSendFlow】";

    private static final String DATE_PATTERN = "yyyyMMdd";

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MailService mailService;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private MarketingEmailTaskRecordMapper marketingEmailTaskRecordMapper;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            logger.warn(TITLE + "开始");
            EmailConfig config = conditionFactory.applyAndValidate(condition, EmailConfig.class);
            enhanceParams(config);
            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            String nfsPath = (String) roam.get(contextItems.get(0));

            if (StringUtils.isEmpty(nfsPath)) {
                nfsPath = config.getNfsPath();
            }

            // 获取邮件参数
            EmailParams emailParams = extractEmailParams(roam);
            if (!validateEmailParams(emailParams)) {
                logger.warn("{}邮件参数异常，请检查！",TITLE);
                setResult(roam, EmailSendStatusEnum.FAILED);
                return false;
            } else {
                // 检查数据文件是否存在并获取文件
                File attachmentFile = getDataFile(nfsPath);
                if (attachmentFile == null) {
                    setResult(roam, EmailSendStatusEnum.NO_ATTACHMENT);
                    return false;
                } else {
                    // 处理邮件内容
                    processEmailContent(emailParams);

                    // 发送邮件
                    boolean status = sendEmailWithAttachment(emailParams, attachmentFile, roam);
                    if (status){
                        setResult(roam, EmailSendStatusEnum.SUCCESS);
                    }else {
                        setResult(roam, EmailSendStatusEnum.FAILED);
                    }
                }
            }
            logger.warn(TITLE + "结束");
        } catch (Exception e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            setResult(roam, EmailSendStatusEnum.FAILED);
            return false;
        }
        return true;
    }

    /**
     * 增强参数
     */
    private boolean enhanceParams(EmailConfig config) {
        List<String> contextItems = config.getContextItems();
        if (CollectionUtils.isEmpty(contextItems)) {
            config.setContextItems(new ArrayList<>());
        }
        return true;
    }

    /**
     * 提取邮件参数
     */
    private EmailParams extractEmailParams(IceRoam roam) {
        String apiCode = (String) roam.get(ContextItemConstants.API_CODE);
        String subjectName = (String) roam.get("emailSubject");
        String emailReceivers = (String) roam.get("emailReceivers");
        String emailCc = (String) roam.get("emailCc");
        String emailContent = (String) roam.get("emailContent");
        String sendDate = DateTimeFormatter.ofPattern(DATE_PATTERN).format(LocalDate.now());

        return EmailParams.builder()
                .apiCode(apiCode)
                .subjectName(subjectName)
                .emailReceivers(emailReceivers)
                .emailCc(emailCc)
                .emailContent(emailContent)
                .sendDate(sendDate)
                .build();
    }

    /**
     * 验证邮件参数
     */
    private boolean validateEmailParams(EmailParams params) {
        return !StringUtils.isBlank(params.getApiCode())
                && !StringUtils.isBlank(params.getSubjectName())
                && !StringUtils.isBlank(params.getEmailReceivers())
                && !StringUtils.isBlank(params.getEmailContent());
    }

    /**
     * 处理邮件内容
     */
    private void processEmailContent(EmailParams params) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
        LocalDate date = LocalDate.parse(params.getSendDate(), formatter);

        // 替换日期占位符
        String originalSubject = params.getSubjectName();
        String originalContent = params.getEmailContent();

        params.setSubjectName(replaceDate(originalSubject, String.valueOf(date)));
        params.setEmailContent(replaceDate(originalContent, String.valueOf(date)));

        logger.warn("{}邮件内容处理完成，主题: {} -> {}", TITLE, originalSubject, params.getSubjectName());
    }

    /**
     * 获取数据文件
     */
    private File getDataFile(String filePath) {
        try {
            // 获取当前日期
            String currentDate = DateTimeFormatter.ofPattern(DATE_PATTERN).format(LocalDate.now());
            String dataPath = replaceDate(filePath, currentDate);

            logger.warn("{}开始获取数据文件，路径: {}", TITLE, dataPath);

            File dataDir = new File(dataPath);
            if (!dataDir.exists()) {
                logger.warn("{}数据目录不存在: {}", TITLE, dataPath);
                return null;
            }

            if (!dataDir.isDirectory()) {
                logger.warn("{}路径不是目录: {}", TITLE, dataPath);
                return null;
            }

            File[] files = dataDir.listFiles();
            if (files == null || files.length == 0) {
                logger.warn("{}数据目录为空: {}", TITLE, dataPath);
                return null;
            }

            // 返回唯一的文件
            File dataFile = files[0];
            logger.warn("{}获取数据文件成功，目录: {}, 文件: {}, 大小: {} bytes",
                    TITLE, dataPath, dataFile.getName(), dataFile.length());
            return dataFile;

        } catch (Exception e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return null;
        }
    }


    /**
     * 发送带附件的邮件
     */
    private boolean sendEmailWithAttachment(EmailParams params, File attachmentFile, IceRoam roam) {
        try {
            String filePath = attachmentFile.getAbsolutePath();
            String fileName = attachmentFile.getName();

            logger.warn("{}开始发送邮件，主题: {}, 收件人: {}, 附件: {}",
                    TITLE, params.getSubjectName(), params.getEmailReceivers(), fileName);

            // 发送带附件的邮件
            mailService.sendAttachmentsMail(
                    params.getEmailReceivers(),
                    params.getEmailCc(),
                    params.getSubjectName(),
                    params.getEmailContent(),
                    filePath,
                    fileName
            );

            logger.warn("{}邮件发送成功，主题: {}, 收件人: {}, 抄送: {}, 附件: {}, 附件大小: {} bytes",
                    TITLE, params.getSubjectName(), params.getEmailReceivers(),
                    params.getEmailCc(), fileName, attachmentFile.length());
            return true;

        } catch (Exception e) {
            logger.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }

    /**
     * 设置成功结果
     */
    private void setResult(IceRoam roam, EmailSendStatusEnum statusEnum) {
        roam.put("emailStatus", statusEnum);
    }


    /**
     * 替换日期占位符
     */
    public String replaceDate(String text, String sendDate) {
        if (StringUtils.isBlank(text) || StringUtils.isBlank(sendDate)) {
            return text;
        }
        return text.replace(DATE_PATTERN, sendDate);
    }

    /**
     * 邮件参数内部类
     */
    @Data
    @lombok.Builder
    private static class EmailParams {
        private String apiCode;
        private String subjectName;
        private String emailReceivers;
        private String emailCc;
        private String emailContent;
        private String sendDate;
    }
}
