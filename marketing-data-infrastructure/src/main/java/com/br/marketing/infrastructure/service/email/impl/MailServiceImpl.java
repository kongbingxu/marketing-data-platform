package com.br.marketing.infrastructure.service.email.impl;

import com.br.marketing.infrastructure.service.email.MailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.File;

/**
 * 邮件服务实现类
 */
@Slf4j
@Service
public class MailServiceImpl implements MailService {

    /**
     * Spring Boot 提供的邮件发送器
     */
    @Autowired
    private JavaMailSender mailSender;

    /**
     * 发件人邮箱
     */
    @Value("${spring.mail.username}")
    private String from;

    static {
        System.setProperty("mail.mime.splitlongparameters", "false");
    }

    @Override
    public void sendAttachmentsMail(String to, String subject, String content, String filePath, String attachmentFilename) {
        if (to == null || to.trim().isEmpty()) {
            log.warn("收件人为空，跳过发送邮件");
            return;
        }

        MimeMessage message = mailSender.createMimeMessage();
        String[] toArray = to.split(",");
        
        for (String recipient : toArray) {
            try {
                MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
                helper.setFrom(from);
                helper.setTo(recipient.trim());
                helper.setSubject(subject);
                helper.setText(content, true);

                // 添加附件
                if (filePath != null && !filePath.trim().isEmpty()) {
                    FileSystemResource file = new FileSystemResource(new File(filePath));
                    helper.addAttachment(attachmentFilename != null ? attachmentFilename : file.getFilename(), file);
                }

                mailSender.send(message);
                log.info("邮件发送成功，收件人: {}, 主题: {}", recipient, subject);

            } catch (MessagingException e) {
                log.error("发送邮件失败，收件人: {}, 主题: {}", recipient, subject, e);
            }
        }
    }

    @Override
    public void sendAttachmentsMail(String to, String cc, String subject, String content, String filePath, String attachmentFilename) {
        if (to == null || to.trim().isEmpty()) {
            log.warn("收件人为空，跳过发送邮件");
            return;
        }

        MimeMessage message = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(from);
            helper.setTo(to.split(","));
            
            // 设置抄送人
            if (cc != null && !cc.trim().isEmpty()) {
                helper.setCc(cc.split(","));
            }
            
            helper.setSubject(subject);
            helper.setText(content, true);

            // 添加附件
            if (filePath != null && !filePath.trim().isEmpty()) {
                FileSystemResource file = new FileSystemResource(new File(filePath));
                helper.addAttachment(attachmentFilename != null ? attachmentFilename : file.getFilename(), file);
            }

            mailSender.send(message);
            log.info("邮件发送成功，收件人: {}, 抄送: {}, 主题: {}", to, cc, subject);

        } catch (MessagingException e) {
            log.error("发送邮件失败，收件人: {}, 抄送: {}, 主题: {}", to, cc, subject, e);
        }
    }
}
