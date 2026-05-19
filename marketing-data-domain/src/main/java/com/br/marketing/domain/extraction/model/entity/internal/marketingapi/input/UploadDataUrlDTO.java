package com.br.marketing.domain.extraction.model.entity.internal.marketingapi.input;

import com.br.marketing.domain.pushexport.model.entity.internal.marketingapi.input.UploadDataDTO;
import lombok.Data;

@Data
public class UploadDataUrlDTO {
    private UploadDataDTO uploadDataDTO;
    private String url;

}
