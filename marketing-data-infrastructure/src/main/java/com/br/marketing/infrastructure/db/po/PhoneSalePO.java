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
 * 电销表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_phone_sale")
public class PhoneSalePO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合作客户ID
     */
    private String apiCid;

    private String apiCode;

    /**
     * 文件上传日志id
     */
    private String syncLogId;

    /**
     * 本地文件记录id
     */
    private String localId;

    /**
     * 状态 1-正常2-非正常
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 数据描述
     */
    private String dataMessage;

    /**
     * 用户id
     */
    private String uid;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 手机号aes加密
     */
    private String phoneAes;

    /**
     * 姓名
     */
    @TableField("`name`")
    private String name;

    /**
     * 姓名aes加密
     */
    private String nameAes;

    /**
     * 性别
     */
    private String gender;

    /**
     * 营销分
     */
    private String marketscore;

    /**
     * 风控分
     */
    private String riskscore;

    /**
     * 机构名称
     */
    private String orgname;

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
     * 产品信息
     */
    private String productName;

    /**
     * 乐花卡类型（1 人工结清 2人工未结清）
     */
    private String flagType;

    /**
     * 机器人转化节点类型
     */
    @TableField("`type`")
    private String type;

    /**
     * 意向等级
     */
    @TableField("`level`")
    private String level;

    /**
     * 是否注册
     */
    private String ifRegister;

    /**
     * 注册时间
     */
    private String registerTime;

    /**
     * 是否登录
     */
    private String ifLogin;

    /**
     * 登录时间
     */
    private String loginTime;

    /**
     * 是否进件
     */
    private String ifApply;

    /**
     * 进件时间
     */
    private String applyDt;

    /**
     * 审批时间
     */
    private String applyTime;

    /**
     * 审批结果
     */
    private String applyResult;

    /**
     * 页面节点
     */
    private String pagenode;

    /**
     * 1人工 2机器人
     */
    private String optype;

    /**
     * 拒绝时间
     */
    private String refuseTime;

    /**
     * 授信时间
     */
    private String auditTime;

    /**
     * 授信总金额
     */
    private String auditAmount;

    /**
     * 是否提现
     */
    private String ifLent;

    /**
     * 提现时间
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
     * 是否结清
     */
    private String ifSettle;

    /**
     * 结清时间
     */
    private String settleTime;

    /**
     * 活动类型
     */
    private String activity;

    /**
     * 推荐产品
     */
    private String production;

    /**
     * 经营地区
     */
    private String region;

    /**
     * 近3天是否申请：1是0否
     */
    private String yxFlag3d;

    /**
     * 近7天是否申请：1是0否
     */
    private String yxFlag7d;

    /**
     * 近15天是否申请：1是0否
     */
    private String yxFlag15d;

    /**
     * 近30天是否申请：1是0否
     */
    private String yxFlag1m;

    /**
     * 是否有房：1是0否
     */
    private String personFlagHouse;

    /**
     * 是否有车：1是0否
     */
    private String personFlagCar;

    /**
     * 是否有寿险：1是0否
     */
    private String personFlagInsur;

    /**
     * 是否命中国网白名单：1是0否
     */
    private String whiteListGw;

    /**
     * 是否命中发票白名单：1是0否
     */
    private String whiteListFp;

    /**
     * 是否命中烟草白名单：1是0否
     */
    private String whiteListYc;

    /**
     * 拨打优先级（枚举值：1、2、3）
     */
    private String prioritySymbol;

    /**
     * 扩展字段
     */
    private String extend;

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

    public String getApiCid() {
        return apiCid;
    }

    public void setApiCid(String apiCid) {
        this.apiCid = apiCid;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getSyncLogId() {
        return syncLogId;
    }

    public void setSyncLogId(String syncLogId) {
        this.syncLogId = syncLogId;
    }

    public String getLocalId() {
        return localId;
    }

    public void setLocalId(String localId) {
        this.localId = localId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getDataMessage() {
        return dataMessage;
    }

    public void setDataMessage(String dataMessage) {
        this.dataMessage = dataMessage;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhoneAes() {
        return phoneAes;
    }

    public void setPhoneAes(String phoneAes) {
        this.phoneAes = phoneAes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameAes() {
        return nameAes;
    }

    public void setNameAes(String nameAes) {
        this.nameAes = nameAes;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMarketscore() {
        return marketscore;
    }

    public void setMarketscore(String marketscore) {
        this.marketscore = marketscore;
    }

    public String getRiskscore() {
        return riskscore;
    }

    public void setRiskscore(String riskscore) {
        this.riskscore = riskscore;
    }

    public String getOrgname() {
        return orgname;
    }

    public void setOrgname(String orgname) {
        this.orgname = orgname;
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

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getFlagType() {
        return flagType;
    }

    public void setFlagType(String flagType) {
        this.flagType = flagType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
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

    public String getPagenode() {
        return pagenode;
    }

    public void setPagenode(String pagenode) {
        this.pagenode = pagenode;
    }

    public String getOptype() {
        return optype;
    }

    public void setOptype(String optype) {
        this.optype = optype;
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

    public String getProduction() {
        return production;
    }

    public void setProduction(String production) {
        this.production = production;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getYxFlag3d() {
        return yxFlag3d;
    }

    public void setYxFlag3d(String yxFlag3d) {
        this.yxFlag3d = yxFlag3d;
    }

    public String getYxFlag7d() {
        return yxFlag7d;
    }

    public void setYxFlag7d(String yxFlag7d) {
        this.yxFlag7d = yxFlag7d;
    }

    public String getYxFlag15d() {
        return yxFlag15d;
    }

    public void setYxFlag15d(String yxFlag15d) {
        this.yxFlag15d = yxFlag15d;
    }

    public String getYxFlag1m() {
        return yxFlag1m;
    }

    public void setYxFlag1m(String yxFlag1m) {
        this.yxFlag1m = yxFlag1m;
    }

    public String getPersonFlagHouse() {
        return personFlagHouse;
    }

    public void setPersonFlagHouse(String personFlagHouse) {
        this.personFlagHouse = personFlagHouse;
    }

    public String getPersonFlagCar() {
        return personFlagCar;
    }

    public void setPersonFlagCar(String personFlagCar) {
        this.personFlagCar = personFlagCar;
    }

    public String getPersonFlagInsur() {
        return personFlagInsur;
    }

    public void setPersonFlagInsur(String personFlagInsur) {
        this.personFlagInsur = personFlagInsur;
    }

    public String getWhiteListGw() {
        return whiteListGw;
    }

    public void setWhiteListGw(String whiteListGw) {
        this.whiteListGw = whiteListGw;
    }

    public String getWhiteListFp() {
        return whiteListFp;
    }

    public void setWhiteListFp(String whiteListFp) {
        this.whiteListFp = whiteListFp;
    }

    public String getWhiteListYc() {
        return whiteListYc;
    }

    public void setWhiteListYc(String whiteListYc) {
        this.whiteListYc = whiteListYc;
    }

    public String getPrioritySymbol() {
        return prioritySymbol;
    }

    public void setPrioritySymbol(String prioritySymbol) {
        this.prioritySymbol = prioritySymbol;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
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
        return "PhoneSalePO{" +
        "id = " + id +
        ", apiCid = " + apiCid +
        ", apiCode = " + apiCode +
        ", syncLogId = " + syncLogId +
        ", localId = " + localId +
        ", status = " + status +
        ", dataMessage = " + dataMessage +
        ", uid = " + uid +
        ", phone = " + phone +
        ", phoneAes = " + phoneAes +
        ", name = " + name +
        ", nameAes = " + nameAes +
        ", gender = " + gender +
        ", marketscore = " + marketscore +
        ", riskscore = " + riskscore +
        ", orgname = " + orgname +
        ", source = " + source +
        ", userType = " + userType +
        ", productName = " + productName +
        ", flagType = " + flagType +
        ", type = " + type +
        ", level = " + level +
        ", ifRegister = " + ifRegister +
        ", registerTime = " + registerTime +
        ", ifLogin = " + ifLogin +
        ", loginTime = " + loginTime +
        ", ifApply = " + ifApply +
        ", applyDt = " + applyDt +
        ", applyTime = " + applyTime +
        ", applyResult = " + applyResult +
        ", pagenode = " + pagenode +
        ", optype = " + optype +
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
        ", production = " + production +
        ", region = " + region +
        ", yxFlag3d = " + yxFlag3d +
        ", yxFlag7d = " + yxFlag7d +
        ", yxFlag15d = " + yxFlag15d +
        ", yxFlag1m = " + yxFlag1m +
        ", personFlagHouse = " + personFlagHouse +
        ", personFlagCar = " + personFlagCar +
        ", personFlagInsur = " + personFlagInsur +
        ", whiteListGw = " + whiteListGw +
        ", whiteListFp = " + whiteListFp +
        ", whiteListYc = " + whiteListYc +
        ", prioritySymbol = " + prioritySymbol +
        ", extend = " + extend +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
