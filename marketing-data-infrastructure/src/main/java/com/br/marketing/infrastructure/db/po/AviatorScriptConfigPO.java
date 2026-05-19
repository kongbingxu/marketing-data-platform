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
 * 执行脚本配置
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_aviator_script_config")
public class AviatorScriptConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 脚本类型
     */
    private Integer scriptType;

    /**
     * 脚本编码
     */
    private String scriptCode;

    /**
     * 脚本内容
     */
    private String scriptContent;

    /**
     * 脚本描述
     */
    private String scriptComment;

    /**
     * 是否开启通知 0:否;1:是;
     */
    private Byte isNotice;

    /**
     * 通知消息配置
     */
    private String noticeConfig;

    /**
     * 是否开启 0:否;1:是;
     */
    private Byte isOpen;

    /**
     * 是否删除 0:否;1:是;
     */
    private Byte isDelete;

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

    public Integer getScriptType() {
        return scriptType;
    }

    public void setScriptType(Integer scriptType) {
        this.scriptType = scriptType;
    }

    public String getScriptCode() {
        return scriptCode;
    }

    public void setScriptCode(String scriptCode) {
        this.scriptCode = scriptCode;
    }

    public String getScriptContent() {
        return scriptContent;
    }

    public void setScriptContent(String scriptContent) {
        this.scriptContent = scriptContent;
    }

    public String getScriptComment() {
        return scriptComment;
    }

    public void setScriptComment(String scriptComment) {
        this.scriptComment = scriptComment;
    }

    public Byte getIsNotice() {
        return isNotice;
    }

    public void setIsNotice(Byte isNotice) {
        this.isNotice = isNotice;
    }

    public String getNoticeConfig() {
        return noticeConfig;
    }

    public void setNoticeConfig(String noticeConfig) {
        this.noticeConfig = noticeConfig;
    }

    public Byte getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(Byte isOpen) {
        this.isOpen = isOpen;
    }

    public Byte getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(Byte isDelete) {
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
        return "AviatorScriptConfigPO{" +
        "id = " + id +
        ", scriptType = " + scriptType +
        ", scriptCode = " + scriptCode +
        ", scriptContent = " + scriptContent +
        ", scriptComment = " + scriptComment +
        ", isNotice = " + isNotice +
        ", noticeConfig = " + noticeConfig +
        ", isOpen = " + isOpen +
        ", isDelete = " + isDelete +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
