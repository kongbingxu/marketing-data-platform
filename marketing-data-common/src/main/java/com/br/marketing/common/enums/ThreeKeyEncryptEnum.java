package com.br.marketing.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 3K加密类型枚举
 */
@Getter
@AllArgsConstructor
public enum ThreeKeyEncryptEnum {
    LOG(0, "log"),
    MD5(1, "md5"),
    SHA256(2, "sha");


    private Integer code;

    private String value;


}
