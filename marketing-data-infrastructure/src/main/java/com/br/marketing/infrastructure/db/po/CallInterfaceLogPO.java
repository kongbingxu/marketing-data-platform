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
 * 接口被调用日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_call_interface_log")
public class CallInterfaceLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 请求id
     */
    private String requestId;

    /**
     * 请求参数
     */
    private String requestParam;

    /**
     * 方法名称
     */
    private String url;

    /**
     * 返回结果
     */
    private String result;

    /**
     * httpcode
     */
    private Integer httpCode;

    /**
     * 成功标识1-成功；2-失败
     */
    @TableField("`code`")
    private Integer code;

    /**
     * 调用次数
     */
    private Integer callTime;

    /**
     * 最大调用次数
     */
    private Integer maxCallTime;

    /**
     * 重调参数
     */
    private String retryParam;

    /**
     * 重调类型 1-url;2-内部方法
     */
    private Integer retryType;

    /**
     * 重调内部类
     */
    private String retryInnerClass;

    /**
     * 重调内部方法
     */
    private String retryInnerMethod;

    /**
     * 耗时
     */
    @TableField("`expire`")
    private String expire;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Integer getHttpCode() {
        return httpCode;
    }

    public void setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public Integer getCallTime() {
        return callTime;
    }

    public void setCallTime(Integer callTime) {
        this.callTime = callTime;
    }

    public Integer getMaxCallTime() {
        return maxCallTime;
    }

    public void setMaxCallTime(Integer maxCallTime) {
        this.maxCallTime = maxCallTime;
    }

    public String getRetryParam() {
        return retryParam;
    }

    public void setRetryParam(String retryParam) {
        this.retryParam = retryParam;
    }

    public Integer getRetryType() {
        return retryType;
    }

    public void setRetryType(Integer retryType) {
        this.retryType = retryType;
    }

    public String getRetryInnerClass() {
        return retryInnerClass;
    }

    public void setRetryInnerClass(String retryInnerClass) {
        this.retryInnerClass = retryInnerClass;
    }

    public String getRetryInnerMethod() {
        return retryInnerMethod;
    }

    public void setRetryInnerMethod(String retryInnerMethod) {
        this.retryInnerMethod = retryInnerMethod;
    }

    public String getExpire() {
        return expire;
    }

    public void setExpire(String expire) {
        this.expire = expire;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "CallInterfaceLogPO{" +
        "id = " + id +
        ", requestId = " + requestId +
        ", requestParam = " + requestParam +
        ", url = " + url +
        ", result = " + result +
        ", httpCode = " + httpCode +
        ", code = " + code +
        ", callTime = " + callTime +
        ", maxCallTime = " + maxCallTime +
        ", retryParam = " + retryParam +
        ", retryType = " + retryType +
        ", retryInnerClass = " + retryInnerClass +
        ", retryInnerMethod = " + retryInnerMethod +
        ", expire = " + expire +
        ", createTime = " + createTime +
        "}";
    }
}
