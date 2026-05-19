package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 日志记录表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("load_result")
public class LoadResultPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    private String cusBatch;

    private String fileName;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 状态，1成功，0失败
     */
    @TableField("`status`")
    private String status;

    private String complete;

    private String batchNumber;

    private Integer actualNumber;

    private Integer taskNumber;

    /**
     * 文件类型：delete：剔除文件
     */
    @TableField("`type`")
    private String type;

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

    public String getCusBatch() {
        return cusBatch;
    }

    public void setCusBatch(String cusBatch) {
        this.cusBatch = cusBatch;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public Integer getActualNumber() {
        return actualNumber;
    }

    public void setActualNumber(Integer actualNumber) {
        this.actualNumber = actualNumber;
    }

    public Integer getTaskNumber() {
        return taskNumber;
    }

    public void setTaskNumber(Integer taskNumber) {
        this.taskNumber = taskNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "LoadResultPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", cusBatch = " + cusBatch +
        ", fileName = " + fileName +
        ", message = " + message +
        ", status = " + status +
        ", complete = " + complete +
        ", batchNumber = " + batchNumber +
        ", actualNumber = " + actualNumber +
        ", taskNumber = " + taskNumber +
        ", type = " + type +
        "}";
    }
}
