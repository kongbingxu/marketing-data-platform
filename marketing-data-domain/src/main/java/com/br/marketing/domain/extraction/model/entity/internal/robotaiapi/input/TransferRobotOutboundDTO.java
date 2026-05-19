/**
  * Copyright 2021 bejson.com 
  */
package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.input;

import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.TransferJsonDataDTO;
import lombok.Data;

/**
 * Auto-generated: 2021-08-04 10:58:58
 */
@Data
public class TransferRobotOutboundDTO {
    private Long transferInfoId;
    private String apiCode;
    private TransferJsonDataDTO jsonData;
}