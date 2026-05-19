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
 * 数禾客户数据n天内停止推送
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_case_shuhe_transfer_stop_push_record")
public class CaseShuheTransferStopPushRecordPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 用户唯一编号
     */
    private String caseNum;

    /**
     * 场景
     */
    private String userType;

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
     * 失效时间
     */
    private LocalDateTime failureTime;

    /**
     * 拨打记录id，两个及以上时以","分隔
     */
    private String callRecordId;

    /**
     * 转化详情id
     */
    private String transferSyncCidId;

    /**
     * 天
     */
    @TableField("`day`")
    private String day;

    /**
     * 0 电销；
     */
    @TableField("`channel`")
    private Integer channel;

    /**
     * 情况
     */
    @TableField("`status`")
    private String status;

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

    public String getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(String caseNum) {
        this.caseNum = caseNum;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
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

    public LocalDateTime getFailureTime() {
        return failureTime;
    }

    public void setFailureTime(LocalDateTime failureTime) {
        this.failureTime = failureTime;
    }

    public String getCallRecordId() {
        return callRecordId;
    }

    public void setCallRecordId(String callRecordId) {
        this.callRecordId = callRecordId;
    }

    public String getTransferSyncCidId() {
        return transferSyncCidId;
    }

    public void setTransferSyncCidId(String transferSyncCidId) {
        this.transferSyncCidId = transferSyncCidId;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public Integer getChannel() {
        return channel;
    }

    public void setChannel(Integer channel) {
        this.channel = channel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CaseShuheTransferStopPushRecordPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", caseNum = " + caseNum +
        ", userType = " + userType +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", failureTime = " + failureTime +
        ", callRecordId = " + callRecordId +
        ", transferSyncCidId = " + transferSyncCidId +
        ", day = " + day +
        ", channel = " + channel +
        ", status = " + status +
        "}";
    }
}
