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
 * 任务表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_task")
public class MarketingTaskPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 批次号
     */
    private String batchNumber;

    private String fileName;

    /**
     * 文件id
     */
    private Integer fileId;

    /**
     * 入参加密方式
     */
    private String requestCode;

    /**
     * 策略编号
     */
    private String strategyId;

    /**
     * 产品信息
     */
    private String productInfo;

    /**
     * 监控周期:0.日,1.周,2.月
     */
    private String frequency;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 监控状态 （0：监控任务待配置，1：监控中，2：停止监控，3：监控任务配置异常，4：监控到期）
     */
    private Integer monitorStatus;

    /**
     * 任务状态 0删除，1正常,2-禁用
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 任务上传数据量
     */
    private Integer taskNumber;

    /**
     * 去重后实际数量
     */
    private Integer actualNumber;

    private String strategyName;

    private String closeDate;

    private String startDate;

    /**
     * 异常信息详情
     */
    private String errorMessage;

    /**
     * 客户批次号
     */
    private String cusBatch;

    /**
     * 1：一次性查询 2：首次全量，再定期监控变动数据 3：严格定期监控变动数据 4：全量数据定期监控
     */
    private Integer monitorType;

    private Integer increment;

    private Integer monitorModel;

    private Integer isCheck;

    /**
     * 1：cell修复id  2：id修复cell
     */
    private Integer isRepair;

    /**
     * 分片自增id
     */
    private Long contextId;

    /**
     * 跑分类型  0 有策略跑分 1 无策略不跑分 2 数据产品跑分
     */
    private Integer taskType;

    private String cycleDay;

    /**
     * 任务开启时间
     */
    private String startTime;

    /**
     * 任务优先级
     */
    private Integer priority;

    /**
     * 是否线上跑分1-线上；2-离线
     */
    private Integer isOnline;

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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Integer getFileId() {
        return fileId;
    }

    public void setFileId(Integer fileId) {
        this.fileId = fileId;
    }

    public String getRequestCode() {
        return requestCode;
    }

    public void setRequestCode(String requestCode) {
        this.requestCode = requestCode;
    }

    public String getStrategyId() {
        return strategyId;
    }

    public void setStrategyId(String strategyId) {
        this.strategyId = strategyId;
    }

    public String getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(String productInfo) {
        this.productInfo = productInfo;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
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

    public Integer getMonitorStatus() {
        return monitorStatus;
    }

    public void setMonitorStatus(Integer monitorStatus) {
        this.monitorStatus = monitorStatus;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getTaskNumber() {
        return taskNumber;
    }

    public void setTaskNumber(Integer taskNumber) {
        this.taskNumber = taskNumber;
    }

    public Integer getActualNumber() {
        return actualNumber;
    }

    public void setActualNumber(Integer actualNumber) {
        this.actualNumber = actualNumber;
    }

    public String getStrategyName() {
        return strategyName;
    }

    public void setStrategyName(String strategyName) {
        this.strategyName = strategyName;
    }

    public String getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(String closeDate) {
        this.closeDate = closeDate;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getCusBatch() {
        return cusBatch;
    }

    public void setCusBatch(String cusBatch) {
        this.cusBatch = cusBatch;
    }

    public Integer getMonitorType() {
        return monitorType;
    }

    public void setMonitorType(Integer monitorType) {
        this.monitorType = monitorType;
    }

    public Integer getIncrement() {
        return increment;
    }

    public void setIncrement(Integer increment) {
        this.increment = increment;
    }

    public Integer getMonitorModel() {
        return monitorModel;
    }

    public void setMonitorModel(Integer monitorModel) {
        this.monitorModel = monitorModel;
    }

    public Integer getIsCheck() {
        return isCheck;
    }

    public void setIsCheck(Integer isCheck) {
        this.isCheck = isCheck;
    }

    public Integer getIsRepair() {
        return isRepair;
    }

    public void setIsRepair(Integer isRepair) {
        this.isRepair = isRepair;
    }

    public Long getContextId() {
        return contextId;
    }

    public void setContextId(Long contextId) {
        this.contextId = contextId;
    }

    public Integer getTaskType() {
        return taskType;
    }

    public void setTaskType(Integer taskType) {
        this.taskType = taskType;
    }

    public String getCycleDay() {
        return cycleDay;
    }

    public void setCycleDay(String cycleDay) {
        this.cycleDay = cycleDay;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public Integer getIsOnline() {
        return isOnline;
    }

    public void setIsOnline(Integer isOnline) {
        this.isOnline = isOnline;
    }

    @Override
    public String toString() {
        return "MarketingTaskPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", batchNumber = " + batchNumber +
        ", fileName = " + fileName +
        ", fileId = " + fileId +
        ", requestCode = " + requestCode +
        ", strategyId = " + strategyId +
        ", productInfo = " + productInfo +
        ", frequency = " + frequency +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", monitorStatus = " + monitorStatus +
        ", status = " + status +
        ", taskNumber = " + taskNumber +
        ", actualNumber = " + actualNumber +
        ", strategyName = " + strategyName +
        ", closeDate = " + closeDate +
        ", startDate = " + startDate +
        ", errorMessage = " + errorMessage +
        ", cusBatch = " + cusBatch +
        ", monitorType = " + monitorType +
        ", increment = " + increment +
        ", monitorModel = " + monitorModel +
        ", isCheck = " + isCheck +
        ", isRepair = " + isRepair +
        ", contextId = " + contextId +
        ", taskType = " + taskType +
        ", cycleDay = " + cycleDay +
        ", startTime = " + startTime +
        ", priority = " + priority +
        ", isOnline = " + isOnline +
        "}";
    }
}
