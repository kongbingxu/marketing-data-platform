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
 * 客户表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_customer")
public class MarketingCustomerPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合作客户ID
     */
    private String cid;

    private String apiCode;

    /**
     * 备注
     */
    private String message;

    /**
     * incr 增量、all 全量、once 一次
     */
    @TableField("`type`")
    private String type;

    /**
     * 并发数
     */
    private Integer threadNum;

    /**
     * 跑数时间 1实时跑，2 T+1
     */
    private Byte taskTime;

    /**
     * finish或success文件生成时间，默认为1实时,2表示定时,
     */
    private Byte finishDate;

    /**
     * 是否推送客服,1推送,0不推送
     */
    private Byte pushCustomer;

    /**
     * 是否校验黑名单,1校验,0不校验
     */
    private Byte checkBlackList;

    /**
     * 是否校验条数,1校验,0不校验
     */
    private Byte checkRedisNumber;

    /**
     * 是否记录日志,1记录,0不记录
     */
    private Byte saveLog;

    /**
     * 跑分顺序根据此字段倒序排序
     */
    private Byte sort;

    /**
     * 状态 1正常，0删除
     */
    @TableField("`status`")
    private Byte status;

    /**
     * 扩展字段
     */
    private String extendConfigInfo;

    /**
     * api推送并发数
     */
    private Integer pushThreadNum;

    /**
     * 跑分结果推送类型，0文件，1 api，默认支持文件推送
     */
    private Integer pushType;

    /**
     * 推送地址
     */
    private String pushUrl;

    /**
     * 合作客户名称
     */
    @TableField("`name`")
    private String name;

    /**
     * 合作客户简称
     */
    private String shortName;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 是否需要校验请求key值（0:不需要,1:需要,2:不需要(通用强校验),3:需要(通用强校验),4:不需要(通用弱校验),5:需要(通用弱校验)）
     */
    private Byte isCheck;

    /**
     * 是否计费（不计：0，计费：1）
     */
    private Byte isCharging;

    /**
     * 请求处理编码
     */
    private String requestCode;

    /**
     * 响应处理编码
     */
    private String responseCode;

    /**
     * 账号类型 0 测试 1 正式
     */
    private Byte accountType;

    /**
     * 账号状态：0禁用 1启用)
     */
    private Byte accountStatus;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 0:API 1:WEB 2:SFTP
     */
    private String transport;

    /**
     * 无id关联的产品json
     */
    private String mealJson;

    private LocalDateTime officialTime;

    private String modifyUser;

    /**
     * 加密key
     */
    private String encryptionKey;

    /**
     * 解密key
     */
    private String decryptKey;

    /**
     * 流水号：全部默认v2
     */
    private String snVer;

    /**
     * 调用方式：1动态监控 2风险扫描与动态监控 3一次性查询 4定期全量监控
     */
    private Integer callMethod;

    /**
     * 文件加密方式 0 不加密 1 流加密 2 压缩加密
     */
    private Integer fileEncryptionMethods;

    /**
     * 文件加密算法 0 AES-128-CBC 1 AES-256-CBC
     */
    private Integer fileEncryptionAlgorithm;

    /**
     * 文件加密key
     */
    private String fileEncryptionKey;

    /**
     * 创建人
     */
    private String createUser;

    /**
     * 是否输出数据产品 0 否 1 是
     */
    private Byte isOutputDataProduct;

    /**
     * 0 内部用户,1 银行,2 非银行,3 催收用户,4 保险用户,5 其他
     */
    private Integer applyLoanType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getApiCode() {
        return apiCode;
    }

    public void setApiCode(String apiCode) {
        this.apiCode = apiCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getThreadNum() {
        return threadNum;
    }

    public void setThreadNum(Integer threadNum) {
        this.threadNum = threadNum;
    }

    public Byte getTaskTime() {
        return taskTime;
    }

    public void setTaskTime(Byte taskTime) {
        this.taskTime = taskTime;
    }

    public Byte getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(Byte finishDate) {
        this.finishDate = finishDate;
    }

    public Byte getPushCustomer() {
        return pushCustomer;
    }

    public void setPushCustomer(Byte pushCustomer) {
        this.pushCustomer = pushCustomer;
    }

    public Byte getCheckBlackList() {
        return checkBlackList;
    }

    public void setCheckBlackList(Byte checkBlackList) {
        this.checkBlackList = checkBlackList;
    }

    public Byte getCheckRedisNumber() {
        return checkRedisNumber;
    }

    public void setCheckRedisNumber(Byte checkRedisNumber) {
        this.checkRedisNumber = checkRedisNumber;
    }

    public Byte getSaveLog() {
        return saveLog;
    }

    public void setSaveLog(Byte saveLog) {
        this.saveLog = saveLog;
    }

    public Byte getSort() {
        return sort;
    }

    public void setSort(Byte sort) {
        this.sort = sort;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public String getExtendConfigInfo() {
        return extendConfigInfo;
    }

    public void setExtendConfigInfo(String extendConfigInfo) {
        this.extendConfigInfo = extendConfigInfo;
    }

    public Integer getPushThreadNum() {
        return pushThreadNum;
    }

    public void setPushThreadNum(Integer pushThreadNum) {
        this.pushThreadNum = pushThreadNum;
    }

    public Integer getPushType() {
        return pushType;
    }

    public void setPushType(Integer pushType) {
        this.pushType = pushType;
    }

    public String getPushUrl() {
        return pushUrl;
    }

    public void setPushUrl(String pushUrl) {
        this.pushUrl = pushUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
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

    public Byte getIsCheck() {
        return isCheck;
    }

    public void setIsCheck(Byte isCheck) {
        this.isCheck = isCheck;
    }

    public Byte getIsCharging() {
        return isCharging;
    }

    public void setIsCharging(Byte isCharging) {
        this.isCharging = isCharging;
    }

    public String getRequestCode() {
        return requestCode;
    }

    public void setRequestCode(String requestCode) {
        this.requestCode = requestCode;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public Byte getAccountType() {
        return accountType;
    }

    public void setAccountType(Byte accountType) {
        this.accountType = accountType;
    }

    public Byte getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(Byte accountStatus) {
        this.accountStatus = accountStatus;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getTransport() {
        return transport;
    }

    public void setTransport(String transport) {
        this.transport = transport;
    }

    public String getMealJson() {
        return mealJson;
    }

    public void setMealJson(String mealJson) {
        this.mealJson = mealJson;
    }

    public LocalDateTime getOfficialTime() {
        return officialTime;
    }

    public void setOfficialTime(LocalDateTime officialTime) {
        this.officialTime = officialTime;
    }

    public String getModifyUser() {
        return modifyUser;
    }

    public void setModifyUser(String modifyUser) {
        this.modifyUser = modifyUser;
    }

    public String getEncryptionKey() {
        return encryptionKey;
    }

    public void setEncryptionKey(String encryptionKey) {
        this.encryptionKey = encryptionKey;
    }

    public String getDecryptKey() {
        return decryptKey;
    }

    public void setDecryptKey(String decryptKey) {
        this.decryptKey = decryptKey;
    }

    public String getSnVer() {
        return snVer;
    }

    public void setSnVer(String snVer) {
        this.snVer = snVer;
    }

    public Integer getCallMethod() {
        return callMethod;
    }

    public void setCallMethod(Integer callMethod) {
        this.callMethod = callMethod;
    }

    public Integer getFileEncryptionMethods() {
        return fileEncryptionMethods;
    }

    public void setFileEncryptionMethods(Integer fileEncryptionMethods) {
        this.fileEncryptionMethods = fileEncryptionMethods;
    }

    public Integer getFileEncryptionAlgorithm() {
        return fileEncryptionAlgorithm;
    }

    public void setFileEncryptionAlgorithm(Integer fileEncryptionAlgorithm) {
        this.fileEncryptionAlgorithm = fileEncryptionAlgorithm;
    }

    public String getFileEncryptionKey() {
        return fileEncryptionKey;
    }

    public void setFileEncryptionKey(String fileEncryptionKey) {
        this.fileEncryptionKey = fileEncryptionKey;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public Byte getIsOutputDataProduct() {
        return isOutputDataProduct;
    }

    public void setIsOutputDataProduct(Byte isOutputDataProduct) {
        this.isOutputDataProduct = isOutputDataProduct;
    }

    public Integer getApplyLoanType() {
        return applyLoanType;
    }

    public void setApplyLoanType(Integer applyLoanType) {
        this.applyLoanType = applyLoanType;
    }

    @Override
    public String toString() {
        return "MarketingCustomerPO{" +
        "id = " + id +
        ", cid = " + cid +
        ", apiCode = " + apiCode +
        ", message = " + message +
        ", type = " + type +
        ", threadNum = " + threadNum +
        ", taskTime = " + taskTime +
        ", finishDate = " + finishDate +
        ", pushCustomer = " + pushCustomer +
        ", checkBlackList = " + checkBlackList +
        ", checkRedisNumber = " + checkRedisNumber +
        ", saveLog = " + saveLog +
        ", sort = " + sort +
        ", status = " + status +
        ", extendConfigInfo = " + extendConfigInfo +
        ", pushThreadNum = " + pushThreadNum +
        ", pushType = " + pushType +
        ", pushUrl = " + pushUrl +
        ", name = " + name +
        ", shortName = " + shortName +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", isCheck = " + isCheck +
        ", isCharging = " + isCharging +
        ", requestCode = " + requestCode +
        ", responseCode = " + responseCode +
        ", accountType = " + accountType +
        ", accountStatus = " + accountStatus +
        ", startTime = " + startTime +
        ", endTime = " + endTime +
        ", transport = " + transport +
        ", mealJson = " + mealJson +
        ", officialTime = " + officialTime +
        ", modifyUser = " + modifyUser +
        ", encryptionKey = " + encryptionKey +
        ", decryptKey = " + decryptKey +
        ", snVer = " + snVer +
        ", callMethod = " + callMethod +
        ", fileEncryptionMethods = " + fileEncryptionMethods +
        ", fileEncryptionAlgorithm = " + fileEncryptionAlgorithm +
        ", fileEncryptionKey = " + fileEncryptionKey +
        ", createUser = " + createUser +
        ", isOutputDataProduct = " + isOutputDataProduct +
        ", applyLoanType = " + applyLoanType +
        "}";
    }
}
