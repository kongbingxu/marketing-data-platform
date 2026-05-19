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
 * 客户转化数据推送到客服日志
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_push_transfer_customer_log")
public class MarketingPushTransferCustomerLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户转化数据请求主键
     */
    private Long transferInfoId;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 请求批次号
     */
    private String requestId;

    /**
     * 分表cid
     */
    private String tCid;

    /**
     * 响应体
     */
    private String responseBody;

    /**
     * 返回的业务状态码
     */
    private String serviceCode;

    /**
     * 返回的业务提示消息
     */
    private String message;

    /**
     * 智能客服返回流水号
     */
    private String swiftNumber;

    /**
     * 发送的数据量
     */
    private Integer rowSize;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 客户转化数据请求落库时间
     */
    private LocalDateTime transferInfoTime;

    /**
     * 补偿次数
     */
    private Integer compensateTimes;

    /**
     * 推送状态：0 一次性成功; 1 补偿中；2 已补偿；3 超出补偿次数；4 放弃补偿
     */
    private Integer pushStatus;

    /**
     * 传送状态：0 开始传送；1 传送中；2 传送结束
     */
    private Integer transferStatus;

    /**
     * http状态码
     */
    private Integer httpStatus;

    /**
     * http说明短语
     */
    private String httpReasonPhrase;

    /**
     * 请求体json
     */
    private String requestBody;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTransferInfoId() {
        return transferInfoId;
    }

    public void setTransferInfoId(Long transferInfoId) {
        this.transferInfoId = transferInfoId;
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

    public String gettCid() {
        return tCid;
    }

    public void settCid(String tCid) {
        this.tCid = tCid;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSwiftNumber() {
        return swiftNumber;
    }

    public void setSwiftNumber(String swiftNumber) {
        this.swiftNumber = swiftNumber;
    }

    public Integer getRowSize() {
        return rowSize;
    }

    public void setRowSize(Integer rowSize) {
        this.rowSize = rowSize;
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

    public LocalDateTime getTransferInfoTime() {
        return transferInfoTime;
    }

    public void setTransferInfoTime(LocalDateTime transferInfoTime) {
        this.transferInfoTime = transferInfoTime;
    }

    public Integer getCompensateTimes() {
        return compensateTimes;
    }

    public void setCompensateTimes(Integer compensateTimes) {
        this.compensateTimes = compensateTimes;
    }

    public Integer getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(Integer pushStatus) {
        this.pushStatus = pushStatus;
    }

    public Integer getTransferStatus() {
        return transferStatus;
    }

    public void setTransferStatus(Integer transferStatus) {
        this.transferStatus = transferStatus;
    }

    public Integer getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(Integer httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getHttpReasonPhrase() {
        return httpReasonPhrase;
    }

    public void setHttpReasonPhrase(String httpReasonPhrase) {
        this.httpReasonPhrase = httpReasonPhrase;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    @Override
    public String toString() {
        return "MarketingPushTransferCustomerLogPO{" +
        "id = " + id +
        ", transferInfoId = " + transferInfoId +
        ", apiCode = " + apiCode +
        ", requestId = " + requestId +
        ", tCid = " + tCid +
        ", responseBody = " + responseBody +
        ", serviceCode = " + serviceCode +
        ", message = " + message +
        ", swiftNumber = " + swiftNumber +
        ", rowSize = " + rowSize +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", transferInfoTime = " + transferInfoTime +
        ", compensateTimes = " + compensateTimes +
        ", pushStatus = " + pushStatus +
        ", transferStatus = " + transferStatus +
        ", httpStatus = " + httpStatus +
        ", httpReasonPhrase = " + httpReasonPhrase +
        ", requestBody = " + requestBody +
        "}";
    }
}
