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
 * 
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_push_error_log")
public class MarketingPushErrorLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 批次号
     */
    private String batchNumber;

    /**
     * stra_his_file表 id
     */
    private Long fileId;

    /**
     * 推送状态  1成功 2失败
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 请求数据
     */
    private String requestStr;

    /**
     * 响应数据
     */
    private String responseStr;

    /**
     * 重试次数
     */
    private Integer pushTimes;

    /**
     * 实际重试次数
     */
    private Integer actualPushTimes;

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

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRequestStr() {
        return requestStr;
    }

    public void setRequestStr(String requestStr) {
        this.requestStr = requestStr;
    }

    public String getResponseStr() {
        return responseStr;
    }

    public void setResponseStr(String responseStr) {
        this.responseStr = responseStr;
    }

    public Integer getPushTimes() {
        return pushTimes;
    }

    public void setPushTimes(Integer pushTimes) {
        this.pushTimes = pushTimes;
    }

    public Integer getActualPushTimes() {
        return actualPushTimes;
    }

    public void setActualPushTimes(Integer actualPushTimes) {
        this.actualPushTimes = actualPushTimes;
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
        return "MarketingPushErrorLogPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", batchNumber = " + batchNumber +
        ", fileId = " + fileId +
        ", status = " + status +
        ", requestStr = " + requestStr +
        ", responseStr = " + responseStr +
        ", pushTimes = " + pushTimes +
        ", actualPushTimes = " + actualPushTimes +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
