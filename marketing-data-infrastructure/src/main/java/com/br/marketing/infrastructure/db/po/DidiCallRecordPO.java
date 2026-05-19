package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_didi_call_record")
public class DidiCallRecordPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * log加密电话
     */
    private String cell;

    /**
     * 上传表中用户为一编号 md5手机号
     */
    private String custNum;

    private String apiCode;

    /**
     * 推送状态 [0 待推送 1 成功  2 异常] 更改为：1 待推送 3 成功  2 异常
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 创建日期
     */
    private Integer createDate;

    /**
     * 1 代表 TRUE，0 代表 FALSE
     */
    private Boolean result;

    /**
     * 返回错误码
     */
    private String errorCode;

    /**
     * 返回错误信息
     */
    private String errorMessage;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 系统逻辑记录，失效 或者重复
     */
    private String sysMessage;

    /**
     * 编码
     */
    private String scas;

    /**
     * 媒体名称
     */
    private String mediaName;

    /**
     * 本地文件记录id
     */
    private Long localId;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 数据描述
     */
    private String dataMessage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getCustNum() {
        return custNum;
    }

    public void setCustNum(String custNum) {
        this.custNum = custNum;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Integer createDate) {
        this.createDate = createDate;
    }

    public Boolean getResult() {
        return result;
    }

    public void setResult(Boolean result) {
        this.result = result;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getSysMessage() {
        return sysMessage;
    }

    public void setSysMessage(String sysMessage) {
        this.sysMessage = sysMessage;
    }

    public String getScas() {
        return scas;
    }

    public void setScas(String scas) {
        this.scas = scas;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public Long getLocalId() {
        return localId;
    }

    public void setLocalId(Long localId) {
        this.localId = localId;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    public String getDataMessage() {
        return dataMessage;
    }

    public void setDataMessage(String dataMessage) {
        this.dataMessage = dataMessage;
    }

    @Override
    public String toString() {
        return "DidiCallRecordPO{" +
        "id = " + id +
        ", cell = " + cell +
        ", custNum = " + custNum +
        ", apiCode = " + apiCode +
        ", status = " + status +
        ", createDate = " + createDate +
        ", result = " + result +
        ", errorCode = " + errorCode +
        ", errorMessage = " + errorMessage +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", sysMessage = " + sysMessage +
        ", scas = " + scas +
        ", mediaName = " + mediaName +
        ", localId = " + localId +
        ", extend = " + extend +
        ", dataMessage = " + dataMessage +
        "}";
    }
}
