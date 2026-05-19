package com.br.marketing.domain.pushexport.model.entity.external.didi;

import com.br.marketing.domain.pushexport.model.entity.push.PushInData;
import lombok.Data;

import java.util.Date;

@Data
public class DidiData extends PushInData {
    /**
     * 
     */
    private Long id;

    /**
     * 
     */
    private String apiCode;

    /**
     * 本地文件记录id
     */
    private Long localId;

    /**
     * 手机号
     */
    private String cell;

    /**
     * 类型
     */
    private String type;

    /**
     * 状态 1-未推送；2-推送；3-推送失败
     */
    private Integer pushStatus;

    /**
     * 推送日期
     */
    private String pushDate;

    /**
     * 1-准入；0-不准入
     */
    private Integer isMarketing;

    /**
     * 状态 1-正常，2-非正常，3-重复数据
     */
    private Integer status;

    /**
     * 数据描述
     */
    private String dataMessage;

    /**
     * 扩展字段
     */
    private String extend;

    /**
     * 日期
     */
    private Integer createDate;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

}