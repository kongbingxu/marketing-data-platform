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
 * 商户策略产品配置表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_strategy_product_config")
public class StrategyProductConfigPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 返回用户基本字段表头 字段用逗号分隔
     */
    private String baseInfo;

    /**
     * 策略产品配置信息
     */
    private String strategyProductJson;

    /**
     * 删除标志 1-有效；9-删除
     */
    private Integer isDel;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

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

    public String getBaseInfo() {
        return baseInfo;
    }

    public void setBaseInfo(String baseInfo) {
        this.baseInfo = baseInfo;
    }

    public String getStrategyProductJson() {
        return strategyProductJson;
    }

    public void setStrategyProductJson(String strategyProductJson) {
        this.strategyProductJson = strategyProductJson;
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

    @Override
    public String toString() {
        return "StrategyProductConfigPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", baseInfo = " + baseInfo +
        ", strategyProductJson = " + strategyProductJson +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        "}";
    }
}
