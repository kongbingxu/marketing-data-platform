package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 执行状态表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_task_status")
public class TaskStatusPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    private String batchNumber;

    /**
     * 全量执行状态：1已执行，2执行失败
     */
    private Integer allStatus;

    @TableField(fill = FieldFill.INSERT)
    private String createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

    /**
     * 增量有变动日期
     */
    private String incrDate;

    /**
     * 增量执行状态：1已执行，2执行失败
     */
    private Integer incrStatus;

    private Integer onceStatus;

    private Integer fileId;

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

    public Integer getAllStatus() {
        return allStatus;
    }

    public void setAllStatus(Integer allStatus) {
        this.allStatus = allStatus;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getIncrDate() {
        return incrDate;
    }

    public void setIncrDate(String incrDate) {
        this.incrDate = incrDate;
    }

    public Integer getIncrStatus() {
        return incrStatus;
    }

    public void setIncrStatus(Integer incrStatus) {
        this.incrStatus = incrStatus;
    }

    public Integer getOnceStatus() {
        return onceStatus;
    }

    public void setOnceStatus(Integer onceStatus) {
        this.onceStatus = onceStatus;
    }

    public Integer getFileId() {
        return fileId;
    }

    public void setFileId(Integer fileId) {
        this.fileId = fileId;
    }

    @Override
    public String toString() {
        return "TaskStatusPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", batchNumber = " + batchNumber +
        ", allStatus = " + allStatus +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", incrDate = " + incrDate +
        ", incrStatus = " + incrStatus +
        ", onceStatus = " + onceStatus +
        ", fileId = " + fileId +
        "}";
    }
}
