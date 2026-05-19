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
 * 定制化配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("variable_allocation")
public class VariableAllocationPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分配记录的唯一标识符
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 客户编号
     */
    private String apiCode;

    /**
     * 变量分配的类型
     */
    private String allocationType;

    /**
     * 变量分配的值（JSON格式）
     */
    private String allocationValue;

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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getAllocationType() {
        return allocationType;
    }

    public void setAllocationType(String allocationType) {
        this.allocationType = allocationType;
    }

    public String getAllocationValue() {
        return allocationValue;
    }

    public void setAllocationValue(String allocationValue) {
        this.allocationValue = allocationValue;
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
        return "VariableAllocationPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", allocationType = " + allocationType +
        ", allocationValue = " + allocationValue +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
