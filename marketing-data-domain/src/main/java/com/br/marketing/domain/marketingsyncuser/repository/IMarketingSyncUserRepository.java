package com.br.marketing.domain.marketingsyncuser.repository;

import com.br.marketing.domain.marketingsyncuser.model.dto.UserValidDTO;
import com.br.marketing.domain.marketingsyncuser.model.entity.CodeAndRidOfUploadEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;

import java.util.HashMap;
import java.util.List;

public interface IMarketingSyncUserRepository {
    List<MarketingSyncUserEntity> getMarketingSyncs();

    List<MarketingSyncUserEntity> getMarketingSyncs(UserValidDTO userValidDTO);

    /**
     * 根据id获取原始上传数据的apiCode和requestId
     * @param id
     * @return
     */
    CodeAndRidOfUploadEntity getUploadInfoById(Long id);
}
