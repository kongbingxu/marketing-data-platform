package com.br.marketing.infrastructure.trace;

import lombok.Data;

@Data
public class TraceItem {

    private String flowId;
    private String flowName;
    private String flowNameCN;
    private String flowResult;
    private String flowResultDetail;
    private String flowExtendInfo;

    @Override
    public String toString() {
        String str =""
                + "> ###### 【"+flowId+"】【"+flowName+"】 \n "
                + "> ###### flowResult："+flowResult+"\n"
                + "> ###### flowExtendInfo:" +flowExtendInfo+"\n"
                ;
        return str;
    }
}
