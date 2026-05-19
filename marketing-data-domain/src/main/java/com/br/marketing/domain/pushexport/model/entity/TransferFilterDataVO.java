package com.br.marketing.domain.pushexport.model.entity;

import lombok.Data;

import java.util.Date;

@Data
public class TransferFilterDataVO {

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 客户案件编号
     */
    private String custNum;

    /**
     * 手机号
     */
    private String cell;

    /**
     * 手机号md5
     */
    private String cellMd5;

    /**
     * 手机号sha256
     */
    private String cellSha256;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 姓名
     */
    private String name;

    /**
     * 客户批次号 taskId
     */
    private String cusBatch;

    /**
     * 机构运营场景
     */
    private String userType;

    /**
     * 场景
     */
    private String groupType;

    /**
     * 是否登录 1是0否
     */
    private String ifLogin;

    /**
     * 登录时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String loginTime;

    /**
     * 客群名称
     */
    private String customName;

    /**
     * 是否注册 1是0否
     */
    private String ifRegister;

    /**
     * 注册时间 yyyy-mm-dd hh:mm:ss:SSS
     */
    private String registerTime;

    /**
     * 是否进件 1是0否
     */
    private String ifApply;

    /**
     * 进件时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String applyDt;

    /**
     * 审批时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String applyTime;

    /**
     * 审批结果 1是0否
     */
    private String applyResult;

    /**
     * 拒绝时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String refuseTime;

    /**
     * 授信时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String auditTime;

    /**
     * 授信总金额
     */
    private String auditAmount;

    /**
     * 是否提现 1是0否
     */
    private String ifLent;

    /**
     * 提现时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String lentTime;

    /**
     * 提现金额
     */
    private String lentAmount;

    /**
     * 未提现额度
     */
    private String unlentAmount;

    /**
     * 是否结清 1是0否
     */
    private String ifSettle;

    /**
     * 结清时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String settleTime;

    /**
     * 活动类型
     */
    private String activity;

    /**
     * 结案状态 0未结案1已结案
     */
    private String caseStatus;

    /**
     * 案件有效性 0无效1有效
     */
    private String caseEffective;

    /**
     * 是否转化 1是0否
     */
    private String ifTransform;

    /**
     * 转化时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String transformTime;

    /**
     * 购买存款产品名称
     */
    private String applyProductName;

    /**
     * 数据周期
     */
    private String pushTime;

    /**
     * 购买存款产品金额
     */
    private String applyAmount;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 用户姓（明文）
     */
    private String firstName;

    /**
     * 业务类型
     */
    private String bizType;

    /**
     * 事件触发时间 yyyy-MM-dd HH:mm:ss
     */
    private String eventTime;

    /**
     * 事件类型
     */
    private String eventType;

    /**
     * 授信额度状态: 冻结、有效、过期
     */
    private String amountStatus;

    /**
     * 高应用状态
     */
    private String highApplyStatus;

    /**
     * 额度分段
     */
    private String auditAmountGroup;

    /**
     * 首借金额分段
     */
    private String lentAmountGroup;

    /**
     * 借款方式
     */
    private String lentType;

    /**
     * 是否申请提现
     */
    private String applyLoan;

    /**
     * 申请提现时间
     */
    private String applyLoanTime;

    /**
     * 	申请提现金额
     */
    private String applyLoanAmount;

    /**
     * 接⼝对应名称
     */
    private String channel;

    /**
     * 是否申请大额提额
     */
    private String raiseLimit;

    /**
     * 申请大额提额时间
     */
    private String raiseLimitTime;

    /**
     * 申请大额提额是否通过
     */
    private String raiseLimitResult;

    /**
     * 注册渠道
     */
    private String registerChannel;

    /**
     * 放款状态
     */
    private String loantResult;

    /**
     * 申请提大额方式
     */
    private String raiseLimiType;

    /**
     * 提额成功方式
     */
    private String raiseLimiSuccess;

    /**
     * 利率
     */
    private String rate;

    /**
     * 已用额度
     */
    private String usedAmount;

    /**
     * 剩余额度
     */
    private String availableAmount;

    /**
     * 	结算费率
     */
    private String settleRatio;

    /**
     * 推荐提大额方式
     */
    private String recommendType;

    /**
     * 转化类型
     */
    private String convType;

    /**
     * 是否黑名单
     */
    private String isBlack;

    /**
     * 黑名单生效截止时间
     */
    private String blackTime;

    /**
     * 登录渠道
     */
    private String loginChannel;

    /**
     * 放款状态
     */
    private String loanResult;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 案件有效期
     */
    private String effectiveTime;

    /**
     * 支用时间（最近一次）
     */
    private String transformTimeNew;

    /**
     * 支用总金额（运营期内累计）
     */
    private String lentAmountNew;

    /**
     * 数字枚举
     */
    private String couponType;

    /**
     * 发券有效期
     */
    private String couponTime;


    /**
     * 机构名称
     */
    private String orgName;

    /**
     * 数据源
     */
    private String source;

    /**
     * 创建时间yyyy-mm-dd hh:mm:ss:SSS
     */
    private String insertTime;

    /**
     * 业务保留字段1
     */
    private String reserveField1;

    /**
     * 业务保留字段2
     */
    private String reserveField2;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 修改时间
     */
    private String updateTime;

    /**
     * 客户请求日期
     */
    private String requestData;

    /**
     * 客户请求时间
     */
    private String requestTime;

    /**
     * 上传日期
     */
    private String appletDate;

    /**
     * 用户上传时间
     */
    private String appletDime;

    /**
     * 日期 yyyy-mm-dd hh:mm:ss:SSS
     */
    private String registerDate;

}
