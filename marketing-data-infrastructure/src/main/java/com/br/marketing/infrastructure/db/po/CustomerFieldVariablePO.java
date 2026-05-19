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
 * 客户配置变量值字典表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_customer_field_variable")
public class CustomerFieldVariablePO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户编号
     */
    private String apiCode;

    /**
     * 字段名称
     */
    private String fieldName;

    /**
     * 字段类型;1-产品字段;2-用户上传字段
     */
    private Integer fieldSource;

    /**
     * 字段来源;0-空字符串；1-表固定字段；2-扩展字段
     */
    private Integer fieldSourceType;

    /**
     * 降序排列字段
     */
    private Integer fieldSort;

    /**
     * 字段描述
     */
    private String fieldDesc;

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

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public Integer getFieldSource() {
        return fieldSource;
    }

    public void setFieldSource(Integer fieldSource) {
        this.fieldSource = fieldSource;
    }

    public Integer getFieldSourceType() {
        return fieldSourceType;
    }

    public void setFieldSourceType(Integer fieldSourceType) {
        this.fieldSourceType = fieldSourceType;
    }

    public Integer getFieldSort() {
        return fieldSort;
    }

    public void setFieldSort(Integer fieldSort) {
        this.fieldSort = fieldSort;
    }

    public String getFieldDesc() {
        return fieldDesc;
    }

    public void setFieldDesc(String fieldDesc) {
        this.fieldDesc = fieldDesc;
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

    @Override
    public String toString() {
        return "CustomerFieldVariablePO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", fieldName = " + fieldName +
        ", fieldSource = " + fieldSource +
        ", fieldSourceType = " + fieldSourceType +
        ", fieldSort = " + fieldSort +
        ", fieldDesc = " + fieldDesc +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
