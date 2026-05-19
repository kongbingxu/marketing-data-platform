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
 * 携程广告平台短信撞库推送日志表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_xiecheng_sms_colliding_data_log")
public class XiechengSmsCollidingDataLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long smsCollidingDataId;

    private String apiCode;

    /**
     * 本地文件记录id
     */
    private Long localId;

    /**
     * 类型
     */
    @TableField("`type`")
    private String type;

    /**
     * 手机号
     */
    private String sha256CodeList;

    /**
     * 手机号
     */
    private String md5Code;

    /**
     * 加密前数据
     */
    private String param;

    /**
     * 加密后数据
     */
    private String paramSecret;

    /**
     * 携程用户：CTRIP 去哪儿用户：QUNAR
     */
    private String orgChannel;

    /**
     * 营销档位（具体值由运营同学实际定义为准）如：重点营销，次重点营销
     */
    private String mktLevel;

    /**
     * 手机号当前因保护期等原因导致暂时不能营销，但后续可重新撞库判断是否可营销,返回值：后续可再次撞库
     */
    private String info;

    /**
     * 核验结果 true：参与营销，false：不参与营销
     */
    private Boolean result;

    /**
     * 状态 0-正常1-待推送 2 推送完成 3 异常
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 数据描述
     */
    private String dataMessage;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 数据释放时间
     */
    private String releaseTime;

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

    public Long getSmsCollidingDataId() {
        return smsCollidingDataId;
    }

    public void setSmsCollidingDataId(Long smsCollidingDataId) {
        this.smsCollidingDataId = smsCollidingDataId;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public Long getLocalId() {
        return localId;
    }

    public void setLocalId(Long localId) {
        this.localId = localId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSha256CodeList() {
        return sha256CodeList;
    }

    public void setSha256CodeList(String sha256CodeList) {
        this.sha256CodeList = sha256CodeList;
    }

    public String getMd5Code() {
        return md5Code;
    }

    public void setMd5Code(String md5Code) {
        this.md5Code = md5Code;
    }

    public String getParam() {
        return param;
    }

    public void setParam(String param) {
        this.param = param;
    }

    public String getParamSecret() {
        return paramSecret;
    }

    public void setParamSecret(String paramSecret) {
        this.paramSecret = paramSecret;
    }

    public String getOrgChannel() {
        return orgChannel;
    }

    public void setOrgChannel(String orgChannel) {
        this.orgChannel = orgChannel;
    }

    public String getMktLevel() {
        return mktLevel;
    }

    public void setMktLevel(String mktLevel) {
        this.mktLevel = mktLevel;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public Boolean getResult() {
        return result;
    }

    public void setResult(Boolean result) {
        this.result = result;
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

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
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
        return "XiechengSmsCollidingDataLogPO{" +
        "id = " + id +
        ", smsCollidingDataId = " + smsCollidingDataId +
        ", apiCode = " + apiCode +
        ", localId = " + localId +
        ", type = " + type +
        ", sha256CodeList = " + sha256CodeList +
        ", md5Code = " + md5Code +
        ", param = " + param +
        ", paramSecret = " + paramSecret +
        ", orgChannel = " + orgChannel +
        ", mktLevel = " + mktLevel +
        ", info = " + info +
        ", result = " + result +
        ", status = " + status +
        ", dataMessage = " + dataMessage +
        ", extend = " + extend +
        ", releaseTime = " + releaseTime +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
