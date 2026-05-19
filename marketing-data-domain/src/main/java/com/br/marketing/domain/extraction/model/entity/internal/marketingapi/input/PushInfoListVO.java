package com.br.marketing.domain.extraction.model.entity.internal.marketingapi.input;


import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.PushRuleStatusEnum;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


public class PushInfoListVO {

    private Long id;

    private String apiCode;

    private String batchNumbers;

    private String mCusBatchNumberList;

    private String mRuleConditionShow;

    private String mRuleCondition;

    private Integer mPlanNum;

    private BigDecimal mPercentage;

    private Integer mRealyNum;

    private String createTime;

    private Integer mStatus;

    private List<Map> returnMessages;

    private String userType;

    public String getmStatusDesc() {
        if (mStatus.equals(PushRuleStatusEnum.RUNNING.getValue())) {
            return PushRuleStatusEnum.RUNNING.getDesc();
        } else if (mStatus.equals(PushRuleStatusEnum.TO_BE_CONFIRMED.getValue())) {
            return PushRuleStatusEnum.TO_BE_CONFIRMED.getDesc();
        } else if (mStatus.equals(PushRuleStatusEnum.PUSH_FAIL.getValue())) {
            return PushRuleStatusEnum.PUSH_FAIL.getDesc();
        } else if (mStatus.equals(PushRuleStatusEnum.CONFIRMED_SUCCESS.getValue())) {
            return PushRuleStatusEnum.CONFIRMED_SUCCESS.getDesc();
        } else if (mStatus.equals(PushRuleStatusEnum.CONFIRMED_FAIL.getValue())) {
            return PushRuleStatusEnum.CONFIRMED_FAIL.getDesc();
        } else if (mStatus.equals(PushRuleStatusEnum.TO_BE_RUNNING.getValue())) {
            return PushRuleStatusEnum.TO_BE_RUNNING.getDesc();
        } else if (mStatus.equals(PushRuleStatusEnum.CONFIRMED_TIME_OUT.getValue())) {
            // 产品规定展示这一类别
            return PushRuleStatusEnum.TO_BE_CONFIRMED.getDesc();
        } else {
            return "状态异常";
        }
    }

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

    public String getmCusBatchNumberList() {
        return mCusBatchNumberList;
    }

    public void setmCusBatchNumberList(String mCusBatchNumberList) {
        this.mCusBatchNumberList = mCusBatchNumberList;
    }

    public String getBatchNumbers() {
        return batchNumbers;
    }

    public void setBatchNumbers(String batchNumbers) {
        this.batchNumbers = batchNumbers;
    }

    public String getmRuleConditionShow() {
        return mRuleConditionShow;
    }

    public void setmRuleConditionShow(String mRuleConditionShow) {
        this.mRuleConditionShow = mRuleConditionShow;
    }

    public String getmRuleCondition() {
        return mRuleCondition;
    }

    public void setmRuleCondition(String mRuleCondition) {
        this.mRuleCondition = mRuleCondition;
    }

    public Integer getmRealyNum() {
        return mRealyNum;
    }

    public void setmRealyNum(Integer mRealyNum) {
        this.mRealyNum = mRealyNum;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Integer getmStatus() {
        return mStatus;
    }

    public void setmStatus(Integer mStatus) {
        this.mStatus = mStatus;
    }

    public Integer getmPlanNum() {
        return mPlanNum;
    }

    public void setmPlanNum(Integer mPlanNum) {
        this.mPlanNum = mPlanNum;
    }

    public BigDecimal getmPercentage() {
        return mPercentage;
    }

    public void setmPercentage(BigDecimal mPercentage) {
        this.mPercentage = mPercentage;
    }

    public List<Map> getReturnMessages() {
        return returnMessages;
    }

    public void setReturnMessages(List<Map> returnMessages) {
        this.returnMessages = returnMessages;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }
}
