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
 * 营销系统调用三方接口，记录接口请求数据，以便后续数据对比
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_interface_data_compare")
public class InterfaceDataComparePO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 三方接口 1:人工黑名单,2:人工转化,3:客服黑名单,4:客服转化,5:人工拨打推送
     */
    private Integer externalInterface;

    /**
     * 数据id，逗号拼接
     */
    private String arguments;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 备注
     */
    private String remark;

    private Long transferInfoId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getExternalInterface() {
        return externalInterface;
    }

    public void setExternalInterface(Integer externalInterface) {
        this.externalInterface = externalInterface;
    }

    public String getArguments() {
        return arguments;
    }

    public void setArguments(String arguments) {
        this.arguments = arguments;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Long getTransferInfoId() {
        return transferInfoId;
    }

    public void setTransferInfoId(Long transferInfoId) {
        this.transferInfoId = transferInfoId;
    }

    @Override
    public String toString() {
        return "InterfaceDataComparePO{" +
        "id = " + id +
        ", externalInterface = " + externalInterface +
        ", arguments = " + arguments +
        ", createTime = " + createTime +
        ", remark = " + remark +
        ", transferInfoId = " + transferInfoId +
        "}";
    }
}
