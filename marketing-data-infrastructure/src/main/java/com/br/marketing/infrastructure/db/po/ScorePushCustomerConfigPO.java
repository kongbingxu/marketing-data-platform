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
 * 跑分结果回传客户字段配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_score_push_customer_config")
public class ScorePushCustomerConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * apicode
     */
    private String apiCode;

    /**
     * 跑分规则编号
     */
    private String scoreRuleShortName;

    /**
     * 字段映射
     */
    private String fieldMapping;

    /**
     * 分数映射字段1
     */
    private String scoreSort1Mapping;

    /**
     * 分数映射字段2
     */
    private String scoreSort2Mapping;

    /**
     * 分数映射字段3
     */
    private String scoreSort3Mapping;

    /**
     * 分数映射字段4
     */
    private String scoreSort4Mapping;

    /**
     * 1-有效；9-无效
     */
    private Integer isDel;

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

    /**
     * 推送类型 1-一天仅推送1次;2-多文件推送多次
     */
    private Integer pushType;

    /**
     * 推送方法
     */
    private String pushMethod;

    /**
     * 资源配置
     */
    private String resourceConfig;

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

    public String getScoreRuleShortName() {
        return scoreRuleShortName;
    }

    public void setScoreRuleShortName(String scoreRuleShortName) {
        this.scoreRuleShortName = scoreRuleShortName;
    }

    public String getFieldMapping() {
        return fieldMapping;
    }

    public void setFieldMapping(String fieldMapping) {
        this.fieldMapping = fieldMapping;
    }

    public String getScoreSort1Mapping() {
        return scoreSort1Mapping;
    }

    public void setScoreSort1Mapping(String scoreSort1Mapping) {
        this.scoreSort1Mapping = scoreSort1Mapping;
    }

    public String getScoreSort2Mapping() {
        return scoreSort2Mapping;
    }

    public void setScoreSort2Mapping(String scoreSort2Mapping) {
        this.scoreSort2Mapping = scoreSort2Mapping;
    }

    public String getScoreSort3Mapping() {
        return scoreSort3Mapping;
    }

    public void setScoreSort3Mapping(String scoreSort3Mapping) {
        this.scoreSort3Mapping = scoreSort3Mapping;
    }

    public String getScoreSort4Mapping() {
        return scoreSort4Mapping;
    }

    public void setScoreSort4Mapping(String scoreSort4Mapping) {
        this.scoreSort4Mapping = scoreSort4Mapping;
    }

    public Integer getIsDel() {
        return isDel;
    }

    public void setIsDel(Integer isDel) {
        this.isDel = isDel;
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

    public Integer getPushType() {
        return pushType;
    }

    public void setPushType(Integer pushType) {
        this.pushType = pushType;
    }

    public String getPushMethod() {
        return pushMethod;
    }

    public void setPushMethod(String pushMethod) {
        this.pushMethod = pushMethod;
    }

    public String getResourceConfig() {
        return resourceConfig;
    }

    public void setResourceConfig(String resourceConfig) {
        this.resourceConfig = resourceConfig;
    }

    @Override
    public String toString() {
        return "ScorePushCustomerConfigPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", scoreRuleShortName = " + scoreRuleShortName +
        ", fieldMapping = " + fieldMapping +
        ", scoreSort1Mapping = " + scoreSort1Mapping +
        ", scoreSort2Mapping = " + scoreSort2Mapping +
        ", scoreSort3Mapping = " + scoreSort3Mapping +
        ", scoreSort4Mapping = " + scoreSort4Mapping +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", pushType = " + pushType +
        ", pushMethod = " + pushMethod +
        ", resourceConfig = " + resourceConfig +
        "}";
    }
}
