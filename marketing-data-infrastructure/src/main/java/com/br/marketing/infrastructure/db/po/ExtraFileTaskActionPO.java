package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 文件提取任务执行记录表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-09-03
 */
@TableName("b_extra_file_task_action")
@Data
public class ExtraFileTaskActionPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 任务id
     */
    private Long taskId;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 文件类型
     */
    private Integer fileType;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 执行日期 格式： yyyy-MM-dd
     */
    private String actionDate;

    /**
     * 任务状态 1-正常,2-文件生成成功，3-文件传输至内部sftp，4-文件传输给客户
     */
    private Integer actionStatus;

    /**
     * 任务上传量级
     */
    private Integer taskQuantity;

    /**
     * 0-正常,1-删除
     */
    private Integer deleteFlag;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

}
