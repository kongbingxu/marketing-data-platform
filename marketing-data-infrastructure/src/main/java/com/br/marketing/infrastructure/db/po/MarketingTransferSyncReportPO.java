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
 * 转化数据统计报表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_transfer_sync_report")
public class MarketingTransferSyncReportPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户编号
     */
    private String cid;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 客户名称
     */
    private String shortName;

    /**
     * 上传日期
     */
    private String appletDate;

    /**
     * 场景
     */
    private String userType;

    /**
     * 转化数据量
     */
    private Integer dataCount;

    /**
     * 上传开始时间
     */
    private LocalDateTime appletBeginTime;

    /**
     * 上传结束时间
     */
    private LocalDateTime appletEndTime;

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

    /**
     * 备注
     */
    private String remark;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getAppletDate() {
        return appletDate;
    }

    public void setAppletDate(String appletDate) {
        this.appletDate = appletDate;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public Integer getDataCount() {
        return dataCount;
    }

    public void setDataCount(Integer dataCount) {
        this.dataCount = dataCount;
    }

    public LocalDateTime getAppletBeginTime() {
        return appletBeginTime;
    }

    public void setAppletBeginTime(LocalDateTime appletBeginTime) {
        this.appletBeginTime = appletBeginTime;
    }

    public LocalDateTime getAppletEndTime() {
        return appletEndTime;
    }

    public void setAppletEndTime(LocalDateTime appletEndTime) {
        this.appletEndTime = appletEndTime;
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "MarketingTransferSyncReportPO{" +
        "id = " + id +
        ", cid = " + cid +
        ", apiCode = " + apiCode +
        ", shortName = " + shortName +
        ", appletDate = " + appletDate +
        ", userType = " + userType +
        ", dataCount = " + dataCount +
        ", appletBeginTime = " + appletBeginTime +
        ", appletEndTime = " + appletEndTime +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", remark = " + remark +
        "}";
    }
}
