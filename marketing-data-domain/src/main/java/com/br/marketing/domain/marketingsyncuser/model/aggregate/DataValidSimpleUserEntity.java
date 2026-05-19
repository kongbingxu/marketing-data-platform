package com.br.marketing.domain.marketingsyncuser.model.aggregate;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class DataValidSimpleUserEntity {
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 客户批次号
     */
    private String cusBatch;

    /**
     * 请求批次
     */
    private String requestBatch;

    /**
     * 用户唯一编号
     */
    private String custNum;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 姓名
     */
    private String name;

    /**
     * 电话
     */
    private String cell;

    /**
     * 明文手机号
     */
    private String cellExposed;

    /**
     * MD5手机号
     */
    private String cellMd5;

    /**
     * sha256手机号
     */
    private String cellSha256;

    /**
     * 场景
     */
    private String groupType;

    /**
     * 新场景-替代group_type
     */
    private String userType;

    /**
     * 操作类型
     */
    private String operateType;

    /**
     * 日期
     */
    private String registerDate;

    /**
     * 预留字段1
     */
    private String reserveField1;

    /**
     * 预留字段2
     */
    private String reserveField2;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */

    private Date updateTime;

    /**
     * 执行日期
     */
    private String appletDate;

    /**
     * 预留剔除状态字段 1：正常，2：剔除
     */
    private Integer status;

    /**
     * 类型 MD5、Sha256
     */
    private String failType;

    /**
     * 是否重复 1-未去重; 2-不重复;3-重复;
     */
    private Integer isRepeat;

    /**
     * 用户上传时间
     */
    private LocalDateTime appletTime;

    /**
     * 有效的开始日期
     */
    private String validStartDate;

    /**
     * 有效的截止日期
     */
    private String validEndDate;

    /**
     * 合并的数据结果
     */
    private JSONObject varDto;

    /**
     * 性别 男/女
     */
    private String gender;

    /**
     * 明文姓名
     */
    private String nameExposed;
}
