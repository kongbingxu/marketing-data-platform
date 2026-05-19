package com.br.marketing.domain.validdate.model.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DataValidEntity {

    private Long id;

    /**
     * apiCode
     */
    private String apiCode;

    /**
     * 上传日期
     */
    private String appletDate;

    /**
     * 场景
     */
    private String userType;

    /**
     * 生效开始日期
     */
    private String validStartDate;

    /**
     * 生效结束日期
     */
    private String validEndDate;

    /**
     * T+N 有效期方式配置
     */
    private String validDays;

    /**
     * 1-有效期范围配置；2-有效期T+N配置；3-有效期T+N配置与场景（userType）
     */
    private Integer validType;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;
}
