package com.br.marketing.domain.extraction.model.entity.internal.dass.input;

import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.DassImportDataDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.PhoneSaleExtendHaluo;
import lombok.Data;

import java.util.List;

@Data
public class DassImportAdapHaluoDTO {
    String  interfaceExtendInfo;

    private Integer isJob = 0;
    /**
     * 批量人工推
     */
    List<DassImportDataDTO> list;

    private Long transferInfoId;

    private List<PhoneSaleExtendHaluo> phoneSaleExtendHaluos;

}
