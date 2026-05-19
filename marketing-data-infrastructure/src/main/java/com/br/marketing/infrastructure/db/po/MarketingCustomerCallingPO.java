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
 * 123
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_customer_calling")
public class MarketingCustomerCallingPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 备注
     */
    private String message;

    /**
     * 文件析出字段
     */
    private String columnsDetail;

    /**
     * 给用户端析出字段
     */
    private String apiColumnsDetail;

    /**
     * sftp密码
     */
    private String sftpPassword;

    /**
     * 扩展字段
     */
    private String extendConfigInfo;

    /**
     * 判断条件
     */
    private String conditions;

    /**
     * api推送并发数
     */
    private Integer pushThreadNum;

    /**
     * 跑分结果推送类型，0文件，1 api，默认支持文件推送
     */
    private Integer pushType;

    /**
     * 推送地址
     */
    private String pushUrl;

    /**
     * sftp 地址
     */
    private String sftpPath;

    /**
     * 用户名
     */
    private String sftpName;

    /**
     * 状态 1正常，0删除
     */
    @TableField("`status`")
    private Byte status;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getColumnsDetail() {
        return columnsDetail;
    }

    public void setColumnsDetail(String columnsDetail) {
        this.columnsDetail = columnsDetail;
    }

    public String getApiColumnsDetail() {
        return apiColumnsDetail;
    }

    public void setApiColumnsDetail(String apiColumnsDetail) {
        this.apiColumnsDetail = apiColumnsDetail;
    }

    public String getSftpPassword() {
        return sftpPassword;
    }

    public void setSftpPassword(String sftpPassword) {
        this.sftpPassword = sftpPassword;
    }

    public String getExtendConfigInfo() {
        return extendConfigInfo;
    }

    public void setExtendConfigInfo(String extendConfigInfo) {
        this.extendConfigInfo = extendConfigInfo;
    }

    public String getConditions() {
        return conditions;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    public Integer getPushThreadNum() {
        return pushThreadNum;
    }

    public void setPushThreadNum(Integer pushThreadNum) {
        this.pushThreadNum = pushThreadNum;
    }

    public Integer getPushType() {
        return pushType;
    }

    public void setPushType(Integer pushType) {
        this.pushType = pushType;
    }

    public String getPushUrl() {
        return pushUrl;
    }

    public void setPushUrl(String pushUrl) {
        this.pushUrl = pushUrl;
    }

    public String getSftpPath() {
        return sftpPath;
    }

    public void setSftpPath(String sftpPath) {
        this.sftpPath = sftpPath;
    }

    public String getSftpName() {
        return sftpName;
    }

    public void setSftpName(String sftpName) {
        this.sftpName = sftpName;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "MarketingCustomerCallingPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", message = " + message +
        ", columnsDetail = " + columnsDetail +
        ", apiColumnsDetail = " + apiColumnsDetail +
        ", sftpPassword = " + sftpPassword +
        ", extendConfigInfo = " + extendConfigInfo +
        ", conditions = " + conditions +
        ", pushThreadNum = " + pushThreadNum +
        ", pushType = " + pushType +
        ", pushUrl = " + pushUrl +
        ", sftpPath = " + sftpPath +
        ", sftpName = " + sftpName +
        ", status = " + status +
        ", updateTime = " + updateTime +
        ", createTime = " + createTime +
        "}";
    }
}
