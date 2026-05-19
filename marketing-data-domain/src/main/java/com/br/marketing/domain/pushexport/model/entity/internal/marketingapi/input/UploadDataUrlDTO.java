package com.br.marketing.domain.pushexport.model.entity.internal.marketingapi.input;

import lombok.Data;

@Data
public class UploadDataUrlDTO {
    private UploadDataDTO uploadDataDTO;
    private String url;

}
