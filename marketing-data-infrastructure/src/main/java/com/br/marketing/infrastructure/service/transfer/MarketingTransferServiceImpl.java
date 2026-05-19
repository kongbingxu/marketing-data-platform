package com.br.marketing.infrastructure.service.transfer;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.service.MarketingTransferService;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncUserMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingTransferSyncMapper;
import com.br.marketing.infrastructure.service.TableCreateServiceImpl;
import com.br.marketing.infrastructure.service.validity.SyncDataValidityPeriods;
import com.google.common.collect.Sets;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Primary
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class MarketingTransferServiceImpl implements MarketingTransferService {

    @Resource
    MarketingTransferSyncMapper marketingTransferSyncMapper;

    @Resource
    private TableCreateServiceImpl tableCreateService;

    @Override
    public List<MarketingTransferUserEntity> getExcludeData(List<String> custNumList, String apiCode, String excludeExpression,
                                                            MarketingDataValidConfigEntity validConfig) {
        String tcId = tableCreateService.getTcId(apiCode);
        MarketingTransferUserEntity marketingTransferUser = new MarketingTransferUserEntity();
        marketingTransferUser.setTCid(tcId);
        marketingTransferUser.setApiCode(apiCode);

        if (ObjectUtil.isEmpty(custNumList)){
            return List.of();
        }

        // 获取需要被剔除的转化数据
        if (ObjectUtil.isNotEmpty(excludeExpression)) {
            List<MarketingTransferUserEntity> transferExcludeDataList =
                    marketingTransferSyncMapper.getTransferBySyncUserAndTime(marketingTransferUser,
                            validConfig.getValidStartDate(), validConfig.getValidEndDate(), excludeExpression, custNumList);
            return transferExcludeDataList;
        }
        return List.of();
    }
}
