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
 * 客户上传数据明细表基表
 * </p>
 *
 * @author WJM
 * @since 2024-05-21
 */
@TableName("b_marketing_sync")
public class MarketingSyncPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 客户批次号
     */
    private String cusBatch;

    /**
     * 请求批次
     */
    private String requestBatch;

    /**
     * 用户唯一编号
     */
    private String custNum;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 姓名
     */
    @TableField("`name`")
    private String name;

    /**
     * 电话
     */
    private String cell;

    /**
     * 手机号md5
     */
    private String cellMd5;

    /**
     * 手机号sha256
     */
    private String cellSha256;

    /**
     * 手机号原始值
     */
    private String cellOriginal;

    /**
     * 身份证号原始值
     */
    private String idCardOriginal;

    /**
     * 姓名原始值
     */
    private String nameOriginal;

    /**
     * 操作类型
     */
    private String operateType;

    /**
     * 场景
     */
    private String groupType;

    /**
     * 新场景-替代group_type
     */
    private String userType;

    /**
     * 日期
     */
    private String registerDate;

    /**
     * 预留字段1
     */
    private String reserveField1;

    /**
     * 预留字段2
     */
    private String reserveField2;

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
     * 执行日期
     */
    private String appletDate;

    /**
     * 预留剔除状态字段 1：正常，2：剔除
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 类型 MD5、Sha256
     */
    private String failType;

    /**
     * 是否重复 1-未去重; 2-不重复;3-重复;
     */
    private Integer isRepeat;

    /**
     * 用户上传时间
     */
    private LocalDateTime appletTime;

    /**
     * 是否导入任务数据 1-未导入;2-导入
     */
    private Integer isTask;

    /**
     * 导入任务用户表时间
     */
    private LocalDateTime taskTime;

    public Long getId() {
        return id;
    }

    public String getCellOriginal() {
        return cellOriginal;
    }

    public void setCellOriginal(String cellOriginal) {
        this.cellOriginal = cellOriginal;
    }

    public String getIdCardOriginal() {
        return idCardOriginal;
    }

    public void setIdCardOriginal(String idCardOriginal) {
        this.idCardOriginal = idCardOriginal;
    }

    public String getNameOriginal() {
        return nameOriginal;
    }

    public void setNameOriginal(String nameOriginal) {
        this.nameOriginal = nameOriginal;
    }

    public String getOperateType() {
        return operateType;
    }

    public void setOperateType(String operateType) {
        this.operateType = operateType;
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

    public String getCusBatch() {
        return cusBatch;
    }

    public void setCusBatch(String cusBatch) {
        this.cusBatch = cusBatch;
    }

    public String getRequestBatch() {
        return requestBatch;
    }

    public void setRequestBatch(String requestBatch) {
        this.requestBatch = requestBatch;
    }

    public String getCustNum() {
        return custNum;
    }

    public void setCustNum(String custNum) {
        this.custNum = custNum;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getCellMd5() {
        return cellMd5;
    }

    public void setCellMd5(String cellMd5) {
        this.cellMd5 = cellMd5;
    }

    public String getCellSha256() {
        return cellSha256;
    }

    public void setCellSha256(String cellSha256) {
        this.cellSha256 = cellSha256;
    }

    public String getGroupType() {
        return groupType;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(String registerDate) {
        this.registerDate = registerDate;
    }

    public String getReserveField1() {
        return reserveField1;
    }

    public void setReserveField1(String reserveField1) {
        this.reserveField1 = reserveField1;
    }

    public String getReserveField2() {
        return reserveField2;
    }

    public void setReserveField2(String reserveField2) {
        this.reserveField2 = reserveField2;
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

    public String getAppletDate() {
        return appletDate;
    }

    public void setAppletDate(String appletDate) {
        this.appletDate = appletDate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getFailType() {
        return failType;
    }

    public void setFailType(String failType) {
        this.failType = failType;
    }

    public Integer getIsRepeat() {
        return isRepeat;
    }

    public void setIsRepeat(Integer isRepeat) {
        this.isRepeat = isRepeat;
    }

    public LocalDateTime getAppletTime() {
        return appletTime;
    }

    public void setAppletTime(LocalDateTime appletTime) {
        this.appletTime = appletTime;
    }

    public Integer getIsTask() {
        return isTask;
    }

    public void setIsTask(Integer isTask) {
        this.isTask = isTask;
    }

    public LocalDateTime getTaskTime() {
        return taskTime;
    }

    public void setTaskTime(LocalDateTime taskTime) {
        this.taskTime = taskTime;
    }

    @Override
    public String toString() {
        return "MarketingSyncPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", cusBatch = " + cusBatch +
        ", requestBatch = " + requestBatch +
        ", custNum = " + custNum +
        ", idCard = " + idCard +
        ", name = " + name +
        ", cell = " + cell +
        ", cellMd5 = " + cellMd5 +
        ", cellSha256 = " + cellSha256 +
        ", groupType = " + groupType +
        ", userType = " + userType +
        ", registerDate = " + registerDate +
        ", reserveField1 = " + reserveField1 +
        ", reserveField2 = " + reserveField2 +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", appletDate = " + appletDate +
        ", status = " + status +
        ", failType = " + failType +
        ", isRepeat = " + isRepeat +
        ", appletTime = " + appletTime +
        ", isTask = " + isTask +
        ", taskTime = " + taskTime +
        "}";
    }
}
