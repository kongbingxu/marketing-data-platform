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
 * 系统用户表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_userinfo")
public class MarketingUserinfoPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户名
     */
    private String userName;

    @TableField("`password`")
    private String password;

    /**
     * 用户真实姓名
     */
    private String realName;

    /**
     * 描述
     */
    private String remark;

    /**
     * 是否被删除 1未删除 0已删除
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 0:启用 1：禁用
     */
    private Integer isDisable;

    private Integer createUserId;

    private Integer updateUserId;

    private String email;

    private String phone;

    private String apiCode;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 用户是否为首次登录，修改密码标识
     */
    private Integer passwordEditFlag;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getIsDisable() {
        return isDisable;
    }

    public void setIsDisable(Integer isDisable) {
        this.isDisable = isDisable;
    }

    public Integer getCreateUserId() {
        return createUserId;
    }

    public void setCreateUserId(Integer createUserId) {
        this.createUserId = createUserId;
    }

    public Integer getUpdateUserId() {
        return updateUserId;
    }

    public void setUpdateUserId(Integer updateUserId) {
        this.updateUserId = updateUserId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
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

    public Integer getPasswordEditFlag() {
        return passwordEditFlag;
    }

    public void setPasswordEditFlag(Integer passwordEditFlag) {
        this.passwordEditFlag = passwordEditFlag;
    }

    @Override
    public String toString() {
        return "MarketingUserinfoPO{" +
        "id = " + id +
        ", userName = " + userName +
        ", password = " + password +
        ", realName = " + realName +
        ", remark = " + remark +
        ", status = " + status +
        ", isDisable = " + isDisable +
        ", createUserId = " + createUserId +
        ", updateUserId = " + updateUserId +
        ", email = " + email +
        ", phone = " + phone +
        ", apiCode = " + apiCode +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", passwordEditFlag = " + passwordEditFlag +
        "}";
    }
}
