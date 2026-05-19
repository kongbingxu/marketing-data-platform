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
 * 拉取客户的文件数据
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_pull_customer_file_data")
public class PullCustomerFileDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户编号
     */
    private String apiCode;

    /**
     * 本地文件记录id
     */
    private Long localFileId;

    /**
     * 文本内容
     */
    private String fileData;

    /**
     * json内容
     */
    private String jsonData;

    /**
     * 数据状态: 1-正常 2-异常 
     */
    private Integer dataStatus;

    /**
     * 数据描述
     */
    private String dataDesc;

    /**
     * 数据指纹
     */
    private String dataFingerprint;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 创建日期，格式：yyyy-MM-dd
     */
    private String createDate;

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

    public Long getLocalFileId() {
        return localFileId;
    }

    public void setLocalFileId(Long localFileId) {
        this.localFileId = localFileId;
    }

    public String getFileData() {
        return fileData;
    }

    public void setFileData(String fileData) {
        this.fileData = fileData;
    }

    public String getJsonData() {
        return jsonData;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public Integer getDataStatus() {
        return dataStatus;
    }

    public void setDataStatus(Integer dataStatus) {
        this.dataStatus = dataStatus;
    }

    public String getDataDesc() {
        return dataDesc;
    }

    public void setDataDesc(String dataDesc) {
        this.dataDesc = dataDesc;
    }

    public String getDataFingerprint() {
        return dataFingerprint;
    }

    public void setDataFingerprint(String dataFingerprint) {
        this.dataFingerprint = dataFingerprint;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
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
        return "PullCustomerFileDataPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", localFileId = " + localFileId +
        ", fileData = " + fileData +
        ", jsonData = " + jsonData +
        ", dataStatus = " + dataStatus +
        ", dataDesc = " + dataDesc +
        ", dataFingerprint = " + dataFingerprint +
        ", extend = " + extend +
        ", createDate = " + createDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
