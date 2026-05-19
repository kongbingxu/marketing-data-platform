package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.input;

import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.BlackDetailDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ReqBlackPhoneDTO;
import lombok.Data;

import java.util.List;

@Data
public class ReqBlackPhoneParentDTO {
    private ReqBlackPhoneDTO dto;
    private String extendInfo;
    private List<BlackDetailDTO> blackDetailDTOList;
    private Long transferInfoId;
}
