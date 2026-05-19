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
 * 下载到本地记录表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_local_file")
public class LocalFilePO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String cid;

    private String apiCode;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 源地址
     */
    private String srcPath;

    private String fileName;

    /**
     * 本地地址
     */
    private String localPath;

    /**
     * 状态，1-处理中，2-处理完成
     */
    @TableField("`status`")
    private String status;

    /**
     * 状态，1校验通过，2表头有问题，3数据有问题，4-文件内容为空
     */
    private String complete;

    private Integer actualNumber;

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
     * 上传错误数据数量
     */
    private Integer errorActualNumber;

    /**
     * 推送数据数量
     */
    private Integer pushNumber;

    /**
     * 推送数据开始是时间
     */
    private LocalDateTime pushStartTime;

    /**
     * 推送数据结束时间
     */
    private LocalDateTime pushEndTime;

    /**
     * 推送状态 1 推送中  2 非推送中
     */
    private String pushStatus;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getSrcPath() {
        return srcPath;
    }

    public void setSrcPath(String srcPath) {
        this.srcPath = srcPath;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getLocalPath() {
        return localPath;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getComplete() {
        return complete;
    }

    public void setComplete(String complete) {
        this.complete = complete;
    }

    public Integer getActualNumber() {
        return actualNumber;
    }

    public void setActualNumber(Integer actualNumber) {
        this.actualNumber = actualNumber;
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

    public Integer getErrorActualNumber() {
        return errorActualNumber;
    }

    public void setErrorActualNumber(Integer errorActualNumber) {
        this.errorActualNumber = errorActualNumber;
    }

    public Integer getPushNumber() {
        return pushNumber;
    }

    public void setPushNumber(Integer pushNumber) {
        this.pushNumber = pushNumber;
    }

    public LocalDateTime getPushStartTime() {
        return pushStartTime;
    }

    public void setPushStartTime(LocalDateTime pushStartTime) {
        this.pushStartTime = pushStartTime;
    }

    public LocalDateTime getPushEndTime() {
        return pushEndTime;
    }

    public void setPushEndTime(LocalDateTime pushEndTime) {
        this.pushEndTime = pushEndTime;
    }

    public String getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(String pushStatus) {
        this.pushStatus = pushStatus;
    }

    @Override
    public String toString() {
        return "LocalFilePO{" +
        "id = " + id +
        ", cid = " + cid +
        ", apiCode = " + apiCode +
        ", fileType = " + fileType +
        ", srcPath = " + srcPath +
        ", fileName = " + fileName +
        ", localPath = " + localPath +
        ", status = " + status +
        ", complete = " + complete +
        ", actualNumber = " + actualNumber +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", errorActualNumber = " + errorActualNumber +
        ", pushNumber = " + pushNumber +
        ", pushStartTime = " + pushStartTime +
        ", pushEndTime = " + pushEndTime +
        ", pushStatus = " + pushStatus +
        "}";
    }
}
