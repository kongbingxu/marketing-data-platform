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
 * 奇富保存触达删除记录接口推送日志
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_qifu_save_reach_delete_record_api_push_log")
public class QifuSaveReachDeleteRecordApiPushLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户编号
     */
    private String apiCode;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 状态：成功:S,失败: F
     */
    private String respFlag;

    /**
     * 返回码
     */
    private String respCode;

    /**
     * code对应的描述
     */
    private String respMsg;

    /**
     * 操作是否成功 成功 Y,失败 N
     */
    private String qifuIsSucceed;

    /**
     * 提示信息,失败场景，原因
     */
    private String qifuMessage;

    /**
     * 上传数据入库日期，格式：yyyy-MM-dd
     */
    private String syncAppletDate;

    /**
     * 状态：已补偿 -1; 补偿 0; 正常 1; 异常 2; 重试后正常 3
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 推送日期，格式：yyyy-MM-dd
     */
    private String pushDate;

    /**
     * 业务异常信息
     */
    private String errorMsg;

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
     * 流水号
     */
    private String requestNo;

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

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getRespFlag() {
        return respFlag;
    }

    public void setRespFlag(String respFlag) {
        this.respFlag = respFlag;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }

    public String getRespMsg() {
        return respMsg;
    }

    public void setRespMsg(String respMsg) {
        this.respMsg = respMsg;
    }

    public String getQifuIsSucceed() {
        return qifuIsSucceed;
    }

    public void setQifuIsSucceed(String qifuIsSucceed) {
        this.qifuIsSucceed = qifuIsSucceed;
    }

    public String getQifuMessage() {
        return qifuMessage;
    }

    public void setQifuMessage(String qifuMessage) {
        this.qifuMessage = qifuMessage;
    }

    public String getSyncAppletDate() {
        return syncAppletDate;
    }

    public void setSyncAppletDate(String syncAppletDate) {
        this.syncAppletDate = syncAppletDate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getPushDate() {
        return pushDate;
    }

    public void setPushDate(String pushDate) {
        this.pushDate = pushDate;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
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

    public String getRequestNo() {
        return requestNo;
    }

    public void setRequestNo(String requestNo) {
        this.requestNo = requestNo;
    }

    @Override
    public String toString() {
        return "QifuSaveReachDeleteRecordApiPushLogPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", batchNo = " + batchNo +
        ", respFlag = " + respFlag +
        ", respCode = " + respCode +
        ", respMsg = " + respMsg +
        ", qifuIsSucceed = " + qifuIsSucceed +
        ", qifuMessage = " + qifuMessage +
        ", syncAppletDate = " + syncAppletDate +
        ", status = " + status +
        ", pushDate = " + pushDate +
        ", errorMsg = " + errorMsg +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", requestNo = " + requestNo +
        "}";
    }
}
