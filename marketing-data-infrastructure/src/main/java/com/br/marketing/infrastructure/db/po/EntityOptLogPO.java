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
 * 操作日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_entity_opt_log")
public class EntityOptLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 修改的记录id
     */
    private String sourceId;

    /**
     * 修改的表名
     */
    private String sourceObj;

    /**
     * 修改对应的实体
     */
    private String sourceEntity;

    /**
     * 修改内容 格式【字段名】=【oldvalue】->【newvalue】
     */
    private String content;

    /**
     * 描述
     */
    @TableField("`desc`")
    private String desc;

    /**
     * 操作人id
     */
    private String optUserId;

    /**
     * 操作人姓名
     */
    private String optUserName;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 操作类型1-新增;2-修改;
     */
    private Integer optType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSourceId() {
        return sourceId;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public String getSourceObj() {
        return sourceObj;
    }

    public void setSourceObj(String sourceObj) {
        this.sourceObj = sourceObj;
    }

    public String getSourceEntity() {
        return sourceEntity;
    }

    public void setSourceEntity(String sourceEntity) {
        this.sourceEntity = sourceEntity;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getOptUserId() {
        return optUserId;
    }

    public void setOptUserId(String optUserId) {
        this.optUserId = optUserId;
    }

    public String getOptUserName() {
        return optUserName;
    }

    public void setOptUserName(String optUserName) {
        this.optUserName = optUserName;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public Integer getOptType() {
        return optType;
    }

    public void setOptType(Integer optType) {
        this.optType = optType;
    }

    @Override
    public String toString() {
        return "EntityOptLogPO{" +
        "id = " + id +
        ", sourceId = " + sourceId +
        ", sourceObj = " + sourceObj +
        ", sourceEntity = " + sourceEntity +
        ", content = " + content +
        ", desc = " + desc +
        ", optUserId = " + optUserId +
        ", optUserName = " + optUserName +
        ", createTime = " + createTime +
        ", optType = " + optType +
        "}";
    }
}
