package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 携程广告平台短信撞库明细表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_xiecheng_sms_colliding_data")
public class XiechengSmsCollidingDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 本地文件记录id
     */
    private Long localId;

    /**
     * 类型
     */
    @TableField("`type`")
    private String type;

    /**
     * 手机号
     */
    private String sha256CodeList;

    /**
     * 备用字段
     */
    private Integer pushStatus;

    /**
     * 下次推送时间
     */
    private LocalDateTime nextPushTime;

    /**
     * 状态 1-正常2-非正常3-删除
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 数据描述
     */
    private String dataMessage;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    private Integer createDate;

    /**
     * 周期天数 7 = 1+6 
     */
    private Integer cycleDate;

    /**
     * 重试次数
     */
    private Integer retryCount;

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

    public Long getLocalId() {
        return localId;
    }

    public void setLocalId(Long localId) {
        this.localId = localId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSha256CodeList() {
        return sha256CodeList;
    }

    public void setSha256CodeList(String sha256CodeList) {
        this.sha256CodeList = sha256CodeList;
    }

    public Integer getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(Integer pushStatus) {
        this.pushStatus = pushStatus;
    }

    public LocalDateTime getNextPushTime() {
        return nextPushTime;
    }

    public void setNextPushTime(LocalDateTime nextPushTime) {
        this.nextPushTime = nextPushTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getDataMessage() {
        return dataMessage;
    }

    public void setDataMessage(String dataMessage) {
        this.dataMessage = dataMessage;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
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

    public Integer getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Integer createDate) {
        this.createDate = createDate;
    }

    public Integer getCycleDate() {
        return cycleDate;
    }

    public void setCycleDate(Integer cycleDate) {
        this.cycleDate = cycleDate;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    @Override
    public String toString() {
        return "XiechengSmsCollidingDataPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", localId = " + localId +
        ", type = " + type +
        ", sha256CodeList = " + sha256CodeList +
        ", pushStatus = " + pushStatus +
        ", nextPushTime = " + nextPushTime +
        ", status = " + status +
        ", dataMessage = " + dataMessage +
        ", extend = " + extend +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", createDate = " + createDate +
        ", cycleDate = " + cycleDate +
        ", retryCount = " + retryCount +
        "}";
    }
}
