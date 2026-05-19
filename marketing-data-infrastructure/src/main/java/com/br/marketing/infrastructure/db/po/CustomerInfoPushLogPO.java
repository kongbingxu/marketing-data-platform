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
 * 
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_customer_info_push_log")
public class CustomerInfoPushLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务id
     */
    private Long mId;

    /**
     * 发送的唯一键（任务id+自增值）
     */
    private String batch;

    /**
     * 请求参数
     */
    private String param;

    /**
     * 推送条数
     */
    private Integer pushNum;

    /**
     * 结果值
     */
    private String resultContent;

    /**
     * http状态码
     */
    private String httpStatus;

    /**
     * 返回的状态码
     */
    @TableField("`code`")
    private String code;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 查询接口返回的错误信息
     */
    private String errorContent;

    /**
     * 00-成功，900001-程序错误，900002-公司不存在，900006-请求参数错误，900007-测试条数受限,900009-超出最大上传数量,900013-数据正在导入,900015-数据导入全部失败,900016-案件导入失败（部分成功部分失败）,900031-请求重复
     */
    private String realStauts;

    /**
     * 失败条数
     */
    private Integer failNum;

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

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getParam() {
        return param;
    }

    public void setParam(String param) {
        this.param = param;
    }

    public Integer getPushNum() {
        return pushNum;
    }

    public void setPushNum(Integer pushNum) {
        this.pushNum = pushNum;
    }

    public String getResultContent() {
        return resultContent;
    }

    public void setResultContent(String resultContent) {
        this.resultContent = resultContent;
    }

    public String getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(String httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public String getErrorContent() {
        return errorContent;
    }

    public void setErrorContent(String errorContent) {
        this.errorContent = errorContent;
    }

    public String getRealStauts() {
        return realStauts;
    }

    public void setRealStauts(String realStauts) {
        this.realStauts = realStauts;
    }

    public Integer getFailNum() {
        return failNum;
    }

    public void setFailNum(Integer failNum) {
        this.failNum = failNum;
    }

    @Override
    public String toString() {
        return "CustomerInfoPushLogPO{" +
        "id = " + id +
        ", mId = " + mId +
        ", batch = " + batch +
        ", param = " + param +
        ", pushNum = " + pushNum +
        ", resultContent = " + resultContent +
        ", httpStatus = " + httpStatus +
        ", code = " + code +
        ", createTime = " + createTime +
        ", errorContent = " + errorContent +
        ", realStauts = " + realStauts +
        ", failNum = " + failNum +
        "}";
    }
}
