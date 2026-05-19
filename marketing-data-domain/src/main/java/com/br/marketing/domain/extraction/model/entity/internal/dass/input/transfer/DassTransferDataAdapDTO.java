package com.br.marketing.domain.extraction.model.entity.internal.dass.input.transfer;

import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DassTransferDataDTO;
import lombok.Data;

import java.util.List;

@Data
public class DassTransferDataAdapDTO {

    private List<DassTransferDataDTO> dassTransferDataDTOList;

    private List<PhoneSaleExtendInfo> phoneSaleExtendInfoList;

    private Long transferInfoId;


}
