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
 * 有效期变更重推记录表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_validity_period_resend_record")
public class ValidityPeriodResendRecordPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户apiCode
     */
    private String apiCode;

    /**
     * 有效期配置主键id
     */
    private Long validityPeriodId;

    /**
     * 重推类型
     */
    private Integer resendType;

    /**
     * 重推扩展字段
     */
    private String resendData;

    /**
     * 状态 0:待执行;1:执行完成;
     */
    private Integer resendStatus;

    /**
     * 是否删除 0:否;1:是;
     */
    private Integer isDelete;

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

    public Long getValidityPeriodId() {
        return validityPeriodId;
    }

    public void setValidityPeriodId(Long validityPeriodId) {
        this.validityPeriodId = validityPeriodId;
    }

    public Integer getResendType() {
        return resendType;
    }

    public void setResendType(Integer resendType) {
        this.resendType = resendType;
    }

    public String getResendData() {
        return resendData;
    }

    public void setResendData(String resendData) {
        this.resendData = resendData;
    }

    public Integer getResendStatus() {
        return resendStatus;
    }

    public void setResendStatus(Integer resendStatus) {
        this.resendStatus = resendStatus;
    }

    public Integer getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(Integer isDelete) {
        this.isDelete = isDelete;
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
        return "ValidityPeriodResendRecordPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", validityPeriodId = " + validityPeriodId +
        ", resendType = " + resendType +
        ", resendData = " + resendData +
        ", resendStatus = " + resendStatus +
        ", isDelete = " + isDelete +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
