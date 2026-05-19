package com.br.marketing.domain.marketingsyncuser.model.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @ClassName MarketingSyncInfoEntity
 * @Description 客户上传数据信息表
 * @Author kongbx
 * @Date 2024/5/15 16:31
 */
@Data
public class MarketingSyncInfoEntity {

    private Long id;

    /**
     * 商户编号
     */
    private String apiCode;

    /**
     * 客户批次号
     */
    private String cusBatch;

    /**
     * 请求批次号
     */
    private String requestBatch;

    private Byte last;

    private Long total;

    /**
     * 状态 1-进行中；2-全部成功；3-全部失败；4-部分成功
     */
    private Integer status;

    /**
     * 数据
     */
    private String jsonData;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 错误id
     */
    private Long errorId;

    /**
     * 数据实际条数
     */
    private Integer actualNum;

    /**
     * 1未同步；2已同步
     */
    private Integer isUpload;

}
