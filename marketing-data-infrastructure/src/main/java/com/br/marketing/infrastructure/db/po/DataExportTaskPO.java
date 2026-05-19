package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 数据导出任务表
 * </p>
 *
 * @author System
 * @since 2024-12-19
 */
@TableName("b_data_export_task")
public class DataExportTaskPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务名称
     */
    @TableField("task_name")
    private String taskName;

    /**
     * 数据源名称(marketing_tikv/marketing_bi等)
     */
    @TableField("data_source")
    private String dataSource;

    /**
     * 导出表头(逗号分隔)
     */
    @TableField("export_headers")
    private String exportHeaders;

    /**
     * 字段映射关系JSON
     */
    @TableField("field_mapping")
    private String fieldMapping;

    /**
     * 查询条件配置JSON
     */
    @TableField("query_condition")
    private String queryCondition;

    /**
     * 预估数据量
     */
    @TableField("estimated_rows")
    private Long estimatedRows;

    /**
     * 导出文件名
     */
    @TableField("file_name_template")
    private String fileNameTemplate;

    /**
     * 状态:1-启用,0-禁用
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    @TableField(value = "create_by", fill = FieldFill.INSERT)
    private String createBy;

    /**
     * 更新人
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 任务规则
     */
    @TableField("task_rule")
    private String taskRule;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getExportHeaders() {
        return exportHeaders;
    }

    public void setExportHeaders(String exportHeaders) {
        this.exportHeaders = exportHeaders;
    }

    public String getFieldMapping() {
        return fieldMapping;
    }

    public void setFieldMapping(String fieldMapping) {
        this.fieldMapping = fieldMapping;
    }

    public String getQueryCondition() {
        return queryCondition;
    }

    public void setQueryCondition(String queryCondition) {
        this.queryCondition = queryCondition;
    }

    public Long getEstimatedRows() {
        return estimatedRows;
    }

    public void setEstimatedRows(Long estimatedRows) {
        this.estimatedRows = estimatedRows;
    }

    public String getFileNameTemplate() {
        return fileNameTemplate;
    }

    public void setFileNameTemplate(String fileNameTemplate) {
        this.fileNameTemplate = fileNameTemplate;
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

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getTaskRule() {
        return taskRule;
    }

    public void setTaskRule(String taskRule) {
        this.taskRule = taskRule;
    }

    @Override
    public String toString() {
        return "DataExportTaskPO{" +
                "id=" + id +
                ", taskName='" + taskName + '\'' +
                ", dataSource='" + dataSource + '\'' +
                ", exportHeaders='" + exportHeaders + '\'' +
                ", fieldMapping='" + fieldMapping + '\'' +
                ", queryCondition='" + queryCondition + '\'' +
                ", estimatedRows=" + estimatedRows +
                ", fileNameTemplate='" + fileNameTemplate + '\'' +
                ", taskRule='" + taskRule + '\'' +
                ", status=" + status +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", createBy='" + createBy + '\'' +
                ", updateBy='" + updateBy + '\'' +
                '}';
    }
} 