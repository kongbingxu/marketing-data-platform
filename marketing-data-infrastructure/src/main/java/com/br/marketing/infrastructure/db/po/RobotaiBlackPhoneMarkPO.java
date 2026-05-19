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
 * 客服黑名单推送结束标识表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_robotai_black_phone_mark")
public class RobotaiBlackPhoneMarkPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 推送结束时间(yyyy-MM-dd)
     */
    private String pushEndDate;

    /**
     * 客服推送黑名单结束标识时间
     */
    private String pushEndTime;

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

    public String getPushEndDate() {
        return pushEndDate;
    }

    public void setPushEndDate(String pushEndDate) {
        this.pushEndDate = pushEndDate;
    }

    public String getPushEndTime() {
        return pushEndTime;
    }

    public void setPushEndTime(String pushEndTime) {
        this.pushEndTime = pushEndTime;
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
        return "RobotaiBlackPhoneMarkPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", pushEndDate = " + pushEndDate +
        ", pushEndTime = " + pushEndTime +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
