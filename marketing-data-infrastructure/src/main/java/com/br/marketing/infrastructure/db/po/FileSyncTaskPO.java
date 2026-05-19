package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 文件同步任务表
 * </p>
 *
 * @author DEFAULT
 * @since 2025-10-10
 */
@TableName("b_file_sync_task")
public class FileSyncTaskPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 本地文件路径
     */
    private String localPath;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件类型
     */
    private Integer dataType;

    /**
     * 任务状态：0-待上传，1-上传中，2-上传成功，3-上传失败
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 后置SQL处理
     */
    private String postSqlProcess;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 创建日期
     */
    private String createDate;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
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

    public String getLocalPath() {
        return localPath;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Integer getDataType() {
        return dataType;
    }

    public void setDataType(Integer dataType) {
        this.dataType = dataType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getPostSqlProcess() {
        return postSqlProcess;
    }

    public void setPostSqlProcess(String postSqlProcess) {
        this.postSqlProcess = postSqlProcess;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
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
        return "FileSyncTaskPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", localPath = " + localPath +
        ", fileName = " + fileName +
        ", dataType = " + dataType +
        ", status = " + status +
        ", postSqlProcess = " + postSqlProcess +
        ", extend = " + extend +
        ", createDate = " + createDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
