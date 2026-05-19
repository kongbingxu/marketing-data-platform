package com.br.marketing.domain.marketingsyncuser.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public enum CellTypeEnum {
    INIT(0,"原值"),MD5(1,"Md5"),SHA(2,"Sha");
    private Integer value;
    private String desc;
}
