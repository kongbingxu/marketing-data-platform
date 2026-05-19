package com.br.marketing.domain.marketingsyncuser.repository;

import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncInfoEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;

import java.util.List;


/**
 * @ClassName IMarketingSyncRepository
 * @Description TODO
 * @Author kongbx
 * @Date 2024/5/15 16:28
 */
public interface IMarketingSyncRepository {

    List<MarketingSyncInfoEntity> getMarketingSync(Long id);

    List<MarketingSyncUserEntity> getMarketingSyncsByRequest(String apiCode, String requestBatch,Integer pageNo, Integer pageSize);


    List<MarketingSyncUserEntity> getMarketingSyncsByIds(String apiCode, List<Long> ids);
}
