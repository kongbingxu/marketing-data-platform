package com.br.marketing.domain.extraction.component.transfer;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.thread.ThreadFactory;
import com.br.marketing.domain.extraction.model.entity.config.TransferConfig;
import com.br.marketing.domain.extraction.model.entity.context.FilterContext;
import com.br.marketing.domain.extraction.model.entity.context.TransferContext;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;

public abstract class AbstractCommonTransfer<S, T> implements TransferService {

    @Override
    public Result<List<S>> transfer(TransferConfig transferConfig, TransferContext transferContext) throws Exception{
        Result<List<S>> sourceResult = getSourceDataList(transferConfig, transferContext);
        if(sourceResult == null || !sourceResult.isSuccess() || sourceResult.getData()==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        List<S> sourceDataList = sourceResult.getData();
        if(sourceDataList == null || sourceDataList.size()<1){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // thread
        ExecutorService executor = ThreadFactory.createThreadPool(transferConfig.getThreadConfig());
        List<CompletableFuture<T>> futureList = sourceDataList.stream().map((sourceData) -> CompletableFuture.supplyAsync(() -> {
            try {
                Result<T> transferResult = transfer(sourceData, transferConfig, transferContext);
                if (transferResult == null || !transferResult.isSuccess() || transferResult.getData() == null) {
                    return null;
                }
                return transferResult.getData();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }, executor)).collect(Collectors.toList());

        CompletableFuture<Void> allFutures = CompletableFuture.allOf(futureList.toArray(new CompletableFuture[futureList.size()]));
        CompletableFuture<List<T>> listFuture=allFutures.thenApply(v-> futureList.stream().map(a-> {
            try {
                return a.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }).collect(Collectors.toList()));
        List<T> transferDataList = listFuture.get();
        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(transferDataList);
    }

    public abstract Result<List<S>> getSourceDataList(TransferConfig transferConfig, TransferContext transferContext) throws Exception;

    public abstract Result<T> transfer(S sourceData, TransferConfig transferConfig, TransferContext transferContext) throws Exception;
}
