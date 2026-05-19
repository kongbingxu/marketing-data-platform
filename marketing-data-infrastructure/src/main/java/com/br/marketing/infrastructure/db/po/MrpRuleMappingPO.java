package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 规则映射表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-11-26
 */
@TableName("b_mrp_rule_mapping")
public class MrpRuleMappingPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * apiCode
     */
    private String apiCode;

    /**
     * 数据源类型
     */
    private Integer sourceType;

    /**
     * 规则场景
     */
    private String ruleScene;

    /**
     * 0-正常,1-删除
     */
    private Integer deleteFlag;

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

    public Integer getSourceType() {
        return sourceType;
    }

    public void setSourceType(Integer sourceType) {
        this.sourceType = sourceType;
    }

    public String getRuleScene() {
        return ruleScene;
    }

    public void setRuleScene(String ruleScene) {
        this.ruleScene = ruleScene;
    }

    public Integer getDeleteFlag() {
        return deleteFlag;
    }

    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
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
        return "MrpRuleMappingPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", sourceType = " + sourceType +
        ", ruleScene = " + ruleScene +
        ", deleteFlag = " + deleteFlag +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
