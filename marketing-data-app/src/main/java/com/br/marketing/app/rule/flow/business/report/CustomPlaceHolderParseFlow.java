package com.br.marketing.app.rule.flow.business.report;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CustomPlaceHolderParseConfig;
import com.br.marketing.domain.extraction.model.entity.context.CustomPlaceHolderParseContext;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class CustomPlaceHolderParseFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CustomPlaceHolderParseFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            CustomPlaceHolderParseConfig config = conditionFactory.applyAndValidate(condition, CustomPlaceHolderParseConfig.class);
            // enhanceParams
            enhanceParams(config);
            // supply all from roam
            CustomPlaceHolderParseContext context = ContextFactory.supply(CustomPlaceHolderParseContext.class, config.getContextItems(), roam);
            // parseReportRules
            Map<String, Object> paramMap = parse(context.getContext(), config);
            roam.putAll(paramMap);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(CustomPlaceHolderParseConfig config) throws Exception {
        return true;

    }

    private Map<String, Object> parse(Map<String, Object> context, CustomPlaceHolderParseConfig config) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();
        List<Map<String, Object>> customPlaceHolder = config.getCustomPlaceHolder();
        if(CollectionUtils.isEmpty(customPlaceHolder)){
            return paramMap;
        }
        paramMap.put(ReportHolderConstants.CUSTOM_PLACE_HOLDER, customPlaceHolder);
        for (Map<String, Object> customPlaceHolderMap : customPlaceHolder) {
            String holderKey = (String) customPlaceHolderMap.get("holderKey");
            List<String> holderValueExpList = (List<String>) customPlaceHolderMap.get("holderValueList");
            List<String> holderValueList = new ArrayList<>();
            for(String valueExp : holderValueExpList){
                String value = String.valueOf(AviatorEvaluator.execute(valueExp, context));
                holderValueList.add(value);
            }
            customPlaceHolderMap.put("holderValueList", holderValueList);
            if(!CollectionUtils.isEmpty(holderValueList) && holderValueList.size()==1){
                paramMap.put(holderKey, holderValueList.get(0));
            }
        }
        return paramMap;
    }
}
