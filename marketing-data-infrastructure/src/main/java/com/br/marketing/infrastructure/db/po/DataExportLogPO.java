package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 数据导出日志表
 * </p>
 *
 * @author System
 * @since 2024-12-19
 */
@TableName("b_data_export_log")
public class DataExportLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务ID
     */
    @TableField("task_id")
    private Long taskId;

    /**
     * 批次号
     */
    @TableField("batch_no")
    private String batchNo;

    /**
     * 导出行数
     */
    @TableField("export_rows")
    private Long exportRows;

    /**
     * 文件路径
     */
    @TableField("file_path")
    private String filePath;

    /**
     * SFTP推送状态：0-未推送，1-推送成功，2-推送失败
     */
    @TableField("sftp_status")
    private Integer sftpStatus;

    /**
     * 执行状态：0-执行中，1-执行成功，2-执行失败
     */
    @TableField("execute_status")
    private Integer executeStatus;

    /**
     * 错误信息
     */
    @TableField("error_msg")
    private String errorMsg;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getExportRows() {
        return exportRows;
    }

    public void setExportRows(Long exportRows) {
        this.exportRows = exportRows;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public Integer getSftpStatus() {
        return sftpStatus;
    }

    public void setSftpStatus(Integer sftpStatus) {
        this.sftpStatus = sftpStatus;
    }

    public Integer getExecuteStatus() {
        return executeStatus;
    }

    public void setExecuteStatus(Integer executeStatus) {
        this.executeStatus = executeStatus;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "DataExportLogPO{" +
                "id=" + id +
                ", taskId=" + taskId +
                ", batchNo='" + batchNo + '\'' +
                ", exportRows=" + exportRows +
                ", filePath='" + filePath + '\'' +
                ", sftpStatus=" + sftpStatus +
                ", executeStatus=" + executeStatus +
                ", errorMsg='" + errorMsg + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", createTime=" + createTime +
                '}';
    }
} 