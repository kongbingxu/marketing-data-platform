package com.br.marketing.app.rule.flow.business.transferuser;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.app.service.transferDataDeal.MergeFieldService;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.CollectUploadAndTransferFieldConfig;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class CollectUploadAndTransferFieldFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CollectUploadAndTransferFieldFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    MergeFieldService mergeFieldService;


    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            CollectUploadAndTransferFieldConfig config = conditionFactory.applyAndValidate(condition, CollectUploadAndTransferFieldConfig.class);

            enhanceParams(config);

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);
            String transferListName = config.getTransferListName();
            String syncListName = config.getSyncListName();

            List<MarketingTransferUserEntity> transferList = (List<MarketingTransferUserEntity>) context.get(transferListName);
            List<MarketingSyncUserEntity> syncUserList =  (List<MarketingSyncUserEntity>) context.get(syncListName);
            String finalMergeData = config.getFinalMergeData();

            Map<Long, DataValidSimpleUserEntity> resMap = mergeFieldService.transferSimpleValidUser(transferList, syncUserList);
            roam.put(finalMergeData, resMap);

        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(CollectUploadAndTransferFieldConfig config) {
        List<String> contextItems = config.getContextItems();
        if (CollectionUtils.isEmpty(contextItems)) {
            config.setContextItems(new ArrayList<>());
        }
        return true;
    }
}