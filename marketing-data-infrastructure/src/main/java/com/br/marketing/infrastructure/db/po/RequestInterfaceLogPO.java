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
 * 接口被第三方调用日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_request_interface_log")
public class RequestInterfaceLogPO implements Serializable {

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
     * apiCode
     */
    private String apiCode;

    /**
     * 请求参数
     */
    private String requestParam;

    /**
     * 方法名称
     */
    private String url;

    /**
     * header信息
     */
    private String header;

    /**
     * 返回结果
     */
    private String result;

    /**
     * httpcode
     */
    private Integer httpCode;

    /**
     * 调用次数
     */
    private Integer callTime;

    /**
     * 耗时
     */
    @TableField("`expire`")
    private Long expire;

    /**
     * 扩展信息
     */
    private String extendInfo;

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

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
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

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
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

    public Integer getCallTime() {
        return callTime;
    }

    public void setCallTime(Integer callTime) {
        this.callTime = callTime;
    }

    public Long getExpire() {
        return expire;
    }

    public void setExpire(Long expire) {
        this.expire = expire;
    }

    public String getExtendInfo() {
        return extendInfo;
    }

    public void setExtendInfo(String extendInfo) {
        this.extendInfo = extendInfo;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "RequestInterfaceLogPO{" +
        "id = " + id +
        ", requestId = " + requestId +
        ", apiCode = " + apiCode +
        ", requestParam = " + requestParam +
        ", url = " + url +
        ", header = " + header +
        ", result = " + result +
        ", httpCode = " + httpCode +
        ", callTime = " + callTime +
        ", expire = " + expire +
        ", extendInfo = " + extendInfo +
        ", createTime = " + createTime +
        "}";
    }
}
