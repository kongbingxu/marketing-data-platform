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
 * 同步日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_sync_log")
public class SyncLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 读取文件的目录
     */
    private String srcPath;

    /**
     * 写入文件的目录
     */
    private String targetPath;

    /**
     * 同步的文件名称
     */
    private String fileName;

    private String fileSize;

    /**
     * 文件生成的时间
     */
    private String createFileTime;

    /**
     * 开始同步的时间
     */
    private String startTime;

    /**
     * 同步结束的时间
     */
    private String endTime;

    /**
     * 状态   1：同步成功，2：同步失败
     */
    @TableField("`status`")
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 客户批次号
     */
    private String cusBatchNumber;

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

    public String getSrcPath() {
        return srcPath;
    }

    public void setSrcPath(String srcPath) {
        this.srcPath = srcPath;
    }

    public String getTargetPath() {
        return targetPath;
    }

    public void setTargetPath(String targetPath) {
        this.targetPath = targetPath;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileSize() {
        return fileSize;
    }

    public void setFileSize(String fileSize) {
        this.fileSize = fileSize;
    }

    public String getCreateFileTime() {
        return createFileTime;
    }

    public void setCreateFileTime(String createFileTime) {
        this.createFileTime = createFileTime;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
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

    public String getCusBatchNumber() {
        return cusBatchNumber;
    }

    public void setCusBatchNumber(String cusBatchNumber) {
        this.cusBatchNumber = cusBatchNumber;
    }

    @Override
    public String toString() {
        return "SyncLogPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", srcPath = " + srcPath +
        ", targetPath = " + targetPath +
        ", fileName = " + fileName +
        ", fileSize = " + fileSize +
        ", createFileTime = " + createFileTime +
        ", startTime = " + startTime +
        ", endTime = " + endTime +
        ", status = " + status +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", cusBatchNumber = " + cusBatchNumber +
        "}";
    }
}
