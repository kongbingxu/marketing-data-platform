package com.br.marketing.app.service.transferDataDeal;

import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;

import java.util.List;
import java.util.Map;


/**
 * Merge Field interface
 * @Date 2024/12/5 21:31
 */
public interface MergeFieldService {

    Map<Long, DataValidSimpleUserEntity> transferSimpleValidUser(List<MarketingTransferUserEntity> transferList,
                                                                   List<MarketingSyncUserEntity> syncUserList);
}
