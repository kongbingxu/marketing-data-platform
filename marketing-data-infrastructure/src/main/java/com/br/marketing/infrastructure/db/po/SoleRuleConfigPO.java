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
 * 去重规则表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_sole_rule_config")
public class SoleRuleConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 去重规则名称
     */
    private String soleName;

    /**
     * 去重字段
     */
    private String soleFields;

    /**
     * 开启状态 1-开启；2-禁用；3-开启中
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 删除标志；1-正常；9-删除；
     */
    private Integer isDel;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 去重时间周期
     */
    private Integer soleCycleTimes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSoleName() {
        return soleName;
    }

    public void setSoleName(String soleName) {
        this.soleName = soleName;
    }

    public String getSoleFields() {
        return soleFields;
    }

    public void setSoleFields(String soleFields) {
        this.soleFields = soleFields;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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

    public Integer getSoleCycleTimes() {
        return soleCycleTimes;
    }

    public void setSoleCycleTimes(Integer soleCycleTimes) {
        this.soleCycleTimes = soleCycleTimes;
    }

    @Override
    public String toString() {
        return "SoleRuleConfigPO{" +
        "id = " + id +
        ", soleName = " + soleName +
        ", soleFields = " + soleFields +
        ", status = " + status +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", soleCycleTimes = " + soleCycleTimes +
        "}";
    }
}
