package com.br.marketing.domain.marketingtransferuser.repository;

import com.br.marketing.domain.marketingtransferuser.model.entity.CodeAndRidOfTransferEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferQueryEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;

import java.util.List;

public interface ITransferUserRepository {

    List<MarketingTransferUserEntity> getTransferUsersByInfoId(Long id, String reqId,String apiCode);

    /**
     * 根据id获取原始转化数据的apiCode和requestId
     * @param id
     * @return
     */
    CodeAndRidOfTransferEntity getTransferInfoById(Long id);

    List<MarketingTransferUserEntity> queryTransferUserList(MarketingTransferQueryEntity marketingTransferQueryEntity);

    /**
     * 查询转化前置条件是否满足
     */
    Boolean getTransferInfoPredicate(String sql);

}
