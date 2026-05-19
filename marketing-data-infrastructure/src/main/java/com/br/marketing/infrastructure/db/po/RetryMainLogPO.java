package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 重试主表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_retry_main_log")
@Data
public class RetryMainLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 发号自增id
     */
    private Long incrId;

    /**
     * 重试类型 1-方法重试；2-接口重试
     */
    private Integer retryType;

    /**
     * 重试参数
     */
    private String retryParam;

    /**
     * 重试参数类名称
     */
    private String retryParamType;

    /**
     * 重试服务名
     */
    private String retryService;

    /**
     * 重试方法名称
     */
    private String retryMethod;

    /**
     * 重试次数
     */
    private Integer retryNum;

    /**
     * 重试最大次数
     */
    private Integer retryMaxNum;

    /**
     * 重试状态 1-重试中；2-重试成功；3-重试失败
     */
    private Integer retryStatus;

    /**
     * 入库时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 重试service的实现类型1-aop
     */
    private Integer serviceType;

}
