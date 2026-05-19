package com.br.marketing.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一管理线程池名称枚举类
 */
@Getter
@AllArgsConstructor
public enum ThreadPoolNameEnum {

    // marketing-data-nexus
//    MRP_EXTRA_DATA_TO_FILE(1, "mrpExtraDataToFile", "MRP文件提取"),

    // marketing-data-scheduler-engine
    MRP_EXTRA_DATA_TO_FILE(1, "mrpExtraDataToFile", "MRP文件提取"),
    ;

    private Integer order;
    private String name;
    private String desc;
}
