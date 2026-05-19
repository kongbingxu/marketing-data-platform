package com.br.marketing.domain.extraction.model.entity.internal.marketingapi.input;

import com.br.marketing.domain.pushexport.model.entity.internal.marketingapi.input.PushTransferDataDetailDTO;
import lombok.Data;

import java.util.List;

@Data
public class PushTransferDataDTO {

    private List<Long> twoFileIds;

    private String extendInfo;

    private PushTransferDataDetailDTO dto;
}
