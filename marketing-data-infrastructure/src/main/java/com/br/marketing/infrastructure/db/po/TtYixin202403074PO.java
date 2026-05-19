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
 * 
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("tt_yixin_20240307_4")
public class TtYixin202403074PO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "tid", type = IdType.AUTO)
    private Long tid;

    private String requestTime;

    private String batchNumber;

    private String cusNum;

    private String strategyId;

    private String version;

    private String cell;

    private String id;

    @TableField("`name`")
    private String name;

    private String customName;

    private String ifRegister;

    private String userType;

    private String usertypeSp;

    private BigDecimal scorescashonyxxy;

    private BigDecimal scorescashonyxcd;

    private BigDecimal scorescashonyxcd06;

    private BigDecimal scorescashonyxgjf;

    private BigDecimal scorescashonyxgedf;

    private BigDecimal scorescashonzcwjjcd;

    private BigDecimal scorescashonyxjj;

    private BigDecimal scorescashonyxfk;

    private BigDecimal scorescashonyxsx;

    private String sdScorescashonyxxyPdCellProvince;

    private String sdScorescashonyxxyPdCellType;

    private BigDecimal sdScorescashonyxcd06PdIdApplyAge;

    private BigDecimal sdScorescashonyxgjfRuleFit;

    private BigDecimal aeD3IdNbankAllnum;

    private BigDecimal aeD3CellNbankAllnum;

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

    private String cellLog;

    public Long getTid() {
        return tid;
    }

    public void setTid(Long tid) {
        this.tid = tid;
    }

    public String getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(String requestTime) {
        this.requestTime = requestTime;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getCusNum() {
        return cusNum;
    }

    public void setCusNum(String cusNum) {
        this.cusNum = cusNum;
    }

    public String getStrategyId() {
        return strategyId;
    }

    public void setStrategyId(String strategyId) {
        this.strategyId = strategyId;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCustomName() {
        return customName;
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    public String getIfRegister() {
        return ifRegister;
    }

    public void setIfRegister(String ifRegister) {
        this.ifRegister = ifRegister;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUsertypeSp() {
        return usertypeSp;
    }

    public void setUsertypeSp(String usertypeSp) {
        this.usertypeSp = usertypeSp;
    }

    public BigDecimal getScorescashonyxxy() {
        return scorescashonyxxy;
    }

    public void setScorescashonyxxy(BigDecimal scorescashonyxxy) {
        this.scorescashonyxxy = scorescashonyxxy;
    }

    public BigDecimal getScorescashonyxcd() {
        return scorescashonyxcd;
    }

    public void setScorescashonyxcd(BigDecimal scorescashonyxcd) {
        this.scorescashonyxcd = scorescashonyxcd;
    }

    public BigDecimal getScorescashonyxcd06() {
        return scorescashonyxcd06;
    }

    public void setScorescashonyxcd06(BigDecimal scorescashonyxcd06) {
        this.scorescashonyxcd06 = scorescashonyxcd06;
    }

    public BigDecimal getScorescashonyxgjf() {
        return scorescashonyxgjf;
    }

    public void setScorescashonyxgjf(BigDecimal scorescashonyxgjf) {
        this.scorescashonyxgjf = scorescashonyxgjf;
    }

    public BigDecimal getScorescashonyxgedf() {
        return scorescashonyxgedf;
    }

    public void setScorescashonyxgedf(BigDecimal scorescashonyxgedf) {
        this.scorescashonyxgedf = scorescashonyxgedf;
    }

    public BigDecimal getScorescashonzcwjjcd() {
        return scorescashonzcwjjcd;
    }

    public void setScorescashonzcwjjcd(BigDecimal scorescashonzcwjjcd) {
        this.scorescashonzcwjjcd = scorescashonzcwjjcd;
    }

    public BigDecimal getScorescashonyxjj() {
        return scorescashonyxjj;
    }

    public void setScorescashonyxjj(BigDecimal scorescashonyxjj) {
        this.scorescashonyxjj = scorescashonyxjj;
    }

    public BigDecimal getScorescashonyxfk() {
        return scorescashonyxfk;
    }

    public void setScorescashonyxfk(BigDecimal scorescashonyxfk) {
        this.scorescashonyxfk = scorescashonyxfk;
    }

    public BigDecimal getScorescashonyxsx() {
        return scorescashonyxsx;
    }

    public void setScorescashonyxsx(BigDecimal scorescashonyxsx) {
        this.scorescashonyxsx = scorescashonyxsx;
    }

    public String getSdScorescashonyxxyPdCellProvince() {
        return sdScorescashonyxxyPdCellProvince;
    }

    public void setSdScorescashonyxxyPdCellProvince(String sdScorescashonyxxyPdCellProvince) {
        this.sdScorescashonyxxyPdCellProvince = sdScorescashonyxxyPdCellProvince;
    }

    public String getSdScorescashonyxxyPdCellType() {
        return sdScorescashonyxxyPdCellType;
    }

    public void setSdScorescashonyxxyPdCellType(String sdScorescashonyxxyPdCellType) {
        this.sdScorescashonyxxyPdCellType = sdScorescashonyxxyPdCellType;
    }

    public BigDecimal getSdScorescashonyxcd06PdIdApplyAge() {
        return sdScorescashonyxcd06PdIdApplyAge;
    }

    public void setSdScorescashonyxcd06PdIdApplyAge(BigDecimal sdScorescashonyxcd06PdIdApplyAge) {
        this.sdScorescashonyxcd06PdIdApplyAge = sdScorescashonyxcd06PdIdApplyAge;
    }

    public BigDecimal getSdScorescashonyxgjfRuleFit() {
        return sdScorescashonyxgjfRuleFit;
    }

    public void setSdScorescashonyxgjfRuleFit(BigDecimal sdScorescashonyxgjfRuleFit) {
        this.sdScorescashonyxgjfRuleFit = sdScorescashonyxgjfRuleFit;
    }

    public BigDecimal getAeD3IdNbankAllnum() {
        return aeD3IdNbankAllnum;
    }

    public void setAeD3IdNbankAllnum(BigDecimal aeD3IdNbankAllnum) {
        this.aeD3IdNbankAllnum = aeD3IdNbankAllnum;
    }

    public BigDecimal getAeD3CellNbankAllnum() {
        return aeD3CellNbankAllnum;
    }

    public void setAeD3CellNbankAllnum(BigDecimal aeD3CellNbankAllnum) {
        this.aeD3CellNbankAllnum = aeD3CellNbankAllnum;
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

    public String getCellLog() {
        return cellLog;
    }

    public void setCellLog(String cellLog) {
        this.cellLog = cellLog;
    }

    @Override
    public String toString() {
        return "TtYixin202403074PO{" +
        "tid = " + tid +
        ", requestTime = " + requestTime +
        ", batchNumber = " + batchNumber +
        ", cusNum = " + cusNum +
        ", strategyId = " + strategyId +
        ", version = " + version +
        ", cell = " + cell +
        ", id = " + id +
        ", name = " + name +
        ", customName = " + customName +
        ", ifRegister = " + ifRegister +
        ", userType = " + userType +
        ", usertypeSp = " + usertypeSp +
        ", scorescashonyxxy = " + scorescashonyxxy +
        ", scorescashonyxcd = " + scorescashonyxcd +
        ", scorescashonyxcd06 = " + scorescashonyxcd06 +
        ", scorescashonyxgjf = " + scorescashonyxgjf +
        ", scorescashonyxgedf = " + scorescashonyxgedf +
        ", scorescashonzcwjjcd = " + scorescashonzcwjjcd +
        ", scorescashonyxjj = " + scorescashonyxjj +
        ", scorescashonyxfk = " + scorescashonyxfk +
        ", scorescashonyxsx = " + scorescashonyxsx +
        ", sdScorescashonyxxyPdCellProvince = " + sdScorescashonyxxyPdCellProvince +
        ", sdScorescashonyxxyPdCellType = " + sdScorescashonyxxyPdCellType +
        ", sdScorescashonyxcd06PdIdApplyAge = " + sdScorescashonyxcd06PdIdApplyAge +
        ", sdScorescashonyxgjfRuleFit = " + sdScorescashonyxgjfRuleFit +
        ", aeD3IdNbankAllnum = " + aeD3IdNbankAllnum +
        ", aeD3CellNbankAllnum = " + aeD3CellNbankAllnum +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        ", cellLog = " + cellLog +
        "}";
    }
}
