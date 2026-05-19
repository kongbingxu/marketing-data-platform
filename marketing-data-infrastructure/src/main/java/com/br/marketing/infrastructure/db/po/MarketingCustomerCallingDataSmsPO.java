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
 * 客服拨打短信表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_customer_calling_data_sms")
public class MarketingCustomerCallingDataSmsPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客服拨打对话新消息表id
     */
    private Long customerCallingDialogId;

    private String apiCode;

    /**
     * 短信类型(1:节点/2:挂机)
     */
    private Integer msgType;

    /**
     * 短信编号
     */
    private Integer msgNum;

    /**
     * 短信发送结果(0:正在发送/1:发送成功/2:发送失败)
     */
    private Integer msgSendStatus;

    /**
     * 用户信息
     */
    private String userProperties;

    /**
     * 交互文本，其中p代表用户回复
     */
    private String callDialog;

    /**
     * 状态 1正常，0删除
     */
    @TableField("`status`")
    private Byte status;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerCallingDialogId() {
        return customerCallingDialogId;
    }

    public void setCustomerCallingDialogId(Long customerCallingDialogId) {
        this.customerCallingDialogId = customerCallingDialogId;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public Integer getMsgType() {
        return msgType;
    }

    public void setMsgType(Integer msgType) {
        this.msgType = msgType;
    }

    public Integer getMsgNum() {
        return msgNum;
    }

    public void setMsgNum(Integer msgNum) {
        this.msgNum = msgNum;
    }

    public Integer getMsgSendStatus() {
        return msgSendStatus;
    }

    public void setMsgSendStatus(Integer msgSendStatus) {
        this.msgSendStatus = msgSendStatus;
    }

    public String getUserProperties() {
        return userProperties;
    }

    public void setUserProperties(String userProperties) {
        this.userProperties = userProperties;
    }

    public String getCallDialog() {
        return callDialog;
    }

    public void setCallDialog(String callDialog) {
        this.callDialog = callDialog;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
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

    @Override
    public String toString() {
        return "MarketingCustomerCallingDataSmsPO{" +
        "id = " + id +
        ", customerCallingDialogId = " + customerCallingDialogId +
        ", apiCode = " + apiCode +
        ", msgType = " + msgType +
        ", msgNum = " + msgNum +
        ", msgSendStatus = " + msgSendStatus +
        ", userProperties = " + userProperties +
        ", callDialog = " + callDialog +
        ", status = " + status +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
