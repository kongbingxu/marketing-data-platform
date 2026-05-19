package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 文件提取任务表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-09-03
 */
@TableName("b_extra_file_task")
@Data
public class ExtraFileTaskPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 文件类型
     */
    private Integer fileType;

    /**
     * 文件名称格式
     */
    private String fileNameFormat;

    /**
     * 文件路径格式
     */
    private String filePathFormat;

    /**
     * 任务规则
     */
    private String taskRule;

    /**
     * 提取时间
     */
    private String extraTime;

    /**
     * 0-正常,1-删除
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
