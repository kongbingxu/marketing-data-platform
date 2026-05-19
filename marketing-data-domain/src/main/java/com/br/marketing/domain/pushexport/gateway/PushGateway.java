package com.br.marketing.domain.pushexport.gateway;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.*;

public interface PushGateway {

    Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception;
}