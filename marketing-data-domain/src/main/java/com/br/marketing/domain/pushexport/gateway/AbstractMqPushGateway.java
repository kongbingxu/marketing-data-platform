package com.br.marketing.domain.pushexport.gateway;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.PushDataCollection;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public abstract class AbstractMqPushGateway<S, T> implements PushGateway{

    @Override
    public Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        List<S> pushInDataList = pushDataCollection.getPushInDataList();
        Result pushResult = push(pushInDataList, pushExportConfig, pushContext);
        return pushResult;
    }

    public abstract Result<T> push(List<S> pushInDataList, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception;
}