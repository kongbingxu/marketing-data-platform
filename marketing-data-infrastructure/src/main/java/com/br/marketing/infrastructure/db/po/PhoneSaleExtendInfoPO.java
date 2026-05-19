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
 * 电销扩展表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_phone_sale_extend_info")
public class PhoneSaleExtendInfoPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 案件编号
     */
    private String custNum;

    /**
     * 手机号
     */
    private String cell;

    /**
     * taskId
     */
    private String taskId;

    /**
     * 场景
     */
    private String userType;

    /**
     * 数据上传日期
     */
    private String appletDate;

    /**
     * 数据上传时间
     */
    private String appletTime;

    /**
     * 状态 a,b
     */
    @TableField("`status`")
    private String status;

    /**
     * 1-未推送；2-推送成功；3-推送失败
     */
    private Integer pStatus;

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
     * 客户传输节点
     */
    @TableField("`type`")
    private String type;

    /**
     * 电销节点
     */
    private String dxType;

    /**
     * 1-实时推送;0-非实时推送
     */
    private String transformType;

    /**
     * 源数据id
     */
    private Long sourceId;

    /**
     * 推送电销时间
     */
    private LocalDateTime pushDxTime;

    /**
     * 冗余信息
     */
    private String redundancyField;

    /**
     * null或者1——人工批量和人工单条，2——ibu定制人工批量接口
     */
    private Integer interfaceType;

    /**
     * 电销业务线使用的场景
     */
    private String dxUserType;

    /**
     * 组号，默认组号为0
     */
    private Integer groupNo;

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

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getAppletDate() {
        return appletDate;
    }

    public void setAppletDate(String appletDate) {
        this.appletDate = appletDate;
    }

    public String getAppletTime() {
        return appletTime;
    }

    public void setAppletTime(String appletTime) {
        this.appletTime = appletTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getpStatus() {
        return pStatus;
    }

    public void setpStatus(Integer pStatus) {
        this.pStatus = pStatus;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDxType() {
        return dxType;
    }

    public void setDxType(String dxType) {
        this.dxType = dxType;
    }

    public String getTransformType() {
        return transformType;
    }

    public void setTransformType(String transformType) {
        this.transformType = transformType;
    }

    public Long getSourceId() {
        return sourceId;
    }

    public void setSourceId(Long sourceId) {
        this.sourceId = sourceId;
    }

    public LocalDateTime getPushDxTime() {
        return pushDxTime;
    }

    public void setPushDxTime(LocalDateTime pushDxTime) {
        this.pushDxTime = pushDxTime;
    }

    public String getRedundancyField() {
        return redundancyField;
    }

    public void setRedundancyField(String redundancyField) {
        this.redundancyField = redundancyField;
    }

    public Integer getInterfaceType() {
        return interfaceType;
    }

    public void setInterfaceType(Integer interfaceType) {
        this.interfaceType = interfaceType;
    }

    public String getDxUserType() {
        return dxUserType;
    }

    public void setDxUserType(String dxUserType) {
        this.dxUserType = dxUserType;
    }

    public Integer getGroupNo() {
        return groupNo;
    }

    public void setGroupNo(Integer groupNo) {
        this.groupNo = groupNo;
    }

    @Override
    public String toString() {
        return "PhoneSaleExtendInfoPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", custNum = " + custNum +
        ", cell = " + cell +
        ", taskId = " + taskId +
        ", userType = " + userType +
        ", appletDate = " + appletDate +
        ", appletTime = " + appletTime +
        ", status = " + status +
        ", pStatus = " + pStatus +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", type = " + type +
        ", dxType = " + dxType +
        ", transformType = " + transformType +
        ", sourceId = " + sourceId +
        ", pushDxTime = " + pushDxTime +
        ", redundancyField = " + redundancyField +
        ", interfaceType = " + interfaceType +
        ", dxUserType = " + dxUserType +
        ", groupNo = " + groupNo +
        "}";
    }
}
