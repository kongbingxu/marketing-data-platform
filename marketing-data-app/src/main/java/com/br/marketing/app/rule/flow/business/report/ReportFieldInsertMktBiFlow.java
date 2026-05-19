package com.br.marketing.app.rule.flow.business.report;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.ReportFieldInsertMktBiConfig;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class ReportFieldInsertMktBiFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【ReportFieldInsertMktBiFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService commonDynamicDbService;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            ReportFieldInsertMktBiConfig config = conditionFactory.applyAndValidate(condition, ReportFieldInsertMktBiConfig.class);

            // assemble
            List<String> contextItems = config.getContextItems();
            CommonContext commonContext = ContextFactory.supply(CommonContext.class, contextItems, roam);
            String reportIdExp = config.getReportId();
            String fieldYExp = config.getFieldY();
            List<Map<String, String>> fieldList = config.getFieldList();

            Map<String, Object> context = commonContext.getContext();
            String reportId = (String) AviatorEvaluator.execute(reportIdExp, context);
            if(StringUtils.isEmpty(reportId)){
                reportId = "";
            }
            String fieldY = (String) AviatorEvaluator.execute(fieldYExp, context);
            if(StringUtils.isEmpty(fieldY)){
                fieldY = "";
            }

            String assembleContent = assemble(reportId, fieldY, fieldList, context);
            log.warn(TITLE + "assembleContent: {}" + assembleContent);
            if(StringUtils.isEmpty(assembleContent)){
                log.warn(TITLE + "动态组装内容为空");
                return false;
            }

            // execute sql
            commonDynamicDbService.insertBySqlContentMktBi(assembleContent);
        } catch (Exception e) {
            log.error(TITLE + String.format("error;【roam】:%s", JSON.toJSONString(roam)), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private String assemble(String reportId, String fieldY, List<Map<String, String>> fieldList, Map<String, Object> context) throws Exception {
        StringBuffer buf = new StringBuffer();
        buf.append("INSERT INTO dws_report_statistic_field (report_id, field_y, item_name, item_value, create_time)")
                .append("VALUES");

        // columnList
        List<String> itemList = new ArrayList<>();
        Map<String, String> itemToExpressionMap = new HashMap<>();
        for (Map<String, String> fieldMap : fieldList) {
            for (Map.Entry<String, String> entry : fieldMap.entrySet()) {
                itemList.add(entry.getKey());
                itemToExpressionMap.put(entry.getKey(), entry.getValue());
            }
        }

        for(String item : itemList){
            buf.append("(");
            buf.append("'").append(reportId).append("',");
            buf.append("'").append(fieldY).append("',");
            buf.append("'").append(item).append("',");
            String itemValueExpression = itemToExpressionMap.get(item);
            String itemValue = (String) AviatorEvaluator.execute(itemValueExpression, context);
            if(StringUtils.isEmpty(itemValue)){
                itemValue = "";
            }
            buf.append("'").append(itemValue).append("',");
            String createTime = DateUtil.format(LocalDateTime.now(), "yyyy-MM-dd HH:mm:ss");
            buf.append("'").append(createTime).append("'");;
            buf.append("),");
        }
        String res = buf.toString();
        res = res.substring(0, res.length()-1);
        return res;
    }
}
