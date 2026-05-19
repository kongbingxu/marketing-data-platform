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
 * 数据处理通用配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_data_processing_config")
public class MarketingDataProcessingConfigPO implements Serializable {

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
     * 文件类型(内容为json格式，fileType必须配置（分片依赖）)
     */
    private String fileType;

    /**
     * 文件表头
     */
    private String fileHeader;

    /**
     * 数据分割符
     */
    private String dataSplit;

    /**
     * 代理类名称
     */
    private String proxyName;

    /**
     * url地址
     */
    private String url;

    /**
     * 优先级别（1最高，级别越高，数字越小）
     */
    private Byte priorityLevel;

    /**
     * 扩展字段（可配置线程数等）
     */
    private String extendField;

    /**
     * 是否删除 0:否;1:是;
     */
    private Integer isDeleted;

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

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileHeader() {
        return fileHeader;
    }

    public void setFileHeader(String fileHeader) {
        this.fileHeader = fileHeader;
    }

    public String getDataSplit() {
        return dataSplit;
    }

    public void setDataSplit(String dataSplit) {
        this.dataSplit = dataSplit;
    }

    public String getProxyName() {
        return proxyName;
    }

    public void setProxyName(String proxyName) {
        this.proxyName = proxyName;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Byte getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(Byte priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public String getExtendField() {
        return extendField;
    }

    public void setExtendField(String extendField) {
        this.extendField = extendField;
    }

    public Integer getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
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
        return "MarketingDataProcessingConfigPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", fileType = " + fileType +
        ", fileHeader = " + fileHeader +
        ", dataSplit = " + dataSplit +
        ", proxyName = " + proxyName +
        ", url = " + url +
        ", priorityLevel = " + priorityLevel +
        ", extendField = " + extendField +
        ", isDeleted = " + isDeleted +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
