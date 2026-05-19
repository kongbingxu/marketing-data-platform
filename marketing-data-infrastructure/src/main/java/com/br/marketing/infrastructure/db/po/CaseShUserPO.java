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
 * 客户数据案件转化表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_case_sh_user")
public class CaseShUserPO implements Serializable {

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
     * 执行日期
     */
    private String appletDate;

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
     * 案件有效性 invalid-无效、effective-当月案件
     */
    private String caseEffective;

    /**
     * 是否黑名单
     */
    private String isBlack;

    /**
     * 是否转人工
     */
    private String isTurn;

    /**
     * 最近一次申完时间
     */
    private String clcUsrIsoAtoTim;

    /**
     * 首登时间
     */
    private String clcUsrFstLogTimAll;

    /**
     * 用户首次发起借款时间
     */
    private String clcUsrFrtFqOrdTim;

    /**
     * 业务字段
     */
    private String dataItem;

    /**
     * 案件查询日期
     */
    private LocalDateTime caseTime;

    /**
     * 案件查询变更日期
     */
    private LocalDateTime updateCaseTime;

    /**
     * 转化状态 0-已转化、1-黑名单、2-无效客户
     */
    private String isTransfer;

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

    public String getAppletDate() {
        return appletDate;
    }

    public void setAppletDate(String appletDate) {
        this.appletDate = appletDate;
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

    public String getCaseEffective() {
        return caseEffective;
    }

    public void setCaseEffective(String caseEffective) {
        this.caseEffective = caseEffective;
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

    public String getClcUsrIsoAtoTim() {
        return clcUsrIsoAtoTim;
    }

    public void setClcUsrIsoAtoTim(String clcUsrIsoAtoTim) {
        this.clcUsrIsoAtoTim = clcUsrIsoAtoTim;
    }

    public String getClcUsrFstLogTimAll() {
        return clcUsrFstLogTimAll;
    }

    public void setClcUsrFstLogTimAll(String clcUsrFstLogTimAll) {
        this.clcUsrFstLogTimAll = clcUsrFstLogTimAll;
    }

    public String getClcUsrFrtFqOrdTim() {
        return clcUsrFrtFqOrdTim;
    }

    public void setClcUsrFrtFqOrdTim(String clcUsrFrtFqOrdTim) {
        this.clcUsrFrtFqOrdTim = clcUsrFrtFqOrdTim;
    }

    public String getDataItem() {
        return dataItem;
    }

    public void setDataItem(String dataItem) {
        this.dataItem = dataItem;
    }

    public LocalDateTime getCaseTime() {
        return caseTime;
    }

    public void setCaseTime(LocalDateTime caseTime) {
        this.caseTime = caseTime;
    }

    public LocalDateTime getUpdateCaseTime() {
        return updateCaseTime;
    }

    public void setUpdateCaseTime(LocalDateTime updateCaseTime) {
        this.updateCaseTime = updateCaseTime;
    }

    public String getIsTransfer() {
        return isTransfer;
    }

    public void setIsTransfer(String isTransfer) {
        this.isTransfer = isTransfer;
    }

    @Override
    public String toString() {
        return "CaseShUserPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", cusBatch = " + cusBatch +
        ", requestBatch = " + requestBatch +
        ", custNum = " + custNum +
        ", idCard = " + idCard +
        ", name = " + name +
        ", cell = " + cell +
        ", groupType = " + groupType +
        ", userType = " + userType +
        ", registerDate = " + registerDate +
        ", reserveField1 = " + reserveField1 +
        ", reserveField2 = " + reserveField2 +
        ", appletDate = " + appletDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", caseEffective = " + caseEffective +
        ", isBlack = " + isBlack +
        ", isTurn = " + isTurn +
        ", clcUsrIsoAtoTim = " + clcUsrIsoAtoTim +
        ", clcUsrFstLogTimAll = " + clcUsrFstLogTimAll +
        ", clcUsrFrtFqOrdTim = " + clcUsrFrtFqOrdTim +
        ", dataItem = " + dataItem +
        ", caseTime = " + caseTime +
        ", updateCaseTime = " + updateCaseTime +
        ", isTransfer = " + isTransfer +
        "}";
    }
}
