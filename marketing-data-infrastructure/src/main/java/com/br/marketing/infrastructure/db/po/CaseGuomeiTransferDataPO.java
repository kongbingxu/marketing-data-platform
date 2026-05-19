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
 * 国美转化数据接入定制接收
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_case_guomei_transfer_data")
public class CaseGuomeiTransferDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户编号
     */
    private String apiCode;

    /**
     * MD5(md5(requestId+channelCode))，32 位大写
     */
    private String sign;

    /**
     * 时间戳+五位以上随机数_批次
     */
    private String requestId;

    /**
     * 渠道编码
     */
    private String channelCode;

    /**
     * 数据状态 0-无效数据、1-同步成功 2-同步转化信息异常、3-同步转化详情异常、4-发送mq失败
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 接收日期，格式：yyyy-MM-dd
     */
    private String createDate;

    /**
     * 业务异常信息
     */
    private String errorMsg;

    /**
     * 接收的json数据
     */
    private String jsonData;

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
     * 数据量
     */
    private Integer dataNumber;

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

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getChannelCode() {
        return channelCode;
    }

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public String getJsonData() {
        return jsonData;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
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

    public Integer getDataNumber() {
        return dataNumber;
    }

    public void setDataNumber(Integer dataNumber) {
        this.dataNumber = dataNumber;
    }

    @Override
    public String toString() {
        return "CaseGuomeiTransferDataPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", sign = " + sign +
        ", requestId = " + requestId +
        ", channelCode = " + channelCode +
        ", status = " + status +
        ", createDate = " + createDate +
        ", errorMsg = " + errorMsg +
        ", jsonData = " + jsonData +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", dataNumber = " + dataNumber +
        "}";
    }
}
