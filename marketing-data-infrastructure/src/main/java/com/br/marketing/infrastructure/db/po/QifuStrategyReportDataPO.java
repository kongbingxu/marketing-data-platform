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
 * 360策略效果数据报表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_qifu_strategy_report_data")
public class QifuStrategyReportDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 策略月份
     */
    private String strategyMonth;

    /**
     * 更新日期
     */
    private String updateDate;

    /**
     * 画布名称
     */
    private String canvasName;

    /**
     * 代运营供应商
     */
    private String supplier;

    /**
     * 分组
     */
    private String groupName;

    /**
     * 名单量
     */
    private String userCount;

    /**
     * 完件用户数
     */
    private String applySubmitUserCount;

    /**
     * 授信用户数
     */
    private String creditSuccessUserCount;

    /**
     * 完件率
     */
    private String applySubmitRate;

    /**
     * 通过率
     */
    private String passRate;

    /**
     * 授信率
     */
    private String creditSuccessRate;

    /**
     * delta 完件率
     */
    private String deltaApplySubmitRate;

    /**
     * delta 授信率
     */
    private String deltaCreditSuccessRate;

    /**
     * delta 完件量
     */
    private String deltaApplySubmitCount;

    /**
     * delta 授信量
     */
    private String deltaCreditSuccessCount;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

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

    public String getStrategyMonth() {
        return strategyMonth;
    }

    public void setStrategyMonth(String strategyMonth) {
        this.strategyMonth = strategyMonth;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public String getCanvasName() {
        return canvasName;
    }

    public void setCanvasName(String canvasName) {
        this.canvasName = canvasName;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getUserCount() {
        return userCount;
    }

    public void setUserCount(String userCount) {
        this.userCount = userCount;
    }

    public String getApplySubmitUserCount() {
        return applySubmitUserCount;
    }

    public void setApplySubmitUserCount(String applySubmitUserCount) {
        this.applySubmitUserCount = applySubmitUserCount;
    }

    public String getCreditSuccessUserCount() {
        return creditSuccessUserCount;
    }

    public void setCreditSuccessUserCount(String creditSuccessUserCount) {
        this.creditSuccessUserCount = creditSuccessUserCount;
    }

    public String getApplySubmitRate() {
        return applySubmitRate;
    }

    public void setApplySubmitRate(String applySubmitRate) {
        this.applySubmitRate = applySubmitRate;
    }

    public String getPassRate() {
        return passRate;
    }

    public void setPassRate(String passRate) {
        this.passRate = passRate;
    }

    public String getCreditSuccessRate() {
        return creditSuccessRate;
    }

    public void setCreditSuccessRate(String creditSuccessRate) {
        this.creditSuccessRate = creditSuccessRate;
    }

    public String getDeltaApplySubmitRate() {
        return deltaApplySubmitRate;
    }

    public void setDeltaApplySubmitRate(String deltaApplySubmitRate) {
        this.deltaApplySubmitRate = deltaApplySubmitRate;
    }

    public String getDeltaCreditSuccessRate() {
        return deltaCreditSuccessRate;
    }

    public void setDeltaCreditSuccessRate(String deltaCreditSuccessRate) {
        this.deltaCreditSuccessRate = deltaCreditSuccessRate;
    }

    public String getDeltaApplySubmitCount() {
        return deltaApplySubmitCount;
    }

    public void setDeltaApplySubmitCount(String deltaApplySubmitCount) {
        this.deltaApplySubmitCount = deltaApplySubmitCount;
    }

    public String getDeltaCreditSuccessCount() {
        return deltaCreditSuccessCount;
    }

    public void setDeltaCreditSuccessCount(String deltaCreditSuccessCount) {
        this.deltaCreditSuccessCount = deltaCreditSuccessCount;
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

    @Override
    public String toString() {
        return "QifuStrategyReportDataPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", strategyMonth = " + strategyMonth +
        ", updateDate = " + updateDate +
        ", canvasName = " + canvasName +
        ", supplier = " + supplier +
        ", groupName = " + groupName +
        ", userCount = " + userCount +
        ", applySubmitUserCount = " + applySubmitUserCount +
        ", creditSuccessUserCount = " + creditSuccessUserCount +
        ", applySubmitRate = " + applySubmitRate +
        ", passRate = " + passRate +
        ", creditSuccessRate = " + creditSuccessRate +
        ", deltaApplySubmitRate = " + deltaApplySubmitRate +
        ", deltaCreditSuccessRate = " + deltaCreditSuccessRate +
        ", deltaApplySubmitCount = " + deltaApplySubmitCount +
        ", deltaCreditSuccessCount = " + deltaCreditSuccessCount +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
