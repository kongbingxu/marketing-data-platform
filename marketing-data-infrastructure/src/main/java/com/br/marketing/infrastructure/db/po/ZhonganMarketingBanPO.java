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
 * 众安不营销记录表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_zhongan_marketing_ban")
public class ZhonganMarketingBanPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * apiCode
     */
    private String apiCode;

    /**
     * 案件
     */
    private String custNum;

    /**
     * 手机号
     */
    private String cell;

    /**
     * 场景
     */
    private String userType;

    /**
     * taskid
     */
    private String taskId;

    /**
     * 请求id
     */
    private String requestId;

    /**
     * 数据上传日期
     */
    private String appletDate;

    /**
     * 撞库日期
     */
    private String zkDate;

    /**
     * 推送客服黑名单状态1-未推送；2-推送
     */
    private Integer pushStatus;

    /**
     * 推送时间
     */
    private LocalDateTime pushTime;

    /**
     * 上传数据id
     */
    private String initId;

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

    public String getCustNum() {
        return custNum;
    }

    public void setCustNum(String custNum) {
        this.custNum = custNum;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getAppletDate() {
        return appletDate;
    }

    public void setAppletDate(String appletDate) {
        this.appletDate = appletDate;
    }

    public String getZkDate() {
        return zkDate;
    }

    public void setZkDate(String zkDate) {
        this.zkDate = zkDate;
    }

    public Integer getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(Integer pushStatus) {
        this.pushStatus = pushStatus;
    }

    public LocalDateTime getPushTime() {
        return pushTime;
    }

    public void setPushTime(LocalDateTime pushTime) {
        this.pushTime = pushTime;
    }

    public String getInitId() {
        return initId;
    }

    public void setInitId(String initId) {
        this.initId = initId;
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
        return "ZhonganMarketingBanPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", custNum = " + custNum +
        ", cell = " + cell +
        ", userType = " + userType +
        ", taskId = " + taskId +
        ", requestId = " + requestId +
        ", appletDate = " + appletDate +
        ", zkDate = " + zkDate +
        ", pushStatus = " + pushStatus +
        ", pushTime = " + pushTime +
        ", initId = " + initId +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
