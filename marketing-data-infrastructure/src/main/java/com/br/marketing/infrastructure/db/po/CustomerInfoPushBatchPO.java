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
 * 执行批次表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_customer_info_push_batch")
public class CustomerInfoPushBatchPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务流水号
     */
    private Long mId;

    /**
     * 商户编号
     */
    private String mApiCode;

    /**
     * 批次号
     */
    private String mBatchNumber;

    /**
     * 客户批次号
     */
    private String mCusBatchNumber;

    /**
     * 跑分记录id
     */
    private Long mFileId;

    /**
     * 逻辑删除 1-有效；9-无效
     */
    private Integer isDel;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新记录时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getmId() {
        return mId;
    }

    public void setmId(Long mId) {
        this.mId = mId;
    }

    public String getmApiCode() {
        return mApiCode;
    }

    public void setmApiCode(String mApiCode) {
        this.mApiCode = mApiCode;
    }

    public String getmBatchNumber() {
        return mBatchNumber;
    }

    public void setmBatchNumber(String mBatchNumber) {
        this.mBatchNumber = mBatchNumber;
    }

    public String getmCusBatchNumber() {
        return mCusBatchNumber;
    }

    public void setmCusBatchNumber(String mCusBatchNumber) {
        this.mCusBatchNumber = mCusBatchNumber;
    }

    public Long getmFileId() {
        return mFileId;
    }

    public void setmFileId(Long mFileId) {
        this.mFileId = mFileId;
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
        return "CustomerInfoPushBatchPO{" +
        "id = " + id +
        ", mId = " + mId +
        ", mApiCode = " + mApiCode +
        ", mBatchNumber = " + mBatchNumber +
        ", mCusBatchNumber = " + mCusBatchNumber +
        ", mFileId = " + mFileId +
        ", isDel = " + isDel +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
