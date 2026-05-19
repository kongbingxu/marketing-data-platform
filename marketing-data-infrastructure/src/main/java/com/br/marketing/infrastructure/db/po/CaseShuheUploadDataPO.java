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
 * 数禾客户原始上传数据
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_case_shuhe_upload_data")
public class CaseShuheUploadDataPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 请求标识
     */
    private String requestId;

    /**
     * 场景
     */
    private String userType;

    /**
     * 上传日期
     */
    private String uploadDate;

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

    /**
     * 业务字段
     */
    private String jsonData;

    /**
     * 异常信息
     */
    private String errorInfo;

    /**
     * 数据状态 0-正常、1-异常
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 上传数据信息表保存状态 0-成功、1-失败、2-推送mq失败
     */
    private Integer saveInfoStatus;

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

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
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

    public String getJsonData() {
        return jsonData;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public String getErrorInfo() {
        return errorInfo;
    }

    public void setErrorInfo(String errorInfo) {
        this.errorInfo = errorInfo;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getSaveInfoStatus() {
        return saveInfoStatus;
    }

    public void setSaveInfoStatus(Integer saveInfoStatus) {
        this.saveInfoStatus = saveInfoStatus;
    }

    @Override
    public String toString() {
        return "CaseShuheUploadDataPO{" +
        "id = " + id +
        ", apiCode = " + apiCode +
        ", requestId = " + requestId +
        ", userType = " + userType +
        ", uploadDate = " + uploadDate +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", jsonData = " + jsonData +
        ", errorInfo = " + errorInfo +
        ", status = " + status +
        ", saveInfoStatus = " + saveInfoStatus +
        "}";
    }
}
