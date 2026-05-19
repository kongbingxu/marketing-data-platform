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
 * 客户转化数据推送到客服失败补偿日志
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_push_transfer_customer_fail_log")
public class MarketingPushTransferCustomerFailLogPO implements Serializable {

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
     * 请求体json
     */
    private String requestBody;

    /**
     * 响应体
     */
    private String responseBody;

    /**
     * http状态码
     */
    private String httpStatus;

    /**
     * 返回的业务状态码
     */
    @TableField("`code`")
    private String code;

    /**
     * 返回的业务提示消息
     */
    private String message;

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
     * 补偿次数
     */
    private Integer compensateTimes;

    /**
     * 0 补偿中；1 已补偿；2 超出补偿次数；3 取消补偿
     */
    @TableField("`status`")
    private Integer status;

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

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public String getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(String httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public Integer getCompensateTimes() {
        return compensateTimes;
    }

    public void setCompensateTimes(Integer compensateTimes) {
        this.compensateTimes = compensateTimes;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MarketingPushTransferCustomerFailLogPO{" +
        "id = " + id +
        ", transferInfoId = " + transferInfoId +
        ", apiCode = " + apiCode +
        ", requestId = " + requestId +
        ", tCid = " + tCid +
        ", requestBody = " + requestBody +
        ", responseBody = " + responseBody +
        ", httpStatus = " + httpStatus +
        ", code = " + code +
        ", message = " + message +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", compensateTimes = " + compensateTimes +
        ", status = " + status +
        "}";
    }
}
