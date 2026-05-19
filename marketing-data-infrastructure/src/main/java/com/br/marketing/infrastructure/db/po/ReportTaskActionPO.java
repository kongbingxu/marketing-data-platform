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
 * 报表任务执行记录表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-08-27
 */
@TableName("b_report_task_action")
@Data
public class ReportTaskActionPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 报表任务id
     */
    private Long reportTaskId;

    /**
     * 任务状态 0-待执行；1-执行中；2-执行结束；
     */
    private Integer actionStatus;

    /**
     * 执行时间
     */
    private String actionDate;

    /**
     * 0-正常,1-逻辑删除
     */
    private Integer deleteFlag;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

}
