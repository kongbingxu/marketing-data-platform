package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.FilterConfig;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class FilterExpressionFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【FilterExpressionFlow】";

    private String condition;

    @Override
    @Tracing
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            FilterConfig filterConfig = JSONObject.parseObject(condition, FilterConfig.class);
            List<String> contextItems = filterConfig.getContextItems();

            List sourceList = (List) ContextFactory.supply(contextItems.get(0), roam);
            List filteredList = new ArrayList();
            Iterator iterator = sourceList.iterator();
            while (iterator.hasNext()){
                Object sourceData = iterator.next();
                Map sourceMap;
                if(!(sourceData instanceof Map)) {
                    sourceMap = BeanMap.create(sourceData);
                }else {
                    sourceMap = (Map) sourceData;
                }
                Boolean execute = (Boolean) AviatorEvaluator.execute(filterConfig.getExpression(), sourceMap);
                if (execute) {
                    filteredList.add(sourceData);
                }
            }
            String resultName = filterConfig.getResultName();
            roam.put(resultName, filteredList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
