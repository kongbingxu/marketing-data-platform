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
 * 携程百万量级转化统计报表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_xiecheng_statistics_report")
public class XiechengStatisticsReportPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 日期T-1
     */
    private String reportTime;

    /**
     * 上报量级
     */
    private String uploadCount;

    /**
     * 上报进入首页量级
     */
    private String reportedHomePageCount;

    /**
     * 上报进件发起量级
     */
    private String reportedInitiateCount;

    /**
     * 上报进件成功量级
     */
    private String reportedSuccessCount;

    /**
     * 上报授信量级
     */
    private String reportedCreditCount;

    /**
     * 上报提现量级
     */
    private String reportedDrawingsCount;

    /**
     * 上报百万量级授信量
     */
    private String reportedMillionCreditCount;

    /**
     * 外呼量级
     */
    private String outboundCount;

    /**
     * 外呼进入首页量级
     */
    private String outboundHomePageCount;

    /**
     * 外呼进件发起量级
     */
    private String outboundInitiateCount;

    /**
     * 外呼进件成功量级
     */
    private String outboundSuccessCount;

    /**
     * 外呼授信量级
     */
    private String outboundCreditCount;

    /**
     * 外呼提现量级
     */
    private String outboundDrawingsCount;

    /**
     * 外呼百万量级授信量
     */
    private String outboundMillionCreditCount;

    /**
     * 描述
     */
    private String remark;

    /**
     * 状态 0-正常 1-删除
     */
    private Integer isDelete;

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

    public String getReportTime() {
        return reportTime;
    }

    public void setReportTime(String reportTime) {
        this.reportTime = reportTime;
    }

    public String getUploadCount() {
        return uploadCount;
    }

    public void setUploadCount(String uploadCount) {
        this.uploadCount = uploadCount;
    }

    public String getReportedHomePageCount() {
        return reportedHomePageCount;
    }

    public void setReportedHomePageCount(String reportedHomePageCount) {
        this.reportedHomePageCount = reportedHomePageCount;
    }

    public String getReportedInitiateCount() {
        return reportedInitiateCount;
    }

    public void setReportedInitiateCount(String reportedInitiateCount) {
        this.reportedInitiateCount = reportedInitiateCount;
    }

    public String getReportedSuccessCount() {
        return reportedSuccessCount;
    }

    public void setReportedSuccessCount(String reportedSuccessCount) {
        this.reportedSuccessCount = reportedSuccessCount;
    }

    public String getReportedCreditCount() {
        return reportedCreditCount;
    }

    public void setReportedCreditCount(String reportedCreditCount) {
        this.reportedCreditCount = reportedCreditCount;
    }

    public String getReportedDrawingsCount() {
        return reportedDrawingsCount;
    }

    public void setReportedDrawingsCount(String reportedDrawingsCount) {
        this.reportedDrawingsCount = reportedDrawingsCount;
    }

    public String getReportedMillionCreditCount() {
        return reportedMillionCreditCount;
    }

    public void setReportedMillionCreditCount(String reportedMillionCreditCount) {
        this.reportedMillionCreditCount = reportedMillionCreditCount;
    }

    public String getOutboundCount() {
        return outboundCount;
    }

    public void setOutboundCount(String outboundCount) {
        this.outboundCount = outboundCount;
    }

    public String getOutboundHomePageCount() {
        return outboundHomePageCount;
    }

    public void setOutboundHomePageCount(String outboundHomePageCount) {
        this.outboundHomePageCount = outboundHomePageCount;
    }

    public String getOutboundInitiateCount() {
        return outboundInitiateCount;
    }

    public void setOutboundInitiateCount(String outboundInitiateCount) {
        this.outboundInitiateCount = outboundInitiateCount;
    }

    public String getOutboundSuccessCount() {
        return outboundSuccessCount;
    }

    public void setOutboundSuccessCount(String outboundSuccessCount) {
        this.outboundSuccessCount = outboundSuccessCount;
    }

    public String getOutboundCreditCount() {
        return outboundCreditCount;
    }

    public void setOutboundCreditCount(String outboundCreditCount) {
        this.outboundCreditCount = outboundCreditCount;
    }

    public String getOutboundDrawingsCount() {
        return outboundDrawingsCount;
    }

    public void setOutboundDrawingsCount(String outboundDrawingsCount) {
        this.outboundDrawingsCount = outboundDrawingsCount;
    }

    public String getOutboundMillionCreditCount() {
        return outboundMillionCreditCount;
    }

    public void setOutboundMillionCreditCount(String outboundMillionCreditCount) {
        this.outboundMillionCreditCount = outboundMillionCreditCount;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(Integer isDelete) {
        this.isDelete = isDelete;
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
        return "XiechengStatisticsReportPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", reportTime = " + reportTime +
        ", uploadCount = " + uploadCount +
        ", reportedHomePageCount = " + reportedHomePageCount +
        ", reportedInitiateCount = " + reportedInitiateCount +
        ", reportedSuccessCount = " + reportedSuccessCount +
        ", reportedCreditCount = " + reportedCreditCount +
        ", reportedDrawingsCount = " + reportedDrawingsCount +
        ", reportedMillionCreditCount = " + reportedMillionCreditCount +
        ", outboundCount = " + outboundCount +
        ", outboundHomePageCount = " + outboundHomePageCount +
        ", outboundInitiateCount = " + outboundInitiateCount +
        ", outboundSuccessCount = " + outboundSuccessCount +
        ", outboundCreditCount = " + outboundCreditCount +
        ", outboundDrawingsCount = " + outboundDrawingsCount +
        ", outboundMillionCreditCount = " + outboundMillionCreditCount +
        ", remark = " + remark +
        ", isDelete = " + isDelete +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
