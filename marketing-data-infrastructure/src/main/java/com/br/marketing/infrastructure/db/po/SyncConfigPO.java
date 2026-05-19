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
 * sftp账号配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_sync_config")
public class SyncConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 文件类型  1 数据文件 2 错误文件
     */
    private Integer dataType;

    /**
     * 需要同步客户文件的源目录。
     */
    private String srcPath;

    /**
     * 需要同步到公司文件的目的目录
     */
    private String targetPath;

    /**
     * 回传到客户目的目录
     */
    private String callbackPath;

    /**
     * 文件后缀，以逗号分隔。例如：".zip,.success"
     */
    private String suffix;

    /**
     * 是否校验finish文件,1:是,2:否
     */
    private Integer checkFinish;

    /**
     * 是否校验success文件，1：是，2：否
     */
    private Integer checkSuccess;

    /**
     * 配置状态。1：可用，2：删除
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 描述
     */
    private String remark;

    /**
     * 源sftp host
     */
    private String srcSftpHost;

    /**
     * 源sftp port
     */
    private Integer srcSftpPort;

    /**
     * 源sftp账号
     */
    private String srcSftpUser;

    /**
     * 源sftp账号密码
     */
    private String srcSftpPwd;

    /**
     * 目的sftp host
     */
    private String targetSftpHost;

    /**
     * 目的sftp port
     */
    private Integer targetSftpPort;

    /**
     * 目的sftp 账号
     */
    private String targetSftpUser;

    /**
     * 目的sftp 账号密码
     */
    private String targetSftpPwd;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 客户文件服务器类型
     */
    private String srcType;

    /**
     * 公司文件服务器类型
     */
    private String targetType;

    /**
     * 排除时间，此日期之前上传的文件当做迁移前的文件，不处理
     */
    private String exclusionTime;

    /**
     * 同步文件的类型。1：sftp>>本地磁盘，2：本地磁盘>>sftp
     */
    @TableField("`type`")
    private Integer type;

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

    public Integer getDataType() {
        return dataType;
    }

    public void setDataType(Integer dataType) {
        this.dataType = dataType;
    }

    public String getSrcPath() {
        return srcPath;
    }

    public void setSrcPath(String srcPath) {
        this.srcPath = srcPath;
    }

    public String getTargetPath() {
        return targetPath;
    }

    public void setTargetPath(String targetPath) {
        this.targetPath = targetPath;
    }

    public String getCallbackPath() {
        return callbackPath;
    }

    public void setCallbackPath(String callbackPath) {
        this.callbackPath = callbackPath;
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public Integer getCheckFinish() {
        return checkFinish;
    }

    public void setCheckFinish(Integer checkFinish) {
        this.checkFinish = checkFinish;
    }

    public Integer getCheckSuccess() {
        return checkSuccess;
    }

    public void setCheckSuccess(Integer checkSuccess) {
        this.checkSuccess = checkSuccess;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getSrcSftpHost() {
        return srcSftpHost;
    }

    public void setSrcSftpHost(String srcSftpHost) {
        this.srcSftpHost = srcSftpHost;
    }

    public Integer getSrcSftpPort() {
        return srcSftpPort;
    }

    public void setSrcSftpPort(Integer srcSftpPort) {
        this.srcSftpPort = srcSftpPort;
    }

    public String getSrcSftpUser() {
        return srcSftpUser;
    }

    public void setSrcSftpUser(String srcSftpUser) {
        this.srcSftpUser = srcSftpUser;
    }

    public String getSrcSftpPwd() {
        return srcSftpPwd;
    }

    public void setSrcSftpPwd(String srcSftpPwd) {
        this.srcSftpPwd = srcSftpPwd;
    }

    public String getTargetSftpHost() {
        return targetSftpHost;
    }

    public void setTargetSftpHost(String targetSftpHost) {
        this.targetSftpHost = targetSftpHost;
    }

    public Integer getTargetSftpPort() {
        return targetSftpPort;
    }

    public void setTargetSftpPort(Integer targetSftpPort) {
        this.targetSftpPort = targetSftpPort;
    }

    public String getTargetSftpUser() {
        return targetSftpUser;
    }

    public void setTargetSftpUser(String targetSftpUser) {
        this.targetSftpUser = targetSftpUser;
    }

    public String getTargetSftpPwd() {
        return targetSftpPwd;
    }

    public void setTargetSftpPwd(String targetSftpPwd) {
        this.targetSftpPwd = targetSftpPwd;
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

    public String getSrcType() {
        return srcType;
    }

    public void setSrcType(String srcType) {
        this.srcType = srcType;
    }

    public String getTargetType() {
        return targetType;
    }

    public void setTargetType(String targetType) {
        this.targetType = targetType;
    }

    public String getExclusionTime() {
        return exclusionTime;
    }

    public void setExclusionTime(String exclusionTime) {
        this.exclusionTime = exclusionTime;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "SyncConfigPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", dataType = " + dataType +
        ", srcPath = " + srcPath +
        ", targetPath = " + targetPath +
        ", callbackPath = " + callbackPath +
        ", suffix = " + suffix +
        ", checkFinish = " + checkFinish +
        ", checkSuccess = " + checkSuccess +
        ", status = " + status +
        ", remark = " + remark +
        ", srcSftpHost = " + srcSftpHost +
        ", srcSftpPort = " + srcSftpPort +
        ", srcSftpUser = " + srcSftpUser +
        ", srcSftpPwd = " + srcSftpPwd +
        ", targetSftpHost = " + targetSftpHost +
        ", targetSftpPort = " + targetSftpPort +
        ", targetSftpUser = " + targetSftpUser +
        ", targetSftpPwd = " + targetSftpPwd +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", srcType = " + srcType +
        ", targetType = " + targetType +
        ", exclusionTime = " + exclusionTime +
        ", type = " + type +
        "}";
    }
}
