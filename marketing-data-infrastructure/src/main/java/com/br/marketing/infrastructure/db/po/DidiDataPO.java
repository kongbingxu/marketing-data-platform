package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 滴滴流量准入表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_didi_data")
@Data
public class DidiDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 本地文件记录id
     */
    private Long localId;

    /**
     * 手机号
     */
    private String cell;

    /**
     * 类型
     */
    @TableField("`type`")
    private String type;

    /**
     * 状态 1-未推送；2-推送；3-推送失败
     */
    private Integer pushStatus;

    /**
     * 推送日期
     */
    private String pushDate;

    /**
     * 1-准入；2-不准入;3-未知的返回结果
     */
    private Integer isMarketing;

    /**
     * 状态 1-正常，2-非正常，3-重复数据；4-命中有效期数据
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 数据描述
     */
    private String dataMessage;

    /**
     * 媒体名称
     */
    private String mediaName;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 日期
     */
    private Integer createDate;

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

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public Long getLocalId() {
        return localId;
    }

    public void setLocalId(Long localId) {
        this.localId = localId;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(Integer pushStatus) {
        this.pushStatus = pushStatus;
    }

    public String getPushDate() {
        return pushDate;
    }

    public void setPushDate(String pushDate) {
        this.pushDate = pushDate;
    }

    public Integer getIsMarketing() {
        return isMarketing;
    }

    public void setIsMarketing(Integer isMarketing) {
        this.isMarketing = isMarketing;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getDataMessage() {
        return dataMessage;
    }

    public void setDataMessage(String dataMessage) {
        this.dataMessage = dataMessage;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    public Integer getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Integer createDate) {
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
        return "DidiDataPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", localId = " + localId +
        ", cell = " + cell +
        ", type = " + type +
        ", pushStatus = " + pushStatus +
        ", pushDate = " + pushDate +
        ", isMarketing = " + isMarketing +
        ", status = " + status +
        ", dataMessage = " + dataMessage +
        ", mediaName = " + mediaName +
        ", extend = " + extend +
        ", createDate = " + createDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
