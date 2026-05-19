package com.br.marketing.app.rule.flow.msg;

import com.br.marketing.app.factory.ConditionFactory;
import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.AlertDingDingMsgConfig;
import com.br.marketing.infrastructure.dingding.service.DingDingAlertService;
import com.br.marketing.infrastructure.dingding.service.DingDingContentFactory;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class AlertDingDingMsgFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【AlertDingDingMsgFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private DingDingAlertService dingDingAlertService;

    @Resource
    @IceIgnore
    private DingDingContentFactory dingDingContentFactory;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            AlertDingDingMsgConfig config = conditionFactory.applyAndValidate(condition, AlertDingDingMsgConfig.class);

            // enhanceParams
            if (!enhanceParams(config)) {
                throw new ParamsCheckException("参数不正确");
            }

            Map<String, String> msgParamMap = config.getMsgParamMap();
            List<String> contextItems = new ArrayList<>(msgParamMap.values());
            Map<String, Object> valueMap = new HashMap<>();
            for (String item : contextItems) {
                if (roam.get(item) != null) {
                    valueMap.put(item, roam.get(item));
                }
            }

            String msg = dingDingContentFactory.assembleByTemplate(config.getTitle(), config.getMsgTemplate(), msgParamMap, valueMap);
            dingDingAlertService.sendAlert(config.getTitle(), msg);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return true;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(AlertDingDingMsgConfig config) throws ParamsCheckException {
        String title = config.getTitle();
        if (StringUtils.isEmpty(title)) {
            config.setTitle("MRP-消息");
        }

        String msgTemplate = config.getMsgTemplate();
        String msgTemplateName = config.getMsgTemplateName();
        if (!StringUtils.isEmpty(msgTemplateName)) {
            msgTemplate = dingDingContentFactory.findTemplateByName(msgTemplateName);
        }
        if (StringUtils.isEmpty(msgTemplate)) {
            throw new ParamsCheckException("消息模板不存在");
        }
        config.setMsgTemplate(msgTemplate);
        return true;
    }
}
