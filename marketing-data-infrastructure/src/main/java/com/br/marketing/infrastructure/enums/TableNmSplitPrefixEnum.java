package com.br.marketing.infrastructure.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum TableNmSplitPrefixEnum {

    UPLOAD_SYNC("b_marketing_sync"),
    TRANSFER_SYNC("b_marketing_transfer_sync");


    private String tableNm;

    public String getTableNm() {
        return tableNm;
    }

    public void setTableNm(String tableNm) {
        this.tableNm = tableNm;
    }
}
