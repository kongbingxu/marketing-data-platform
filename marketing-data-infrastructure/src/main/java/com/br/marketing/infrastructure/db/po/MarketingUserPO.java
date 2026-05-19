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
 * 用户数据表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_user")
public class MarketingUserPO implements Serializable {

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

    private String cusNum;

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
     * 联系人电话，支持加密
     */
    private String linkmanCell;

    /**
     * 家庭地址
     */
    private String homeAddr;

    /**
     * 家庭座机号
     */
    private String telHome;

    /**
     * 邮箱
     */
    private String mail;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 时间范围。取值：0-5，单位：年；填入相应数字表示查询最近几年的特殊名单服务，未填或填入其它数字表示默认查询所有时间段的标签。
     */
    private Integer timeRange;

    /**
     * 审批通过日期
     */
    private String passDate;

    /**
     * 贷前审批结果
     */
    private String approvalResult;

    /**
     * 贷款到期日期
     */
    private String loanmaturityDate;

    /**
     * 观察日期
     */
    private String userDate;

    /**
     * 解密失败类型 MD5、Sha256、SM3
     */
    private String decodeFailType;

    /**
     * 预留剔除状态字段 1：正常，2：剔除
     */
    @TableField("`status`")
    private Integer status;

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

    public String getCusNum() {
        return cusNum;
    }

    public void setCusNum(String cusNum) {
        this.cusNum = cusNum;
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

    public String getLinkmanCell() {
        return linkmanCell;
    }

    public void setLinkmanCell(String linkmanCell) {
        this.linkmanCell = linkmanCell;
    }

    public String getHomeAddr() {
        return homeAddr;
    }

    public void setHomeAddr(String homeAddr) {
        this.homeAddr = homeAddr;
    }

    public String getTelHome() {
        return telHome;
    }

    public void setTelHome(String telHome) {
        this.telHome = telHome;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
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

    public Integer getTimeRange() {
        return timeRange;
    }

    public void setTimeRange(Integer timeRange) {
        this.timeRange = timeRange;
    }

    public String getPassDate() {
        return passDate;
    }

    public void setPassDate(String passDate) {
        this.passDate = passDate;
    }

    public String getApprovalResult() {
        return approvalResult;
    }

    public void setApprovalResult(String approvalResult) {
        this.approvalResult = approvalResult;
    }

    public String getLoanmaturityDate() {
        return loanmaturityDate;
    }

    public void setLoanmaturityDate(String loanmaturityDate) {
        this.loanmaturityDate = loanmaturityDate;
    }

    public String getUserDate() {
        return userDate;
    }

    public void setUserDate(String userDate) {
        this.userDate = userDate;
    }

    public String getDecodeFailType() {
        return decodeFailType;
    }

    public void setDecodeFailType(String decodeFailType) {
        this.decodeFailType = decodeFailType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MarketingUserPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", batchNumber = " + batchNumber +
        ", cusNum = " + cusNum +
        ", idCard = " + idCard +
        ", name = " + name +
        ", cell = " + cell +
        ", linkmanCell = " + linkmanCell +
        ", homeAddr = " + homeAddr +
        ", telHome = " + telHome +
        ", mail = " + mail +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", timeRange = " + timeRange +
        ", passDate = " + passDate +
        ", approvalResult = " + approvalResult +
        ", loanmaturityDate = " + loanmaturityDate +
        ", userDate = " + userDate +
        ", decodeFailType = " + decodeFailType +
        ", status = " + status +
        "}";
    }
}
