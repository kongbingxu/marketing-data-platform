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
 * 榕树推电销周期性数据表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_rongshu_cycle_data")
public class RongshuCycleDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 电销扩展表id
     */
    private Long phoneExtendId;

    /**
     * apicode
     */
    private String apiCode;

    /**
     * 案件编号
     */
    private String custNum;

    /**
     * 电话（加密数据）
     */
    private String cell;

    /**
     * 推送电销日期
     */
    private String pushDaasDate;

    /**
     * 推送电销时间
     */
    private String pushDaasTime;

    /**
     * 0-不推送；1-正常推送
     */
    private Integer pStatus;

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

    public Long getPhoneExtendId() {
        return phoneExtendId;
    }

    public void setPhoneExtendId(Long phoneExtendId) {
        this.phoneExtendId = phoneExtendId;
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

    public String getPushDaasDate() {
        return pushDaasDate;
    }

    public void setPushDaasDate(String pushDaasDate) {
        this.pushDaasDate = pushDaasDate;
    }

    public String getPushDaasTime() {
        return pushDaasTime;
    }

    public void setPushDaasTime(String pushDaasTime) {
        this.pushDaasTime = pushDaasTime;
    }

    public Integer getpStatus() {
        return pStatus;
    }

    public void setpStatus(Integer pStatus) {
        this.pStatus = pStatus;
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
        return "RongshuCycleDataPO{" +
        "id = " + id +
        ", phoneExtendId = " + phoneExtendId +
        ", apiCode = " + apiCode +
        ", custNum = " + custNum +
        ", cell = " + cell +
        ", pushDaasDate = " + pushDaasDate +
        ", pushDaasTime = " + pushDaasTime +
        ", pStatus = " + pStatus +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
