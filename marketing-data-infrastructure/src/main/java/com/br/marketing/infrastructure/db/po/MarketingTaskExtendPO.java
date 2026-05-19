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
 * 
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_task_extend")
public class MarketingTaskExtendPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * b_marketing_task表id
     */
    private Long taskId;

    private String cusTaskId;

    /**
     * 规则id
     */
    private Long ruleId;

    /**
     * 场景
     */
    private String groupType;

    /**
     * 1-有效；9-删除
     */
    private Integer isDel;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 上传时间
     */
    private String uploadTime;

    /**
     * 扩展表头字段
     */
    private String extendShowTitle;

    /**
     * 策略产品变量信息
     */
    private String strategyProductJson;

    /**
     * 数据条件
     */
    private String dataCondition;

    /**
     * 数据条件类型1-自动；2-手动
     */
    private Integer conditionType;

    /**
     * 数据范围展示
     */
    private String conditionInfoShow;

    /**
     * 扩展信息字段
     */
    private String extendConfigInfo;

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

    public String getCusTaskId() {
        return cusTaskId;
    }

    public void setCusTaskId(String cusTaskId) {
        this.cusTaskId = cusTaskId;
    }

    public Long getRuleId() {
        return ruleId;
    }

    public void setRuleId(Long ruleId) {
        this.ruleId = ruleId;
    }

    public String getGroupType() {
        return groupType;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    public Integer getIsDel() {
        return isDel;
    }

    public void setIsDel(Integer isDel) {
        this.isDel = isDel;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public String getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(String uploadTime) {
        this.uploadTime = uploadTime;
    }

    public String getExtendShowTitle() {
        return extendShowTitle;
    }

    public void setExtendShowTitle(String extendShowTitle) {
        this.extendShowTitle = extendShowTitle;
    }

    public String getStrategyProductJson() {
        return strategyProductJson;
    }

    public void setStrategyProductJson(String strategyProductJson) {
        this.strategyProductJson = strategyProductJson;
    }

    public String getDataCondition() {
        return dataCondition;
    }

    public void setDataCondition(String dataCondition) {
        this.dataCondition = dataCondition;
    }

    public Integer getConditionType() {
        return conditionType;
    }

    public void setConditionType(Integer conditionType) {
        this.conditionType = conditionType;
    }

    public String getConditionInfoShow() {
        return conditionInfoShow;
    }

    public void setConditionInfoShow(String conditionInfoShow) {
        this.conditionInfoShow = conditionInfoShow;
    }

    public String getExtendConfigInfo() {
        return extendConfigInfo;
    }

    public void setExtendConfigInfo(String extendConfigInfo) {
        this.extendConfigInfo = extendConfigInfo;
    }

    @Override
    public String toString() {
        return "MarketingTaskExtendPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", taskId = " + taskId +
        ", cusTaskId = " + cusTaskId +
        ", ruleId = " + ruleId +
        ", groupType = " + groupType +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", uploadTime = " + uploadTime +
        ", extendShowTitle = " + extendShowTitle +
        ", strategyProductJson = " + strategyProductJson +
        ", dataCondition = " + dataCondition +
        ", conditionType = " + conditionType +
        ", conditionInfoShow = " + conditionInfoShow +
        ", extendConfigInfo = " + extendConfigInfo +
        "}";
    }
}
