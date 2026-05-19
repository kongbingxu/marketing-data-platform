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
 * 数禾客户数据案件转化表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_case_shuhe_user")
public class CaseShuheUserPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 用户唯一编号
     */
    private String custNum;

    /**
     * 电话（营销加密后）
     */
    private String cell;

    /**
     * 场景
     */
    private String userType;

    /**
     * 上传日期
     */
    private String uploadDate;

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
     * 手机号(客户原始上传)
     */
    private String mobile;

    /**
     * 业务类型(客户原始上传)
     */
    private String bizType;

    /**
     * 是否黑名单
     */
    private String isBlack;

    /**
     * 是否转人工
     */
    private String isTurn;

    /**
     * 首登时间; yyyy-MM-dd HH:mm:ss（促首登）
     */
    private String clcUsrFstLogTimAll;

    /**
     * 最近一次登录时间; yyyy-MM-dd HH:mm:ss（促申完）
     */
    private String clcUsrLstAppStaTim;

    /**
     * 最近一次人脸识别完成（开始）时间; yyyy-MM-dd HH:mm:ss（促申完）
     */
    private String clcUsrIsoPhoTim;

    /**
     * 最近一次身份验证完成时间; yyyy-MM-dd HH:mm:ss;（促申完）
     */
    private String clcUsrIsoIdtTim;

    /**
     * 最近一次绑卡完成时间; yyyy-MM-dd HH:mm:ss（促申完）
     */
    private String clcUsrIsoCrdTim;

    /**
     * 最新一次个人信息验证完成时间; yyyy-MM-dd HH:mm:ss（促申完）
     */
    private String clcUsrIsoInfTim;

    /**
     * 最近一次申完时间; yyyy-MM-dd HH:mm:ss（促申完）
     */
    private String clcUsrIsoAtoTim;

    /**
     * 最近一次授信时间; yyyy-MM-dd HH:mm:ss（促申完）
     */
    private String clcUsrAdtTimRcnLon;

    /**
     * 用户授信额度区间; 格式：[0,3000] 返回 3k-,(3000,5000] 返回 3-5k,(5000,10000] 返回 5-10k,(10000,20000]返回 10-20k,(20000,30000]返回 20-30k,(30000,+∞]返回 30k+（促首借）
     */
    private String clcUsrAdtLmtItr;

    /**
     * 用户首次发起借款时间; yyyy-MM-dd HH:mm:ss（促首借）
     */
    private String clcUsrFrtFqOrdTim;

    /**
     * 用户首次借款成功时间; yyyy-MM-dd HH:mm:ss（促首借）
     */
    private String clcUsrFstLndTimCshBtHl;

    /**
     * 业务字段
     */
    private String jsonData;

    /**
     * 转化状态 0-无效、1-转化、2-黑名单、3-人工（电销）、4(1+3)-(转化+人工（电销）) 默认 0
     */
    private Integer isTransfer;

    /**
     * 预留字段1
     */
    private String reserveField1;

    /**
     * 预留字段2
     */
    private String reserveField2;

    /**
     * 异常信息
     */
    private String errorInfo;

    /**
     * 数据状态 0-有效、1-未知场景、2-异常数据
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 数据保存状态 0-成功、1-原始数据保存失败、2-保存转化信息异常、3-保存转化详情异常、4-发送mq失败
     */
    private Integer saveStatus;

    /**
     * 禁止运营期
     */
    private String clcUsrMaxDxRrtEnd;

    /**
     * 用户禁呼结束时间
     */
    private String usrForbidCallEndTim;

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

    public String getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getBizType() {
        return bizType;
    }

    public void setBizType(String bizType) {
        this.bizType = bizType;
    }

    public String getIsBlack() {
        return isBlack;
    }

    public void setIsBlack(String isBlack) {
        this.isBlack = isBlack;
    }

    public String getIsTurn() {
        return isTurn;
    }

    public void setIsTurn(String isTurn) {
        this.isTurn = isTurn;
    }

    public String getClcUsrFstLogTimAll() {
        return clcUsrFstLogTimAll;
    }

    public void setClcUsrFstLogTimAll(String clcUsrFstLogTimAll) {
        this.clcUsrFstLogTimAll = clcUsrFstLogTimAll;
    }

    public String getClcUsrLstAppStaTim() {
        return clcUsrLstAppStaTim;
    }

    public void setClcUsrLstAppStaTim(String clcUsrLstAppStaTim) {
        this.clcUsrLstAppStaTim = clcUsrLstAppStaTim;
    }

    public String getClcUsrIsoPhoTim() {
        return clcUsrIsoPhoTim;
    }

    public void setClcUsrIsoPhoTim(String clcUsrIsoPhoTim) {
        this.clcUsrIsoPhoTim = clcUsrIsoPhoTim;
    }

    public String getClcUsrIsoIdtTim() {
        return clcUsrIsoIdtTim;
    }

    public void setClcUsrIsoIdtTim(String clcUsrIsoIdtTim) {
        this.clcUsrIsoIdtTim = clcUsrIsoIdtTim;
    }

    public String getClcUsrIsoCrdTim() {
        return clcUsrIsoCrdTim;
    }

    public void setClcUsrIsoCrdTim(String clcUsrIsoCrdTim) {
        this.clcUsrIsoCrdTim = clcUsrIsoCrdTim;
    }

    public String getClcUsrIsoInfTim() {
        return clcUsrIsoInfTim;
    }

    public void setClcUsrIsoInfTim(String clcUsrIsoInfTim) {
        this.clcUsrIsoInfTim = clcUsrIsoInfTim;
    }

    public String getClcUsrIsoAtoTim() {
        return clcUsrIsoAtoTim;
    }

    public void setClcUsrIsoAtoTim(String clcUsrIsoAtoTim) {
        this.clcUsrIsoAtoTim = clcUsrIsoAtoTim;
    }

    public String getClcUsrAdtTimRcnLon() {
        return clcUsrAdtTimRcnLon;
    }

    public void setClcUsrAdtTimRcnLon(String clcUsrAdtTimRcnLon) {
        this.clcUsrAdtTimRcnLon = clcUsrAdtTimRcnLon;
    }

    public String getClcUsrAdtLmtItr() {
        return clcUsrAdtLmtItr;
    }

    public void setClcUsrAdtLmtItr(String clcUsrAdtLmtItr) {
        this.clcUsrAdtLmtItr = clcUsrAdtLmtItr;
    }

    public String getClcUsrFrtFqOrdTim() {
        return clcUsrFrtFqOrdTim;
    }

    public void setClcUsrFrtFqOrdTim(String clcUsrFrtFqOrdTim) {
        this.clcUsrFrtFqOrdTim = clcUsrFrtFqOrdTim;
    }

    public String getClcUsrFstLndTimCshBtHl() {
        return clcUsrFstLndTimCshBtHl;
    }

    public void setClcUsrFstLndTimCshBtHl(String clcUsrFstLndTimCshBtHl) {
        this.clcUsrFstLndTimCshBtHl = clcUsrFstLndTimCshBtHl;
    }

    public String getJsonData() {
        return jsonData;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public Integer getIsTransfer() {
        return isTransfer;
    }

    public void setIsTransfer(Integer isTransfer) {
        this.isTransfer = isTransfer;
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

    public String getErrorInfo() {
        return errorInfo;
    }

    public void setErrorInfo(String errorInfo) {
        this.errorInfo = errorInfo;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getSaveStatus() {
        return saveStatus;
    }

    public void setSaveStatus(Integer saveStatus) {
        this.saveStatus = saveStatus;
    }

    public String getClcUsrMaxDxRrtEnd() {
        return clcUsrMaxDxRrtEnd;
    }

    public void setClcUsrMaxDxRrtEnd(String clcUsrMaxDxRrtEnd) {
        this.clcUsrMaxDxRrtEnd = clcUsrMaxDxRrtEnd;
    }

    public String getUsrForbidCallEndTim() {
        return usrForbidCallEndTim;
    }

    public void setUsrForbidCallEndTim(String usrForbidCallEndTim) {
        this.usrForbidCallEndTim = usrForbidCallEndTim;
    }

    @Override
    public String toString() {
        return "CaseShuheUserPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", custNum = " + custNum +
        ", cell = " + cell +
        ", userType = " + userType +
        ", uploadDate = " + uploadDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", mobile = " + mobile +
        ", bizType = " + bizType +
        ", isBlack = " + isBlack +
        ", isTurn = " + isTurn +
        ", clcUsrFstLogTimAll = " + clcUsrFstLogTimAll +
        ", clcUsrLstAppStaTim = " + clcUsrLstAppStaTim +
        ", clcUsrIsoPhoTim = " + clcUsrIsoPhoTim +
        ", clcUsrIsoIdtTim = " + clcUsrIsoIdtTim +
        ", clcUsrIsoCrdTim = " + clcUsrIsoCrdTim +
        ", clcUsrIsoInfTim = " + clcUsrIsoInfTim +
        ", clcUsrIsoAtoTim = " + clcUsrIsoAtoTim +
        ", clcUsrAdtTimRcnLon = " + clcUsrAdtTimRcnLon +
        ", clcUsrAdtLmtItr = " + clcUsrAdtLmtItr +
        ", clcUsrFrtFqOrdTim = " + clcUsrFrtFqOrdTim +
        ", clcUsrFstLndTimCshBtHl = " + clcUsrFstLndTimCshBtHl +
        ", jsonData = " + jsonData +
        ", isTransfer = " + isTransfer +
        ", reserveField1 = " + reserveField1 +
        ", reserveField2 = " + reserveField2 +
        ", errorInfo = " + errorInfo +
        ", status = " + status +
        ", saveStatus = " + saveStatus +
        ", clcUsrMaxDxRrtEnd = " + clcUsrMaxDxRrtEnd +
        ", usrForbidCallEndTim = " + usrForbidCallEndTim +
        "}";
    }
}
