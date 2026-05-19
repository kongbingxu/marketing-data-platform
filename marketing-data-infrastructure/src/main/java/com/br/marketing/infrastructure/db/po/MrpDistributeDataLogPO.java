package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 数据分布式去重表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-07-09
 */
@TableName("b_mrp_distribute_data_log")
@Data
public class MrpDistributeDataLogPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 分发流向
     */
    private Integer distributeDirection;

    /**
     * 分发日期
     */
    private String distributeDate;

    /**
     * 分发成功日期
     */
    private String successDate;

    /**
     * 推送状态，1-待推送，2-成功
     */
    private Integer pushStatus;

    /**
     * 手机号
     */
    private String cell;

    /**
     * 案件编号
     */
    private String custNum;

    /**
     * 扩展字段
     */
    private String extend;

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
