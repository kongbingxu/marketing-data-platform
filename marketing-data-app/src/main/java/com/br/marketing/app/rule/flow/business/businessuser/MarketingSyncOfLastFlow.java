package com.br.marketing.app.rule.flow.business.businessuser;

import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.rule.flow.business.businessuser.contextconfig.MarketingSyncOfLastConfig;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.valobj.CellTypeEnum;
import com.br.marketing.domain.marketingsyncuser.service.MarketingSyncService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.ListUtils;

import javax.annotation.Resource;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 本节点 使用说明
 * 节点作用：根据手机号获取最新的一条上传数据
 * 节点配置：
 * 从roam中获取的输入参数名： input 0-apiCode；1-数据集合
 * 返回到roam中的输出参数名： output 0-输出的上传数据结合
 *
 */
@Data
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class MarketingSyncOfLastFlow extends BaseLeafRoamFlow {

    private String contextCongfig;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    MarketingSyncService marketingSyncService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {

        MarketingSyncOfLastConfig marketingSyncOfLastConfig = conditionFactory.transferConfig(contextCongfig,
                MarketingSyncOfLastConfig.class);
        String apiCode = (String) roam.get(marketingSyncOfLastConfig.getInput().get(0));
        Set<String> cells = (Set<String>) roam.get(marketingSyncOfLastConfig.getInput().get(1));
        List<MarketingSyncUserEntity> cellLatestByCell = marketingSyncService.getCellLatestByCell(apiCode, cells,
                marketingSyncOfLastConfig.getCellType());

        if (CollectionUtils.isEmpty(cellLatestByCell)) {
            return false;
        }
        // 把cellLatestByCell 转换为map 根据cellType 转换为不同的key
        // 取MarketingSyncUserEntity的相应加密字段作为key
        Map<String, MarketingSyncUserEntity> cellLatestByCellMap = new HashMap<>();
        for (MarketingSyncUserEntity marketingSyncUserEntity : cellLatestByCell) {
            if (CellTypeEnum.MD5.getValue().equals(marketingSyncOfLastConfig.getCellType())) {
                cellLatestByCellMap.put(marketingSyncUserEntity.getCellMd5(), marketingSyncUserEntity);
            } else if (CellTypeEnum.SHA.getValue().equals(marketingSyncOfLastConfig.getCellType())) {
                cellLatestByCellMap.put(marketingSyncUserEntity.getCellSha256(), marketingSyncUserEntity);
            } else {
                cellLatestByCellMap.put(marketingSyncUserEntity.getCell(), marketingSyncUserEntity);
            }
        }
        roam.put(marketingSyncOfLastConfig.getOutput().get(0), cellLatestByCellMap);
        return true;
    }

}
