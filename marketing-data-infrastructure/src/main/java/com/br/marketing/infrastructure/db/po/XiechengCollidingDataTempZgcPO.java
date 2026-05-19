package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 携程测试临时表勿删
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_xiecheng_colliding_data_temp_zgc")
public class XiechengCollidingDataTempZgcPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 手机号
     */
    private String cell;

    /**
     * batch_num
     */
    private String batchNumber;

    private BigDecimal scorencashonxcsx4;

    /**
     * 状态 0-正常 1-删除
     */
    private Integer isDelete;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField("`status`")
    private Integer status;

    private String dataMessage;

    private Integer pushStaus;

    private Integer createDate;

    private Integer localId;

    private String apiCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public BigDecimal getScorencashonxcsx4() {
        return scorencashonxcsx4;
    }

    public void setScorencashonxcsx4(BigDecimal scorencashonxcsx4) {
        this.scorencashonxcsx4 = scorencashonxcsx4;
    }

    public Integer getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(Integer isDelete) {
        this.isDelete = isDelete;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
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

    public Integer getPushStaus() {
        return pushStaus;
    }

    public void setPushStaus(Integer pushStaus) {
        this.pushStaus = pushStaus;
    }

    public Integer getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Integer createDate) {
        this.createDate = createDate;
    }

    public Integer getLocalId() {
        return localId;
    }

    public void setLocalId(Integer localId) {
        this.localId = localId;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    @Override
    public String toString() {
        return "XiechengCollidingDataTempZgcPO{" +
        "id = " + id +
        ", cell = " + cell +
        ", batchNumber = " + batchNumber +
        ", scorencashonxcsx4 = " + scorencashonxcsx4 +
        ", isDelete = " + isDelete +
        ", extend = " + extend +
        ", createTime = " + createTime +
        ", status = " + status +
        ", dataMessage = " + dataMessage +
        ", pushStaus = " + pushStaus +
        ", createDate = " + createDate +
        ", localId = " + localId +
        ", apiCode = " + apiCode +
        "}";
    }
}
