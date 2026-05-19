package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 报表统计规则表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-11-20
 */
@TableName("b_report_statistic_rule")
@Data
public class ReportStatisticRulePO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 报表id
     */
    private String reportId;

    /**
     * 报表任务id
     */
    private String reportTaskId;

    /**
     * 报表类型
     */
    private String reportType;

    /**
     * 报表排序
     */
    private String reportOrder;

    /**
     * 报表规则
     */
    private String reportRule;

    /**
     * 报表状态 1-统计成功；2-统计失败
     */
    private String reportStatus;

    /**
     * 统计日期 格式yyyy-MM-dd
     */
    private String reportDate;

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
