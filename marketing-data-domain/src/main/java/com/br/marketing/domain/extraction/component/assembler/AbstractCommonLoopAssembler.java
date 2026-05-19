package com.br.marketing.domain.extraction.component.assembler;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.thread.ThreadFactory;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;

/**
 * AbstractCommonLoopAssembler
 * 自定义组装器
 *
 * @param <S>
 * @param <T>
 * @param <I>
 */
public abstract class AbstractCommonLoopAssembler<S, T, I> implements AssembleService {

    @Override
    public Result<List<I>> assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        Result<List<S>> sourceResult = getSourceDataList(assembleContext);
        if (sourceResult == null || !sourceResult.isSuccess() || sourceResult.getData() == null) {
            return new Result().setCode(ResultCode.FAIL.getValue());
        }
        List<S> sourceDataList = sourceResult.getData();

        // thread
        ExecutorService executor = ThreadFactory.createThreadPool(assembleConfig.getAssembleThread());
        List<CompletableFuture<T>> futureList = sourceDataList.stream().map((sourceData) -> CompletableFuture.supplyAsync(() -> {
            try {
                boolean isNeedAssemble = isNeedAssemble(sourceData, assembleConfig, assembleContext);
                if (!isNeedAssemble) {
                    return null;
                }
                T assembleData = assemble(sourceData, assembleContext);
                return assembleData;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }, executor)).collect(Collectors.toList());

        CompletableFuture<Void> allFutures = CompletableFuture.allOf(futureList.toArray(new CompletableFuture[futureList.size()]));
        CompletableFuture<List<T>> listFuture = allFutures.thenApply(v -> futureList.stream().map(future -> {
            try {
                return future.get();
            } catch (Exception e) {
                e.printStackTrace();
                Thread.currentThread().interrupt();
            }
            return null;
        }).filter(data -> data == null ? false : true).collect(Collectors.toList()));
        List<T> assembleDataList = listFuture.get();

        List<I> pushInList = transferToPushDataList(assembleDataList);
        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(pushInList);
    }

    public abstract Result<List<S>> getSourceDataList(AssembleContext assembleContext) throws Exception;

    public abstract boolean isNeedAssemble(S sourceData, AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception;

    public abstract T assemble(S sourceData, AssembleContext assembleContext) throws Exception;

    public abstract String label();

    public abstract List<I> transferToPushDataList(List<T> assembleDataList);
}
