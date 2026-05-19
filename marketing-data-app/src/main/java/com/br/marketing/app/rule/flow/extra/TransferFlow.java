package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.domainservice.TransferDomainService;
import com.br.marketing.domain.extraction.model.entity.config.TransferConfig;
import com.br.marketing.domain.extraction.model.entity.context.TransferContext;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.List;

@Data
@Slf4j
public class TransferFlow extends BaseLeafRoamFlow {

    @Resource
    @IceIgnore
    private TransferDomainService transferDomainService;

    private String condition;

    private static final String TITLE = "TransferFlow";

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            TransferConfig transferConfig = JSONObject.parseObject(condition, TransferConfig.class);
            List<String> contextItems = transferConfig.getContextItems();

            TransferContext transferContext = ContextFactory.supply(TransferContext.class, contextItems, roam);

            Result result = transferDomainService.transfer(transferConfig, transferContext);
            if (result == null || !result.isSuccess() || result.getData() == null) {
                return false;
            }

            List transferList = (List) result.getData();
            String resultName = transferConfig.getResultName();
            roam.put(resultName, transferList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
