package com.br.marketing.domain.marketingsyncuser.service;

import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 迁移兼容服务
 */
public interface MarketingSyncService {

    /**
     * 根据 custNum 找最新的一条cell (明文cell)
     * @param apiCode:
     * @param custNumSet:
     * return String
     * @author guangxiu.li
     * @date 2025/1/7
     */
    Map<String, String> fetchLatestCellForCustNum(String apiCode, Set<String> custNumSet);

    /**
     * 根据 custNum 找最新的上传数据
     * @param apiCode:
     * @param custNumSet:
     */
    List<MarketingSyncUserEntity> getCellLatestByCustNum(String apiCode, Set<String> custNumSet);

    List<MarketingSyncUserEntity> getCellLatestByCell(String apiCode, Set<String> cellSet,Integer cellType);

}