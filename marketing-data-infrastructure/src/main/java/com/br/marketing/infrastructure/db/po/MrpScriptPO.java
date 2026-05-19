package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * avaitor脚本表
 * </p>
 *
 * @author DEFAULT
 * @since 2024-10-16
 */
@TableName("b_mrp_script")
@Data
public class MrpScriptPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 脚本id
     */
    private String scriptId;

    /**
     * 脚本类型
     */
    private String scriptType;

    /**
     * 脚本名称
     */
    private String scriptName;

    /**
     * 脚本内容
     */
    private String scriptContent;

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
