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
 * 客服拨打对话信息表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_customer_calling_dialog")
public class MarketingCustomerCallingDialogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    private String cid;

    /**
     * 用户类型
     */
    private String userType;

    /**
     * 用户类型
     */
    private String groupType;

    /**
     * 流水号
     */
    private String swiftNumber;

    /**
     * 任务id(上传接口中客户上传的数据)
     */
    private String taskId;

    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 任务类型
     */
    private Integer taskType;

    /**
     * 案件编号
     */
    private String caseNum;

    /**
     * 通话编号
     */
    private String dialogId;

    /**
     * 案件状态见附录
     */
    private Integer caseStatus;

    /**
     * 是否发送短信(0:不发送/1:发送)
     */
    private Integer isSendMsg;

    /**
     * 批次id，发送时的批次id
     */
    private String requestId;

    /**
     * 是否发送数据到客户端(0:未发送/1: 已发送/2:已处理)
     */
    private Integer sendStatus;

    /**
     * 通话状态
     */
    private Integer dropStatus;

    /**
     * 通话时长
     */
    private Integer realCallTime;

    /**
     * 外呼开始时间，首次触达时间
     */
    private String callStartTime;

    /**
     * 外呼接通时间
     */
    private String callConnectTime;

    /**
     * 外呼结束时间
     */
    private String callEndTime;

    /**
     * 第n次拨打
     */
    private Integer dialogRounds;

    /**
     * 通话轮次
     */
    private Integer dialogTurns;

    /**
     * 录音地址
     */
    private String recordingPath;

    /**
     * 意向等级(A级【有明确意向】B级【可能有意向】C级【明确拒绝】D级【用户忙】E级【拨打失败】F级【无效客户】)
     */
    private String intentionGrade;

    /**
     * 标签列表
     */
    private String tagList;

    /**
     * 通话状态
     */
    private Integer dialogStatus;

    /**
     * 状态 1正常，0删除
     */
    @TableField("`status`")
    private Byte status;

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

    /**
     * 本地文件记录id
     */
    private Long localId;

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

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getGroupType() {
        return groupType;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    public String getSwiftNumber() {
        return swiftNumber;
    }

    public void setSwiftNumber(String swiftNumber) {
        this.swiftNumber = swiftNumber;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Integer getTaskType() {
        return taskType;
    }

    public void setTaskType(Integer taskType) {
        this.taskType = taskType;
    }

    public String getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(String caseNum) {
        this.caseNum = caseNum;
    }

    public String getDialogId() {
        return dialogId;
    }

    public void setDialogId(String dialogId) {
        this.dialogId = dialogId;
    }

    public Integer getCaseStatus() {
        return caseStatus;
    }

    public void setCaseStatus(Integer caseStatus) {
        this.caseStatus = caseStatus;
    }

    public Integer getIsSendMsg() {
        return isSendMsg;
    }

    public void setIsSendMsg(Integer isSendMsg) {
        this.isSendMsg = isSendMsg;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Integer getSendStatus() {
        return sendStatus;
    }

    public void setSendStatus(Integer sendStatus) {
        this.sendStatus = sendStatus;
    }

    public Integer getDropStatus() {
        return dropStatus;
    }

    public void setDropStatus(Integer dropStatus) {
        this.dropStatus = dropStatus;
    }

    public Integer getRealCallTime() {
        return realCallTime;
    }

    public void setRealCallTime(Integer realCallTime) {
        this.realCallTime = realCallTime;
    }

    public String getCallStartTime() {
        return callStartTime;
    }

    public void setCallStartTime(String callStartTime) {
        this.callStartTime = callStartTime;
    }

    public String getCallConnectTime() {
        return callConnectTime;
    }

    public void setCallConnectTime(String callConnectTime) {
        this.callConnectTime = callConnectTime;
    }

    public String getCallEndTime() {
        return callEndTime;
    }

    public void setCallEndTime(String callEndTime) {
        this.callEndTime = callEndTime;
    }

    public Integer getDialogRounds() {
        return dialogRounds;
    }

    public void setDialogRounds(Integer dialogRounds) {
        this.dialogRounds = dialogRounds;
    }

    public Integer getDialogTurns() {
        return dialogTurns;
    }

    public void setDialogTurns(Integer dialogTurns) {
        this.dialogTurns = dialogTurns;
    }

    public String getRecordingPath() {
        return recordingPath;
    }

    public void setRecordingPath(String recordingPath) {
        this.recordingPath = recordingPath;
    }

    public String getIntentionGrade() {
        return intentionGrade;
    }

    public void setIntentionGrade(String intentionGrade) {
        this.intentionGrade = intentionGrade;
    }

    public String getTagList() {
        return tagList;
    }

    public void setTagList(String tagList) {
        this.tagList = tagList;
    }

    public Integer getDialogStatus() {
        return dialogStatus;
    }

    public void setDialogStatus(Integer dialogStatus) {
        this.dialogStatus = dialogStatus;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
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

    public Long getLocalId() {
        return localId;
    }

    public void setLocalId(Long localId) {
        this.localId = localId;
    }

    @Override
    public String toString() {
        return "MarketingCustomerCallingDialogPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", cid = " + cid +
        ", userType = " + userType +
        ", groupType = " + groupType +
        ", swiftNumber = " + swiftNumber +
        ", taskId = " + taskId +
        ", taskName = " + taskName +
        ", taskType = " + taskType +
        ", caseNum = " + caseNum +
        ", dialogId = " + dialogId +
        ", caseStatus = " + caseStatus +
        ", isSendMsg = " + isSendMsg +
        ", requestId = " + requestId +
        ", sendStatus = " + sendStatus +
        ", dropStatus = " + dropStatus +
        ", realCallTime = " + realCallTime +
        ", callStartTime = " + callStartTime +
        ", callConnectTime = " + callConnectTime +
        ", callEndTime = " + callEndTime +
        ", dialogRounds = " + dialogRounds +
        ", dialogTurns = " + dialogTurns +
        ", recordingPath = " + recordingPath +
        ", intentionGrade = " + intentionGrade +
        ", tagList = " + tagList +
        ", dialogStatus = " + dialogStatus +
        ", status = " + status +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", localId = " + localId +
        "}";
    }
}
