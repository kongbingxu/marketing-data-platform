package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.domainservice.DeduplicateDomainService;
import com.br.marketing.domain.extraction.model.entity.config.DeduplicateConfig;
import com.br.marketing.domain.extraction.model.entity.context.DeduplicateContext;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

@Data
@Slf4j
public class DeduplicateFlow extends BaseLeafRoamFlow {

    @Resource
    @IceIgnore
    private DeduplicateDomainService deduplicateDomainService;

    private String condition;

    private static final String TITLE = "DeduplicateFlow";

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            DeduplicateConfig deduplicateConfig = JSONObject.parseObject(condition, DeduplicateConfig.class);
            List<String> contextItems = deduplicateConfig.getContextItems();

            DeduplicateContext deduplicateContext = ContextFactory.supply(DeduplicateContext.class, contextItems, roam);

            Result result = deduplicateDomainService.deduplicate(deduplicateConfig, deduplicateContext);
            if (result == null || !result.isSuccess() || result.getData() == null) {
                return false;
            }

            List dataList = (List) result.getData();
            String resultName = deduplicateConfig.getResultName();
            roam.put(resultName, dataList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
