package com.br.marketing.app.rule.flow.dynamic;

import com.alibaba.fastjson.JSON;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.CommonDynamicInsertMktBiConfig;
import com.br.marketing.domain.extraction.model.entity.context.CommonDynamicInsertContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Data
@Slf4j
public class CommonDynamicInsertMktBiFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CommonDynamicInsertMktBiFlow】";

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
            CommonDynamicInsertMktBiConfig config = conditionFactory.applyAndValidate(condition, CommonDynamicInsertMktBiConfig.class);

            // assemble
            List<String> contextItems = config.getContextItems();
            CommonDynamicInsertContext commonDynamicInsertContext = ContextFactory.supply(CommonDynamicInsertContext.class, contextItems, roam);
            String tableName = config.getTableName();
            List<Map<String, String>> fieldList = config.getFieldList();
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) commonDynamicInsertContext.get(contextItems.get(0));

            String assembleContent = assemble(tableName, fieldList, dataList);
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

    private String assemble(String tableName, List<Map<String, String>> fieldList, List<Map<String, Object>> dataList) throws Exception {
        StringBuffer buf = new StringBuffer();

        if(CollectionUtils.isEmpty(dataList)){
            log.warn(TITLE + "动态数据dataList为空");
            return buf.toString();
        }

        // columnList
        List<String> columnList = new ArrayList<>();
        Map<String, String> columnToKeyMap = new HashMap<>();
        for (Map<String, String> fieldMap : fieldList) {
            for (Map.Entry<String, String> entry : fieldMap.entrySet()) {
                columnList.add(entry.getKey());
                columnToKeyMap.put(entry.getKey(), entry.getValue());
            }
        }
        String columnListStr = columnList.stream().map(String::valueOf).collect(Collectors.joining(","));

        buf.append("INSERT INTO ").append(tableName)
                .append("(").append(columnListStr).append(")")
                .append("VALUES");
        for(Map<String, Object> dataMap : dataList){
            buf.append("(");
            List<String> valueList = new ArrayList();
            for (String column : columnList) {
                String dataKey = columnToKeyMap.get(column);
                Object o = dataMap.get(dataKey);
                if(o ==null ){
                    String msg = "字段"+dataKey+"为空";
                    log.warn(TITLE+msg);
                    throw new Exception(msg);
                }
                String value = String.valueOf(dataMap.get(dataKey));
                if(o instanceof String || o instanceof Date){
                    value = "'"+value+"'";
                }
                valueList.add(value);
            }
            String valueListStr = valueList.stream().map(String::valueOf).collect(Collectors.joining(","));
            buf.append(valueListStr);
            buf.append("),");
        }
        String res = buf.toString();
        res = res.substring(0, res.length()-1);
        return res;
    }
}
