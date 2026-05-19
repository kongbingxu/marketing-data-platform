package com.br.marketing.domain.extraction.component.transfer;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.TransferConfig;
import com.br.marketing.domain.extraction.model.entity.context.TransferContext;

public interface TransferService {

    Result transfer(TransferConfig transferConfig, TransferContext transferContext) throws Exception;

}
