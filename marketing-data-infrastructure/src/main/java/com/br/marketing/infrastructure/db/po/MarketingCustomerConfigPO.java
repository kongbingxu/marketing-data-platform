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
 * 客户表配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_customer_config")
public class MarketingCustomerConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String apiCode;

    /**
     * 客户3k的加密类型 1-MD5;2-sha256
     */
    private Integer threeKEncryptType;

    /**
     * 是否生效 1-有效;9-无效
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

    public Integer getThreeKEncryptType() {
        return threeKEncryptType;
    }

    public void setThreeKEncryptType(Integer threeKEncryptType) {
        this.threeKEncryptType = threeKEncryptType;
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
        return "MarketingCustomerConfigPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", threeKEncryptType = " + threeKEncryptType +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
