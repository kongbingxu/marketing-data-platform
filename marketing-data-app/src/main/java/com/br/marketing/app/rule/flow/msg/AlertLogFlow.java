package com.br.marketing.app.rule.flow.msg;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.AlertLogConfig;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class AlertLogFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【AlertLogFlow】";

    private String condition;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            AlertLogConfig alertLogConfig = JSONObject.parseObject(condition, AlertLogConfig.class);

            List<String> contextItems = alertLogConfig.getContextItems();
            if (CollectionUtils.isEmpty(contextItems)) {
                return true;
            }
            Map<String, Object> logMap = new HashMap<>();
            for (String item : contextItems) {
                if ("roma".equals(item)) {
                    log.warn(TITLE + item + ": " + JSONObject.toJSONString(roam));
                    return true;
                }
                logMap.put(item, roam.get(item));
            }
            log.warn(TITLE + JSONObject.toJSONString(logMap));
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return true;
        }
        log.warn(TITLE + "结束");
        return true;
    }
}
