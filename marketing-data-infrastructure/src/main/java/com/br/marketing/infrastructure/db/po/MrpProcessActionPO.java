package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 规则中心流程记录表
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
@TableName("b_mrp_process_action")
@Data
public class MrpProcessActionPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * traceId
     */
    private String traceId;

    /**
     * 请求来源编号
     */
    private String sourceCode;

    /**
     * 流程处理分类
     */
    private String strategyClassify;

    /**
     * 请求场景
     */
    private String scene;

    /**
     * 请求内容
     */
    private String content;

    /**
     * action状态 1-处理中,2-成功,3-失败
     */
    private Integer actionStatus;

    /**
     * 请求时间
     */
    private Date requestTime;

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
