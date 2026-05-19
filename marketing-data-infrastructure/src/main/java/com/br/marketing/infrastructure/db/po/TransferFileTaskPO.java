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
 * 转化文件任务表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_transfer_file_task")
@Data
public class TransferFileTaskPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 文件类型 1-萨摩耶断点转化数据文件；2-萨摩耶活跃用户文件
     */
    private Integer fileType;

    /**
     * 批次号
     */
    private String batchNumber;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 任务状态 1-正常,2-文件生成成功，3-文件传输至内部sftp，4-文件传输给客户
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 任务上传数据量
     */
    private Integer taskNumber;

    /**
     * 执行日期
     */
    private String startDate;

    /**
     * 分片自增id
     */
    private Long contextId;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 入库日期
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    /**
     * 文件子路径
     */
    private String fileChildDir;
}
