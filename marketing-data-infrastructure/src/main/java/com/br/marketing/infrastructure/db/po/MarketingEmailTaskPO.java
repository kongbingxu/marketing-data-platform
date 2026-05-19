package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author DEFAULT
 * @since 2025-08-21
 */
@TableName("b_marketing_email_task")
public class MarketingEmailTaskPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 邮件类型
     */
    private Integer emailType;

    /**
     * 邮件主题
     */
    private String emailSubject;

    /**
     * 邮件内容模板
     */
    private String emailContent;

    /**
     * 邮件收件人
     */
    private String emailReceivers;

    /**
     * 邮件抄送人
     */
    private String emailCc;

    /**
     * 发送时间(HH:mm)
     */
    private String scheduleTime;

    /**
     * 是否打平
     */
    private Integer isFlatten;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 是否有效，1-有效；9-无效
     */
    private Integer isDel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public Integer getEmailType() {
        return emailType;
    }

    public void setEmailType(Integer emailType) {
        this.emailType = emailType;
    }

    public String getEmailSubject() {
        return emailSubject;
    }

    public void setEmailSubject(String emailSubject) {
        this.emailSubject = emailSubject;
    }

    public String getEmailContent() {
        return emailContent;
    }

    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }

    public String getEmailReceivers() {
        return emailReceivers;
    }

    public void setEmailReceivers(String emailReceivers) {
        this.emailReceivers = emailReceivers;
    }

    public String getEmailCc() {
        return emailCc;
    }

    public void setEmailCc(String emailCc) {
        this.emailCc = emailCc;
    }

    public String getScheduleTime() {
        return scheduleTime;
    }

    public void setScheduleTime(String scheduleTime) {
        this.scheduleTime = scheduleTime;
    }

    public Integer getFlatten() {
        return isFlatten;
    }

    public void setFlatten(Integer flatten) {
        isFlatten = flatten;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getIsDel() {
        return isDel;
    }

    public void setIsDel(Integer isDel) {
        this.isDel = isDel;
    }

    @Override
    public String toString() {
        return "MarketingEmailTaskPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", ruleName = " + ruleName +
        ", emailType = " + emailType +
        ", emailSubject = " + emailSubject +
        ", emailContent = " + emailContent +
        ", emailReceivers = " + emailReceivers +
        ", emailCc = " + emailCc +
        ", scheduleTime = " + scheduleTime +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", isDel = " + isDel +
        "}";
    }
}
