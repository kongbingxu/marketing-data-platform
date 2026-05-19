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
 * 定制化客户转化数据接收
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_customer_transfer_data_receive")
public class CustomerTransferDataReceivePO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户编号
     */
    private String apiCode;

    /**
     * 请求流水号
     */
    private String requestId;

    /**
     * 请求数据
     */
    private String requestJsonData;

    /**
     * 数据量
     */
    private Integer bizDataNumber;

    /**
     * 响应码
     */
    private String responseCode;

    /**
     * 响应数据
     */
    private String responseData;

    /**
     * 状态 0-无效、1-有效
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 同步状态 0-失败、1-成功
     */
    private Integer syncStatus;

    /**
     * 接入日期yyyy-MM-dd
     */
    private String receiveDate;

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

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestJsonData() {
        return requestJsonData;
    }

    public void setRequestJsonData(String requestJsonData) {
        this.requestJsonData = requestJsonData;
    }

    public Integer getBizDataNumber() {
        return bizDataNumber;
    }

    public void setBizDataNumber(Integer bizDataNumber) {
        this.bizDataNumber = bizDataNumber;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseData() {
        return responseData;
    }

    public void setResponseData(String responseData) {
        this.responseData = responseData;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
    }

    public String getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(String receiveDate) {
        this.receiveDate = receiveDate;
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
        return "CustomerTransferDataReceivePO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", requestId = " + requestId +
        ", requestJsonData = " + requestJsonData +
        ", bizDataNumber = " + bizDataNumber +
        ", responseCode = " + responseCode +
        ", responseData = " + responseData +
        ", status = " + status +
        ", syncStatus = " + syncStatus +
        ", receiveDate = " + receiveDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
