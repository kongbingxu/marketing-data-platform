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
 * 客户转化数据记录表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_transfer_sync_info")
public class MarketingTransferSyncInfoPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * cid
     */
    private String cid;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 请求批次号
     */
    private String requestId;

    /**
     * 机构名称
     */
    private String orgName;

    /**
     * 客户案件编号
     */
    private String custNum;

    /**
     * 数据源
     */
    @TableField("`source`")
    private String source;

    /**
     * 机构运营场景
     */
    private String userType;

    /**
     * 转化节点
     */
    @TableField("`type`")
    private String type;

    /**
     * 客群名称
     */
    private String customName;

    /**
     * 是否注册 1是0否
     */
    private String ifRegister;

    /**
     * 注册时间 yyyy-mm-dd hh:mm:ss:SSS
     */
    private String registerTime;

    /**
     * 是否登录 1是0否
     */
    private String ifLogin;

    /**
     * 登录时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String loginTime;

    /**
     * 是否进件 1是0否
     */
    private String ifApply;

    /**
     * 进件时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String applyDt;

    /**
     * 审批时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String applyTime;

    /**
     * 审批结果 1是0否
     */
    private String applyResult;

    /**
     * 拒绝时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String refuseTime;

    /**
     * 授信时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String auditTime;

    /**
     * 授信总金额
     */
    private String auditAmount;

    /**
     * 是否提现 1是0否
     */
    private String ifLent;

    /**
     * 提现时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String lentTime;

    /**
     * 提现金额
     */
    private String lentAmount;

    /**
     * 未提现额度
     */
    private String unlentAmount;

    /**
     * 是否结清 1是0否
     */
    private String ifSettle;

    /**
     * 结清时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String settleTime;

    /**
     * 活动类型
     */
    private String activity;

    /**
     * 结案状态 0未结案1已结案
     */
    private String caseStatus;

    /**
     * 案件有效性 0无效1有效
     */
    private String caseEffective;

    /**
     * 是否转化 1是0否
     */
    private String ifTransform;

    /**
     * 转化时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String transformTime;

    /**
     * 创建时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String insertTime;

    /**
     * 业务保留字段1
     */
    private String reserveField1;

    /**
     * 业务保留字段2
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
     * 客户请求日期
     */
    private String requestData;

    /**
     * 客户请求时间
     */
    private String requestTime;

    /**
     * 分表cid
     */
    private String tCid;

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

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getCustNum() {
        return custNum;
    }

    public void setCustNum(String custNum) {
        this.custNum = custNum;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCustomName() {
        return customName;
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    public String getIfRegister() {
        return ifRegister;
    }

    public void setIfRegister(String ifRegister) {
        this.ifRegister = ifRegister;
    }

    public String getRegisterTime() {
        return registerTime;
    }

    public void setRegisterTime(String registerTime) {
        this.registerTime = registerTime;
    }

    public String getIfLogin() {
        return ifLogin;
    }

    public void setIfLogin(String ifLogin) {
        this.ifLogin = ifLogin;
    }

    public String getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(String loginTime) {
        this.loginTime = loginTime;
    }

    public String getIfApply() {
        return ifApply;
    }

    public void setIfApply(String ifApply) {
        this.ifApply = ifApply;
    }

    public String getApplyDt() {
        return applyDt;
    }

    public void setApplyDt(String applyDt) {
        this.applyDt = applyDt;
    }

    public String getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(String applyTime) {
        this.applyTime = applyTime;
    }

    public String getApplyResult() {
        return applyResult;
    }

    public void setApplyResult(String applyResult) {
        this.applyResult = applyResult;
    }

    public String getRefuseTime() {
        return refuseTime;
    }

    public void setRefuseTime(String refuseTime) {
        this.refuseTime = refuseTime;
    }

    public String getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(String auditTime) {
        this.auditTime = auditTime;
    }

    public String getAuditAmount() {
        return auditAmount;
    }

    public void setAuditAmount(String auditAmount) {
        this.auditAmount = auditAmount;
    }

    public String getIfLent() {
        return ifLent;
    }

    public void setIfLent(String ifLent) {
        this.ifLent = ifLent;
    }

    public String getLentTime() {
        return lentTime;
    }

    public void setLentTime(String lentTime) {
        this.lentTime = lentTime;
    }

    public String getLentAmount() {
        return lentAmount;
    }

    public void setLentAmount(String lentAmount) {
        this.lentAmount = lentAmount;
    }

    public String getUnlentAmount() {
        return unlentAmount;
    }

    public void setUnlentAmount(String unlentAmount) {
        this.unlentAmount = unlentAmount;
    }

    public String getIfSettle() {
        return ifSettle;
    }

    public void setIfSettle(String ifSettle) {
        this.ifSettle = ifSettle;
    }

    public String getSettleTime() {
        return settleTime;
    }

    public void setSettleTime(String settleTime) {
        this.settleTime = settleTime;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public String getCaseStatus() {
        return caseStatus;
    }

    public void setCaseStatus(String caseStatus) {
        this.caseStatus = caseStatus;
    }

    public String getCaseEffective() {
        return caseEffective;
    }

    public void setCaseEffective(String caseEffective) {
        this.caseEffective = caseEffective;
    }

    public String getIfTransform() {
        return ifTransform;
    }

    public void setIfTransform(String ifTransform) {
        this.ifTransform = ifTransform;
    }

    public String getTransformTime() {
        return transformTime;
    }

    public void setTransformTime(String transformTime) {
        this.transformTime = transformTime;
    }

    public String getInsertTime() {
        return insertTime;
    }

    public void setInsertTime(String insertTime) {
        this.insertTime = insertTime;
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

    public String getRequestData() {
        return requestData;
    }

    public void setRequestData(String requestData) {
        this.requestData = requestData;
    }

    public String getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(String requestTime) {
        this.requestTime = requestTime;
    }

    public String gettCid() {
        return tCid;
    }

    public void settCid(String tCid) {
        this.tCid = tCid;
    }

    @Override
    public String toString() {
        return "MarketingTransferSyncInfoPO{" +
        "id = " + id +
        ", cid = " + cid +
        ", apiCode = " + apiCode +
        ", requestId = " + requestId +
        ", orgName = " + orgName +
        ", custNum = " + custNum +
        ", source = " + source +
        ", userType = " + userType +
        ", type = " + type +
        ", customName = " + customName +
        ", ifRegister = " + ifRegister +
        ", registerTime = " + registerTime +
        ", ifLogin = " + ifLogin +
        ", loginTime = " + loginTime +
        ", ifApply = " + ifApply +
        ", applyDt = " + applyDt +
        ", applyTime = " + applyTime +
        ", applyResult = " + applyResult +
        ", refuseTime = " + refuseTime +
        ", auditTime = " + auditTime +
        ", auditAmount = " + auditAmount +
        ", ifLent = " + ifLent +
        ", lentTime = " + lentTime +
        ", lentAmount = " + lentAmount +
        ", unlentAmount = " + unlentAmount +
        ", ifSettle = " + ifSettle +
        ", settleTime = " + settleTime +
        ", activity = " + activity +
        ", caseStatus = " + caseStatus +
        ", caseEffective = " + caseEffective +
        ", ifTransform = " + ifTransform +
        ", transformTime = " + transformTime +
        ", insertTime = " + insertTime +
        ", reserveField1 = " + reserveField1 +
        ", reserveField2 = " + reserveField2 +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", requestData = " + requestData +
        ", requestTime = " + requestTime +
        ", tCid = " + tCid +
        "}";
    }
}
