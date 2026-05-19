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
 * 海尔撞库推送日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_haier_colliding_data_log")
public class HaierCollidingDataLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long collidingDataId;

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
    private String mobileDigest;

    /**
     * 核验结果 1：营销，0：不营销
     */
    private Boolean result;

    /**
     * 上传状态 1:待上传,2:已上传
     */
    private Integer syncStatus;

    /**
     * 状态 0-正常1-待推送 2-推送完成 3-异常
     */
    @TableField("`status`")
    private Integer status;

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

    /**
     * 推送日期
     */
    private Integer sendDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCollidingDataId() {
        return collidingDataId;
    }

    public void setCollidingDataId(Long collidingDataId) {
        this.collidingDataId = collidingDataId;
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

    public String getMobileDigest() {
        return mobileDigest;
    }

    public void setMobileDigest(String mobileDigest) {
        this.mobileDigest = mobileDigest;
    }

    public Boolean getResult() {
        return result;
    }

    public void setResult(Boolean result) {
        this.result = result;
    }

    public Integer getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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

    public Integer getSendDate() {
        return sendDate;
    }

    public void setSendDate(Integer sendDate) {
        this.sendDate = sendDate;
    }

    @Override
    public String toString() {
        return "HaierCollidingDataLogPO{" +
        "id = " + id +
        ", collidingDataId = " + collidingDataId +
        ", apiCode = " + apiCode +
        ", localId = " + localId +
        ", type = " + type +
        ", mobileDigest = " + mobileDigest +
        ", result = " + result +
        ", syncStatus = " + syncStatus +
        ", status = " + status +
        ", extend = " + extend +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", sendDate = " + sendDate +
        "}";
    }
}
