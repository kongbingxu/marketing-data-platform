package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 重试操作主表
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
@TableName("b_mrp_retry_operate")
@Data
public class MrpRetryOperatePO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 重试类型 1-方法重试；2-接口重试
     */
    private Integer retryType;

    /**
     * 重试服务名
     */
    private String retryService;

    /**
     * 重试方法名
     */
    private String retryMethod;

    /**
     * 重试参数类型
     */
    private String retryParamsType;

    /**
     * 重试参数
     */
    private String retryParams;

    /**
     * 已重试次数
     */
    private Integer retryTotalAttempts;

    /**
     * 重试最大次数
     */
    private Integer retryMaxAttempts;

    /**
     * 重试状态 1-重试中；2-重试成功；3-重试失败
     */
    private Integer retryStatus;

    /**
     * 0-正常,1-逻辑删除
     */
    private Integer deleteFlag;

    /**
     * 创建时间
     */
    //@TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    //@TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;


}
