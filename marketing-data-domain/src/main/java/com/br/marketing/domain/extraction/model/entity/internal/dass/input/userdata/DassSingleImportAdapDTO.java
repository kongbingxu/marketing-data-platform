package com.br.marketing.domain.extraction.model.entity.internal.dass.input.userdata;

import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportDataDTO;
import lombok.Data;

@Data
public class DassSingleImportAdapDTO {

    private DassSingleImportDataDTO dassSingleImportDataDTO;
    private Long transferInfoId;
    private String extendInfo;

}
