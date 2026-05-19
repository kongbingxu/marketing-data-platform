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
 * 跑分结果回传客户明细表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_push_customer_detail")
public class PushCustomerDetailPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 跑分结果唯一id
     */
    private String scoreId;

    /**
     * 跑分记录id
     */
    private Long fileId;

    /**
     * apicode
     */
    private String apiCode;

    /**
     * 案件号
     */
    private String custNum;

    /**
     * 场景
     */
    private String userType;

    /**
     * 手机号
     */
    private String cell;

    /**
     * 数据批次号
     */
    private String taskId;

    /**
     * 请求批次号
     */
    private String requestId;

    /**
     * 推送的扩展信息
     */
    private String pushJson;

    /**
     * 分数顺序字段1
     */
    private String scoreSort1;

    /**
     * 分数顺序字段2
     */
    private String scoreSort2;

    /**
     * 分数顺序字段3
     */
    private String scoreSort3;

    /**
     * 分数顺序字段4
     */
    private String scoreSort4;

    /**
     * 1-有效；9-无效
     */
    private Integer isDel;

    /**
     * 1-未推送；2-推送
     */
    private Integer pushStatus;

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

    public String getScoreId() {
        return scoreId;
    }

    public void setScoreId(String scoreId) {
        this.scoreId = scoreId;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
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

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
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

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getPushJson() {
        return pushJson;
    }

    public void setPushJson(String pushJson) {
        this.pushJson = pushJson;
    }

    public String getScoreSort1() {
        return scoreSort1;
    }

    public void setScoreSort1(String scoreSort1) {
        this.scoreSort1 = scoreSort1;
    }

    public String getScoreSort2() {
        return scoreSort2;
    }

    public void setScoreSort2(String scoreSort2) {
        this.scoreSort2 = scoreSort2;
    }

    public String getScoreSort3() {
        return scoreSort3;
    }

    public void setScoreSort3(String scoreSort3) {
        this.scoreSort3 = scoreSort3;
    }

    public String getScoreSort4() {
        return scoreSort4;
    }

    public void setScoreSort4(String scoreSort4) {
        this.scoreSort4 = scoreSort4;
    }

    public Integer getIsDel() {
        return isDel;
    }

    public void setIsDel(Integer isDel) {
        this.isDel = isDel;
    }

    public Integer getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(Integer pushStatus) {
        this.pushStatus = pushStatus;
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
        return "PushCustomerDetailPO{" +
        "id = " + id +
        ", scoreId = " + scoreId +
        ", fileId = " + fileId +
        ", apiCode = " + apiCode +
        ", custNum = " + custNum +
        ", userType = " + userType +
        ", cell = " + cell +
        ", taskId = " + taskId +
        ", requestId = " + requestId +
        ", pushJson = " + pushJson +
        ", scoreSort1 = " + scoreSort1 +
        ", scoreSort2 = " + scoreSort2 +
        ", scoreSort3 = " + scoreSort3 +
        ", scoreSort4 = " + scoreSort4 +
        ", isDel = " + isDel +
        ", pushStatus = " + pushStatus +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
