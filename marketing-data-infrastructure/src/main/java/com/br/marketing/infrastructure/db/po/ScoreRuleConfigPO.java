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
 * 跑分规则配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_score_rule_config")
public class ScoreRuleConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 规则简拼
     */
    private String ruleNameShort;

    /**
     * 跑分时间 格式HH:mm
     */
    private String startTime;

    /**
     * 策略产品配置信息
     */
    private String strategyProductJson;

    /**
     * 规则信息
     */
    private String conditionInfo;

    /**
     * 策略
     */
    private String strategyId;

    /**
     * 产品信息
     */
    private String productInfo;

    /**
     * 返回用户基本字段表头 字段用逗号分隔
     */
    private String baseInfo;

    /**
     * 规则类型 1-配置策略规则；2-配置产品规则；3-不需调用画像规则
     */
    private Integer ruleType;

    /**
     * 是否有效1-有效；9-无效；
     */
    private Integer isDel;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 任务执行策略 1-一次性全量；2-周期性全量
     */
    private Integer execType;

    /**
     * 周期天数
     */
    private Integer cycleDay;

    private String cycleEndDay;

    /**
     * 推送客户类型 0 文件，1 api 默认支持文件推送
     */
    private Integer pushType;

    /**
     * 跑分类型  0 有策略跑分 1 无策略不跑分 2 数据产品跑分
     */
    private Integer taskType;

    /**
     * 开启状态 1-开启；2-禁用；3-开启中
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 策略产品展示信息，后期有可能维护成需要配置的产品
     */
    private String strategyProductShow;

    /**
     * 3k返回的加密类型 0-不加密；1-MD5；2-sha256
     */
    private Integer threekEncryptType;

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

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getRuleNameShort() {
        return ruleNameShort;
    }

    public void setRuleNameShort(String ruleNameShort) {
        this.ruleNameShort = ruleNameShort;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getStrategyProductJson() {
        return strategyProductJson;
    }

    public void setStrategyProductJson(String strategyProductJson) {
        this.strategyProductJson = strategyProductJson;
    }

    public String getConditionInfo() {
        return conditionInfo;
    }

    public void setConditionInfo(String conditionInfo) {
        this.conditionInfo = conditionInfo;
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

    public String getBaseInfo() {
        return baseInfo;
    }

    public void setBaseInfo(String baseInfo) {
        this.baseInfo = baseInfo;
    }

    public Integer getRuleType() {
        return ruleType;
    }

    public void setRuleType(Integer ruleType) {
        this.ruleType = ruleType;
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

    public Integer getExecType() {
        return execType;
    }

    public void setExecType(Integer execType) {
        this.execType = execType;
    }

    public Integer getCycleDay() {
        return cycleDay;
    }

    public void setCycleDay(Integer cycleDay) {
        this.cycleDay = cycleDay;
    }

    public String getCycleEndDay() {
        return cycleEndDay;
    }

    public void setCycleEndDay(String cycleEndDay) {
        this.cycleEndDay = cycleEndDay;
    }

    public Integer getPushType() {
        return pushType;
    }

    public void setPushType(Integer pushType) {
        this.pushType = pushType;
    }

    public Integer getTaskType() {
        return taskType;
    }

    public void setTaskType(Integer taskType) {
        this.taskType = taskType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public String getStrategyProductShow() {
        return strategyProductShow;
    }

    public void setStrategyProductShow(String strategyProductShow) {
        this.strategyProductShow = strategyProductShow;
    }

    public Integer getThreekEncryptType() {
        return threekEncryptType;
    }

    public void setThreekEncryptType(Integer threekEncryptType) {
        this.threekEncryptType = threekEncryptType;
    }

    public Integer getIsOnline() {
        return isOnline;
    }

    public void setIsOnline(Integer isOnline) {
        this.isOnline = isOnline;
    }

    @Override
    public String toString() {
        return "ScoreRuleConfigPO{" +
        "id = " + id +
        ", ruleName = " + ruleName +
        ", ruleNameShort = " + ruleNameShort +
        ", startTime = " + startTime +
        ", strategyProductJson = " + strategyProductJson +
        ", conditionInfo = " + conditionInfo +
        ", strategyId = " + strategyId +
        ", productInfo = " + productInfo +
        ", baseInfo = " + baseInfo +
        ", ruleType = " + ruleType +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", execType = " + execType +
        ", cycleDay = " + cycleDay +
        ", cycleEndDay = " + cycleEndDay +
        ", pushType = " + pushType +
        ", taskType = " + taskType +
        ", status = " + status +
        ", updateTime = " + updateTime +
        ", strategyProductShow = " + strategyProductShow +
        ", threekEncryptType = " + threekEncryptType +
        ", isOnline = " + isOnline +
        "}";
    }
}
