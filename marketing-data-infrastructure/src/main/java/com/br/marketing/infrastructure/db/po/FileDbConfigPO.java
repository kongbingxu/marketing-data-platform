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
 * 文件入库配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_file_db_config")
public class FileDbConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * sftp配置表id
     */
    private Long sftpConfigId;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 内部地址
     */
    private String innerPath;

    /**
     * 表名
     */
    private String dbName;

    /**
     * 表字段集合 field指字段名，1-必填，0-非必填  格式如下——field1:1,field2:0)
     */
    private String dbFields;

    /**
     * 路由键
     */
    private String routeKey;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 删除标志 1-有效；9-无效
     */
    private Integer del;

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

    public Long getSftpConfigId() {
        return sftpConfigId;
    }

    public void setSftpConfigId(Long sftpConfigId) {
        this.sftpConfigId = sftpConfigId;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getInnerPath() {
        return innerPath;
    }

    public void setInnerPath(String innerPath) {
        this.innerPath = innerPath;
    }

    public String getDbName() {
        return dbName;
    }

    public void setDbName(String dbName) {
        this.dbName = dbName;
    }

    public String getDbFields() {
        return dbFields;
    }

    public void setDbFields(String dbFields) {
        this.dbFields = dbFields;
    }

    public String getRouteKey() {
        return routeKey;
    }

    public void setRouteKey(String routeKey) {
        this.routeKey = routeKey;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Integer getDel() {
        return del;
    }

    public void setDel(Integer del) {
        this.del = del;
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
        return "FileDbConfigPO{" +
        "id = " + id +
        ", sftpConfigId = " + sftpConfigId +
        ", apiCode = " + apiCode +
        ", innerPath = " + innerPath +
        ", dbName = " + dbName +
        ", dbFields = " + dbFields +
        ", routeKey = " + routeKey +
        ", fileType = " + fileType +
        ", del = " + del +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
