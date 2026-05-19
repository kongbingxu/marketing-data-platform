package com.br.marketing.domain.pushexport.model.entity.external.didi.output;

import lombok.Data;

@Data
public class DiDiJMassResponseTO {
    private String errorCode;
    private String errorMessage;
    private String data;
}
