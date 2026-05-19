package com.br.marketing.infrastructure.service.email;

import org.springframework.stereotype.Service;

@Service
public interface MailService {

    /**
     * 发送带附件的邮件
     *
     * @param to                 收件人
     * @param subject            主题
     * @param content            内容
     * @param filePath           附件路径
     * @param attachmentFilename 附件名称
     */
    void sendAttachmentsMail(String to, String subject, String content, String filePath, String attachmentFilename);

    /**
     * 发送带附件的邮件
     *
     * @param to                 收件人
     * @param cc                 抄送人
     * @param subject            主题
     * @param content            内容
     * @param filePath           附件
     * @param attachmentFilename 附件名称
     */
    void sendAttachmentsMail(String to, String cc, String subject, String content, String filePath, String attachmentFilename);

}
