package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author DEFAULT
 * @since 2025-08-21
 */
@TableName("b_marketing_email_task_record")
public class MarketingEmailTaskRecordPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 邮件任务id
     */
    private Long emailTaskId;

    /**
     * 发送日期
     */
    private String sendDate;

    /**
     * 附件路径
     */
    private String attachmentPath;

    /**
     * 发送状态，0,待发送,1,发送成功;2,发送失败
     */
    private Integer sendStatus;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmailTaskId() {
        return emailTaskId;
    }

    public void setEmailTaskId(Long emailTaskId) {
        this.emailTaskId = emailTaskId;
    }

    public String getSendDate() {
        return sendDate;
    }

    public void setSendDate(String sendDate) {
        this.sendDate = sendDate;
    }

    public String getAttachmentPath() {
        return attachmentPath;
    }

    public void setAttachmentPath(String attachmentPath) {
        this.attachmentPath = attachmentPath;
    }

    public Integer getSendStatus() {
        return sendStatus;
    }

    public void setSendStatus(Integer sendStatus) {
        this.sendStatus = sendStatus;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "MarketingEmailTaskRecordPO{" +
        "id = " + id +
        ", emailTaskId = " + emailTaskId +
        ", sendDate = " + sendDate +
        ", attachmentPath = " + attachmentPath +
        ", sendStatus = " + sendStatus +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
