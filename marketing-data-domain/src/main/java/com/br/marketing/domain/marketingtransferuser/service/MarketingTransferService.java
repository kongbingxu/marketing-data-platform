package com.br.marketing.domain.marketingtransferuser.service;


import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;

import java.util.List;

public interface MarketingTransferService {

    /**
     * 获取需要剔除的数据
     */
    List<MarketingTransferUserEntity> getExcludeData(List<String> custNumList,
                                                      String apiCode, String excludeExpression,
                                                     MarketingDataValidConfigEntity validConfig);

}
