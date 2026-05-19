package com.br.marketing.domain.pushexport.model.entity.external.didi.output;

import lombok.Data;

@Data
public class DiDiResponseTO {
    private String errorCode;
    private String errorMessage;
    private ResResult data;

    @Data
    public class ResResult {
        private Boolean result;
    }
}
