package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_task_result_preview")
public class MarketingTaskResultPreviewPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * b_marketing_task表id
     */
    private Long taskId;

    /**
     * stra_his_file表id
     */
    private Long fileId;

    /**
     * 任务批次号
     */
    private String batchNumber;

    /**
     * 内容
     */
    private String content;

    /**
     * 是否是表头 1-表头
     */
    private Integer isTitle;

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

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getIsTitle() {
        return isTitle;
    }

    public void setIsTitle(Integer isTitle) {
        this.isTitle = isTitle;
    }

    @Override
    public String toString() {
        return "MarketingTaskResultPreviewPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", taskId = " + taskId +
        ", fileId = " + fileId +
        ", batchNumber = " + batchNumber +
        ", content = " + content +
        ", isTitle = " + isTitle +
        "}";
    }
}
