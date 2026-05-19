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
 * 跑分规则日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_score_opt_log")
public class ScoreOptLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 跑分规则id
     */
    private String scoreRuleId;

    /**
     * 操作人id
     */
    private String optUserId;

    /**
     * 操作人姓名
     */
    private String optUserName;

    /**
     * 删除标志；1-正常；9-删除；
     */
    private Integer isDel;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 跑分时间 格式HH:mm
     */
    private String startTime;

    /**
     * 规则展示信息
     */
    private String conditionShowInfo;

    /**
     * 商户编号
     */
    private String cid;

    /**
     * 账户标识
     */
    private String apicode;

    /**
     * 策略产品展示信息
     */
    private String strategyProductShow;

    /**
     * 开启状态 1-开启；2-禁用；3-开启中
     */
    @TableField("`status`")
    private Integer status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScoreRuleId() {
        return scoreRuleId;
    }

    public void setScoreRuleId(String scoreRuleId) {
        this.scoreRuleId = scoreRuleId;
    }

    public String getOptUserId() {
        return optUserId;
    }

    public void setOptUserId(String optUserId) {
        this.optUserId = optUserId;
    }

    public String getOptUserName() {
        return optUserName;
    }

    public void setOptUserName(String optUserName) {
        this.optUserName = optUserName;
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

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getConditionShowInfo() {
        return conditionShowInfo;
    }

    public void setConditionShowInfo(String conditionShowInfo) {
        this.conditionShowInfo = conditionShowInfo;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getApicode() {
        return apicode;
    }

    public void setApicode(String apicode) {
        this.apicode = apicode;
    }

    public String getStrategyProductShow() {
        return strategyProductShow;
    }

    public void setStrategyProductShow(String strategyProductShow) {
        this.strategyProductShow = strategyProductShow;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ScoreOptLogPO{" +
        "id = " + id +
        ", scoreRuleId = " + scoreRuleId +
        ", optUserId = " + optUserId +
        ", optUserName = " + optUserName +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", ruleName = " + ruleName +
        ", startTime = " + startTime +
        ", conditionShowInfo = " + conditionShowInfo +
        ", cid = " + cid +
        ", apicode = " + apicode +
        ", strategyProductShow = " + strategyProductShow +
        ", status = " + status +
        "}";
    }
}
