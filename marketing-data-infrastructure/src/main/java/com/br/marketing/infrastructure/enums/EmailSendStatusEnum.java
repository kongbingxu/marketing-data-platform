package com.br.marketing.infrastructure.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EmailSendStatusEnum {

    PROCESSING(0, "待处理"),
    NO_DATA(1, "数据不存在"),
    NO_ATTACHMENT(2, "附件不存在"),
    PENDING(3, "待发送"),
    SUCCESS(4, "发送成功"),
    FAILED(5, "发送失败");

    private Integer value;
    private String desc;

    public static EmailSendStatusEnum getEnum(Integer value) {
        for (EmailSendStatusEnum e : EmailSendStatusEnum.values()) {
            if (e.value.equals(value)) {
                return e;
            }
        }
        return null;
    }

}
