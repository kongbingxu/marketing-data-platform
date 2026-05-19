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
 * 转化数据预处理表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_transfer_action_front")
public class TransferActionFrontPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 任务状态 1-未执行；2-执行结束；
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 执行类型1-客服转化；2-电销
     */
    private Integer actionType;

    /**
     * 执行日期 格式 yyyy-MM-dd
     */
    private String actionData;

    /**
     * 有效标志，1-有效；9-无效
     */
    private Integer isDel;

    /**
     * 入库日期
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 备注
     */
    private String remark;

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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getActionType() {
        return actionType;
    }

    public void setActionType(Integer actionType) {
        this.actionType = actionType;
    }

    public String getActionData() {
        return actionData;
    }

    public void setActionData(String actionData) {
        this.actionData = actionData;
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "TransferActionFrontPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", status = " + status +
        ", actionType = " + actionType +
        ", actionData = " + actionData +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", remark = " + remark +
        "}";
    }
}
