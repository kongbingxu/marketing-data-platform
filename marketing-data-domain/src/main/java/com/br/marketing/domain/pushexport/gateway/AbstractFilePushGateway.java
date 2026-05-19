package com.br.marketing.domain.pushexport.gateway;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.pushexport.factory.PushDataMappingFactory;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.PushDataCollection;
import com.br.marketing.domain.pushexport.model.entity.push.PushInData;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * AbstractFilePushGateway
 */
@Slf4j
public abstract class AbstractFilePushGateway<S, T> implements PushGateway{

    private static final String TITLE = "【AbstractFilePushGateway】";

    @Override
    public Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        Result pushResult = push(pushDataCollection.getPushInDataList(), pushExportConfig, pushContext);
        return pushResult;
    }

    public Result push(List pushInDataList, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception{
        Result result = new Result().failure();
        try {
            beforeCall(pushInDataList);

            Result mappingResult = mappingPush(pushInDataList, pushExportConfig.getPushMappingRule());
            if(mappingResult== null || !mappingResult.isSuccess()){
                return result;
            }
            List pushOutDataList = (List) mappingResult.getData();

            Result pushResult = push(pushOutDataList, pushContext);
            if(pushResult== null || !pushResult.isSuccess()){
                return result;
            }

            afterCall(pushInDataList, pushOutDataList, pushResult);

            return pushResult;
        } catch (Exception e) {
            log.error(TITLE+"数据写入文件错误！", e);
            return result;
        }
    }

    public abstract Result<List<T>> mappingPush(List<S> pushInDataList, PushMappingRule pushMappingRule) throws Exception;

    public abstract Result push(List<T> pushOutDataList, PushContext pushContext) throws Exception;

    public abstract Result beforeCall(List<S> pushInDataList) throws Exception;

    public abstract Result afterCall(List<S> pushInDataList, List<T> pushOutDataList, Result pushResult);
}