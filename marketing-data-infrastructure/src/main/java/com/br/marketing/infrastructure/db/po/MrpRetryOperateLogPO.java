package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 重试操作日志表
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
@TableName("b_mrp_retry_operate_log")
@Data
public class MrpRetryOperateLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 主表id
     */
    private Long operateId;

    /**
     * 重试结果
     */
    private String retryResult;

    /**
     * 重试状态 1-成功；2-失败
     */
    private Integer retryStatus;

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
