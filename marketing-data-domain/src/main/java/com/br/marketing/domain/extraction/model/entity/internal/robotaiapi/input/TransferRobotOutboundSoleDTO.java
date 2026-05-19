/**
  * Copyright 2021 bejson.com 
  */
package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.input;

import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DataDistributeLogBase;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import lombok.Data;

/**
 * 客户转化接口去重DTO
 */
@Data
public class TransferRobotOutboundSoleDTO extends DataDistributeLogBase<ConversionData> {
    private Long transferInfoId;
    private String apiCode;
    private String last;
}