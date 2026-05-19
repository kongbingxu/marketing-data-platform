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
 * ibu定制
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_phone_sale_ibu")
public class PhoneSaleIbuPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 本地文件记录id
     */
    private String localId;

    /**
     * 状态 1-正常2-非正常
     */
    private Integer mStatus;

    /**
     * 数据描述
     */
    private String dataMessage;

    private String uid;

    private String userType;

    private String purpose;

    private String userCode;

    private String userName;

    private String gender;

    private String phone;

    private String signInTimeStr;

    private String clickProductName;

    private String clickTimeStr;

    private String recommendList;

    private String recommendH5List;

    private String basicInfo;

    private String realName;

    private String supplement;

    private String contract;

    private String operator;

    private String loanProductName;

    private String loanTimeStr;

    private String createTimeStr;

    private String diffAmount;

    private String faceRecognition;

    private String firstApproveResult;

    private String firstApproveTimeStr;

    private String hasBindCard;

    private String hasEverBorrow;

    private String hasWithdraw;

    private String insteadCommitFlag;

    private String insteadCommitPname;

    private String isTimely;

    private String loanFailedTimeStr;

    private String loanSuccessTimeStr;

    private String loanWillingness;

    private String aCardScore;

    private String bucketName;

    private String overdueDays;

    private String prepayAmount;

    private String prepayPname;

    private String prepayTimeStr;

    private String repayPname;

    private String repayAmount;

    private String repayTimeStr;

    private String secondApproveResult;

    private String secondApproveTimeStr;

    private String applyAmount;

    private String approveAmount;

    @TableField("`source`")
    private String source;

    private String prodType;

    private String score;

    private String callTimes;

    private String callAccessScore;

    private String remark;

    private String grade;

    private String totalAmount;

    private String surplusAmount;

    private String pid;

    private String pchannel;

    private String channelName;

    private String marketPurpose;

    private String riskControlLabel;

    private String firstLoginTimeStr;

    private String planId;

    private String goalsApp;

    private String flowSideName;

    private String flowSidePath;

    private String cusTag;

    private String abgroupPushOffsetStr;

    private String extra1;

    private String extra2;

    private String extra3;

    private String reserveField1;

    private String creditTimeStr;

    private String creditChannel;

    private String amountStatus;

    private String connectTimes;

    private String zyApplyFlag;

    private String zyApplySuccessFlag;

    private String zyAmountStatus;

    private String zyTotalUsableAmount;

    private String isIdnumber;

    private String isTaobao;

    private String isNuclearapproval;

    private String callaccessscore;

    private String marketingScore;

    private String noWithdrawOrders;

    private String planData;

    private String priorityScore;

    private String callType;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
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

    public String getLocalId() {
        return localId;
    }

    public void setLocalId(String localId) {
        this.localId = localId;
    }

    public Integer getmStatus() {
        return mStatus;
    }

    public void setmStatus(Integer mStatus) {
        this.mStatus = mStatus;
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

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getUserCode() {
        return userCode;
    }

    public void setUserCode(String userCode) {
        this.userCode = userCode;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSignInTimeStr() {
        return signInTimeStr;
    }

    public void setSignInTimeStr(String signInTimeStr) {
        this.signInTimeStr = signInTimeStr;
    }

    public String getClickProductName() {
        return clickProductName;
    }

    public void setClickProductName(String clickProductName) {
        this.clickProductName = clickProductName;
    }

    public String getClickTimeStr() {
        return clickTimeStr;
    }

    public void setClickTimeStr(String clickTimeStr) {
        this.clickTimeStr = clickTimeStr;
    }

    public String getRecommendList() {
        return recommendList;
    }

    public void setRecommendList(String recommendList) {
        this.recommendList = recommendList;
    }

    public String getRecommendH5List() {
        return recommendH5List;
    }

    public void setRecommendH5List(String recommendH5List) {
        this.recommendH5List = recommendH5List;
    }

    public String getBasicInfo() {
        return basicInfo;
    }

    public void setBasicInfo(String basicInfo) {
        this.basicInfo = basicInfo;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getSupplement() {
        return supplement;
    }

    public void setSupplement(String supplement) {
        this.supplement = supplement;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getLoanProductName() {
        return loanProductName;
    }

    public void setLoanProductName(String loanProductName) {
        this.loanProductName = loanProductName;
    }

    public String getLoanTimeStr() {
        return loanTimeStr;
    }

    public void setLoanTimeStr(String loanTimeStr) {
        this.loanTimeStr = loanTimeStr;
    }

    public String getCreateTimeStr() {
        return createTimeStr;
    }

    public void setCreateTimeStr(String createTimeStr) {
        this.createTimeStr = createTimeStr;
    }

    public String getDiffAmount() {
        return diffAmount;
    }

    public void setDiffAmount(String diffAmount) {
        this.diffAmount = diffAmount;
    }

    public String getFaceRecognition() {
        return faceRecognition;
    }

    public void setFaceRecognition(String faceRecognition) {
        this.faceRecognition = faceRecognition;
    }

    public String getFirstApproveResult() {
        return firstApproveResult;
    }

    public void setFirstApproveResult(String firstApproveResult) {
        this.firstApproveResult = firstApproveResult;
    }

    public String getFirstApproveTimeStr() {
        return firstApproveTimeStr;
    }

    public void setFirstApproveTimeStr(String firstApproveTimeStr) {
        this.firstApproveTimeStr = firstApproveTimeStr;
    }

    public String getHasBindCard() {
        return hasBindCard;
    }

    public void setHasBindCard(String hasBindCard) {
        this.hasBindCard = hasBindCard;
    }

    public String getHasEverBorrow() {
        return hasEverBorrow;
    }

    public void setHasEverBorrow(String hasEverBorrow) {
        this.hasEverBorrow = hasEverBorrow;
    }

    public String getHasWithdraw() {
        return hasWithdraw;
    }

    public void setHasWithdraw(String hasWithdraw) {
        this.hasWithdraw = hasWithdraw;
    }

    public String getInsteadCommitFlag() {
        return insteadCommitFlag;
    }

    public void setInsteadCommitFlag(String insteadCommitFlag) {
        this.insteadCommitFlag = insteadCommitFlag;
    }

    public String getInsteadCommitPname() {
        return insteadCommitPname;
    }

    public void setInsteadCommitPname(String insteadCommitPname) {
        this.insteadCommitPname = insteadCommitPname;
    }

    public String getIsTimely() {
        return isTimely;
    }

    public void setIsTimely(String isTimely) {
        this.isTimely = isTimely;
    }

    public String getLoanFailedTimeStr() {
        return loanFailedTimeStr;
    }

    public void setLoanFailedTimeStr(String loanFailedTimeStr) {
        this.loanFailedTimeStr = loanFailedTimeStr;
    }

    public String getLoanSuccessTimeStr() {
        return loanSuccessTimeStr;
    }

    public void setLoanSuccessTimeStr(String loanSuccessTimeStr) {
        this.loanSuccessTimeStr = loanSuccessTimeStr;
    }

    public String getLoanWillingness() {
        return loanWillingness;
    }

    public void setLoanWillingness(String loanWillingness) {
        this.loanWillingness = loanWillingness;
    }

    public String getaCardScore() {
        return aCardScore;
    }

    public void setaCardScore(String aCardScore) {
        this.aCardScore = aCardScore;
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public String getOverdueDays() {
        return overdueDays;
    }

    public void setOverdueDays(String overdueDays) {
        this.overdueDays = overdueDays;
    }

    public String getPrepayAmount() {
        return prepayAmount;
    }

    public void setPrepayAmount(String prepayAmount) {
        this.prepayAmount = prepayAmount;
    }

    public String getPrepayPname() {
        return prepayPname;
    }

    public void setPrepayPname(String prepayPname) {
        this.prepayPname = prepayPname;
    }

    public String getPrepayTimeStr() {
        return prepayTimeStr;
    }

    public void setPrepayTimeStr(String prepayTimeStr) {
        this.prepayTimeStr = prepayTimeStr;
    }

    public String getRepayPname() {
        return repayPname;
    }

    public void setRepayPname(String repayPname) {
        this.repayPname = repayPname;
    }

    public String getRepayAmount() {
        return repayAmount;
    }

    public void setRepayAmount(String repayAmount) {
        this.repayAmount = repayAmount;
    }

    public String getRepayTimeStr() {
        return repayTimeStr;
    }

    public void setRepayTimeStr(String repayTimeStr) {
        this.repayTimeStr = repayTimeStr;
    }

    public String getSecondApproveResult() {
        return secondApproveResult;
    }

    public void setSecondApproveResult(String secondApproveResult) {
        this.secondApproveResult = secondApproveResult;
    }

    public String getSecondApproveTimeStr() {
        return secondApproveTimeStr;
    }

    public void setSecondApproveTimeStr(String secondApproveTimeStr) {
        this.secondApproveTimeStr = secondApproveTimeStr;
    }

    public String getApplyAmount() {
        return applyAmount;
    }

    public void setApplyAmount(String applyAmount) {
        this.applyAmount = applyAmount;
    }

    public String getApproveAmount() {
        return approveAmount;
    }

    public void setApproveAmount(String approveAmount) {
        this.approveAmount = approveAmount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getProdType() {
        return prodType;
    }

    public void setProdType(String prodType) {
        this.prodType = prodType;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getCallTimes() {
        return callTimes;
    }

    public void setCallTimes(String callTimes) {
        this.callTimes = callTimes;
    }

    public String getCallAccessScore() {
        return callAccessScore;
    }

    public void setCallAccessScore(String callAccessScore) {
        this.callAccessScore = callAccessScore;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getSurplusAmount() {
        return surplusAmount;
    }

    public void setSurplusAmount(String surplusAmount) {
        this.surplusAmount = surplusAmount;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getPchannel() {
        return pchannel;
    }

    public void setPchannel(String pchannel) {
        this.pchannel = pchannel;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getMarketPurpose() {
        return marketPurpose;
    }

    public void setMarketPurpose(String marketPurpose) {
        this.marketPurpose = marketPurpose;
    }

    public String getRiskControlLabel() {
        return riskControlLabel;
    }

    public void setRiskControlLabel(String riskControlLabel) {
        this.riskControlLabel = riskControlLabel;
    }

    public String getFirstLoginTimeStr() {
        return firstLoginTimeStr;
    }

    public void setFirstLoginTimeStr(String firstLoginTimeStr) {
        this.firstLoginTimeStr = firstLoginTimeStr;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getGoalsApp() {
        return goalsApp;
    }

    public void setGoalsApp(String goalsApp) {
        this.goalsApp = goalsApp;
    }

    public String getFlowSideName() {
        return flowSideName;
    }

    public void setFlowSideName(String flowSideName) {
        this.flowSideName = flowSideName;
    }

    public String getFlowSidePath() {
        return flowSidePath;
    }

    public void setFlowSidePath(String flowSidePath) {
        this.flowSidePath = flowSidePath;
    }

    public String getCusTag() {
        return cusTag;
    }

    public void setCusTag(String cusTag) {
        this.cusTag = cusTag;
    }

    public String getAbgroupPushOffsetStr() {
        return abgroupPushOffsetStr;
    }

    public void setAbgroupPushOffsetStr(String abgroupPushOffsetStr) {
        this.abgroupPushOffsetStr = abgroupPushOffsetStr;
    }

    public String getExtra1() {
        return extra1;
    }

    public void setExtra1(String extra1) {
        this.extra1 = extra1;
    }

    public String getExtra2() {
        return extra2;
    }

    public void setExtra2(String extra2) {
        this.extra2 = extra2;
    }

    public String getExtra3() {
        return extra3;
    }

    public void setExtra3(String extra3) {
        this.extra3 = extra3;
    }

    public String getReserveField1() {
        return reserveField1;
    }

    public void setReserveField1(String reserveField1) {
        this.reserveField1 = reserveField1;
    }

    public String getCreditTimeStr() {
        return creditTimeStr;
    }

    public void setCreditTimeStr(String creditTimeStr) {
        this.creditTimeStr = creditTimeStr;
    }

    public String getCreditChannel() {
        return creditChannel;
    }

    public void setCreditChannel(String creditChannel) {
        this.creditChannel = creditChannel;
    }

    public String getAmountStatus() {
        return amountStatus;
    }

    public void setAmountStatus(String amountStatus) {
        this.amountStatus = amountStatus;
    }

    public String getConnectTimes() {
        return connectTimes;
    }

    public void setConnectTimes(String connectTimes) {
        this.connectTimes = connectTimes;
    }

    public String getZyApplyFlag() {
        return zyApplyFlag;
    }

    public void setZyApplyFlag(String zyApplyFlag) {
        this.zyApplyFlag = zyApplyFlag;
    }

    public String getZyApplySuccessFlag() {
        return zyApplySuccessFlag;
    }

    public void setZyApplySuccessFlag(String zyApplySuccessFlag) {
        this.zyApplySuccessFlag = zyApplySuccessFlag;
    }

    public String getZyAmountStatus() {
        return zyAmountStatus;
    }

    public void setZyAmountStatus(String zyAmountStatus) {
        this.zyAmountStatus = zyAmountStatus;
    }

    public String getZyTotalUsableAmount() {
        return zyTotalUsableAmount;
    }

    public void setZyTotalUsableAmount(String zyTotalUsableAmount) {
        this.zyTotalUsableAmount = zyTotalUsableAmount;
    }

    public String getIsIdnumber() {
        return isIdnumber;
    }

    public void setIsIdnumber(String isIdnumber) {
        this.isIdnumber = isIdnumber;
    }

    public String getIsTaobao() {
        return isTaobao;
    }

    public void setIsTaobao(String isTaobao) {
        this.isTaobao = isTaobao;
    }

    public String getIsNuclearapproval() {
        return isNuclearapproval;
    }

    public void setIsNuclearapproval(String isNuclearapproval) {
        this.isNuclearapproval = isNuclearapproval;
    }

    public String getCallaccessscore() {
        return callaccessscore;
    }

    public void setCallaccessscore(String callaccessscore) {
        this.callaccessscore = callaccessscore;
    }

    public String getMarketingScore() {
        return marketingScore;
    }

    public void setMarketingScore(String marketingScore) {
        this.marketingScore = marketingScore;
    }

    public String getNoWithdrawOrders() {
        return noWithdrawOrders;
    }

    public void setNoWithdrawOrders(String noWithdrawOrders) {
        this.noWithdrawOrders = noWithdrawOrders;
    }

    public String getPlanData() {
        return planData;
    }

    public void setPlanData(String planData) {
        this.planData = planData;
    }

    public String getPriorityScore() {
        return priorityScore;
    }

    public void setPriorityScore(String priorityScore) {
        this.priorityScore = priorityScore;
    }

    public String getCallType() {
        return callType;
    }

    public void setCallType(String callType) {
        this.callType = callType;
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
        return "PhoneSaleIbuPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", localId = " + localId +
        ", mStatus = " + mStatus +
        ", dataMessage = " + dataMessage +
        ", uid = " + uid +
        ", userType = " + userType +
        ", purpose = " + purpose +
        ", userCode = " + userCode +
        ", userName = " + userName +
        ", gender = " + gender +
        ", phone = " + phone +
        ", signInTimeStr = " + signInTimeStr +
        ", clickProductName = " + clickProductName +
        ", clickTimeStr = " + clickTimeStr +
        ", recommendList = " + recommendList +
        ", recommendH5List = " + recommendH5List +
        ", basicInfo = " + basicInfo +
        ", realName = " + realName +
        ", supplement = " + supplement +
        ", contract = " + contract +
        ", operator = " + operator +
        ", loanProductName = " + loanProductName +
        ", loanTimeStr = " + loanTimeStr +
        ", createTimeStr = " + createTimeStr +
        ", diffAmount = " + diffAmount +
        ", faceRecognition = " + faceRecognition +
        ", firstApproveResult = " + firstApproveResult +
        ", firstApproveTimeStr = " + firstApproveTimeStr +
        ", hasBindCard = " + hasBindCard +
        ", hasEverBorrow = " + hasEverBorrow +
        ", hasWithdraw = " + hasWithdraw +
        ", insteadCommitFlag = " + insteadCommitFlag +
        ", insteadCommitPname = " + insteadCommitPname +
        ", isTimely = " + isTimely +
        ", loanFailedTimeStr = " + loanFailedTimeStr +
        ", loanSuccessTimeStr = " + loanSuccessTimeStr +
        ", loanWillingness = " + loanWillingness +
        ", aCardScore = " + aCardScore +
        ", bucketName = " + bucketName +
        ", overdueDays = " + overdueDays +
        ", prepayAmount = " + prepayAmount +
        ", prepayPname = " + prepayPname +
        ", prepayTimeStr = " + prepayTimeStr +
        ", repayPname = " + repayPname +
        ", repayAmount = " + repayAmount +
        ", repayTimeStr = " + repayTimeStr +
        ", secondApproveResult = " + secondApproveResult +
        ", secondApproveTimeStr = " + secondApproveTimeStr +
        ", applyAmount = " + applyAmount +
        ", approveAmount = " + approveAmount +
        ", source = " + source +
        ", prodType = " + prodType +
        ", score = " + score +
        ", callTimes = " + callTimes +
        ", callAccessScore = " + callAccessScore +
        ", remark = " + remark +
        ", grade = " + grade +
        ", totalAmount = " + totalAmount +
        ", surplusAmount = " + surplusAmount +
        ", pid = " + pid +
        ", pchannel = " + pchannel +
        ", channelName = " + channelName +
        ", marketPurpose = " + marketPurpose +
        ", riskControlLabel = " + riskControlLabel +
        ", firstLoginTimeStr = " + firstLoginTimeStr +
        ", planId = " + planId +
        ", goalsApp = " + goalsApp +
        ", flowSideName = " + flowSideName +
        ", flowSidePath = " + flowSidePath +
        ", cusTag = " + cusTag +
        ", abgroupPushOffsetStr = " + abgroupPushOffsetStr +
        ", extra1 = " + extra1 +
        ", extra2 = " + extra2 +
        ", extra3 = " + extra3 +
        ", reserveField1 = " + reserveField1 +
        ", creditTimeStr = " + creditTimeStr +
        ", creditChannel = " + creditChannel +
        ", amountStatus = " + amountStatus +
        ", connectTimes = " + connectTimes +
        ", zyApplyFlag = " + zyApplyFlag +
        ", zyApplySuccessFlag = " + zyApplySuccessFlag +
        ", zyAmountStatus = " + zyAmountStatus +
        ", zyTotalUsableAmount = " + zyTotalUsableAmount +
        ", isIdnumber = " + isIdnumber +
        ", isTaobao = " + isTaobao +
        ", isNuclearapproval = " + isNuclearapproval +
        ", callaccessscore = " + callaccessscore +
        ", marketingScore = " + marketingScore +
        ", noWithdrawOrders = " + noWithdrawOrders +
        ", planData = " + planData +
        ", priorityScore = " + priorityScore +
        ", callType = " + callType +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
