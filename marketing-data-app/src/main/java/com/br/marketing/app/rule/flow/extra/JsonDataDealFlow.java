package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.DataExtraFileConfig;
import com.br.marketing.domain.extraction.model.entity.config.JsonDataDealConfig;
import com.br.marketing.domain.extraction.model.entity.context.JsonDataDealContext;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.*;

@Data
@Slf4j
public class JsonDataDealFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【JsonDataDealFlow】";

    private String condition;

    private static final ObjectMapper objectMapper = new ObjectMapper();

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
            JsonDataDealConfig config = conditionFactory.applyAndValidate(condition, JsonDataDealConfig.class);

            // supply all from roam
            JsonDataDealContext context = ContextFactory.supplyAll(JsonDataDealContext.class, roam);
            List<Map<String, Object>> mapList = (List<Map<String, Object>>) context.get(RomaContextConstants.EXTRA_DATA_LIST);
            DataExtraFileConfig dataExtraFileConfig = (DataExtraFileConfig) context.get(RomaContextConstants.DATA_EXTRA_FILE_CONFIG);
            List<Map<String, String>> tableHeaderList = dataExtraFileConfig.getTableHeader();

            // mergeResult
            List<Map<String, Object>> mergeResultList = mergeData(tableHeaderList, mapList);
            roam.put(config.getResultName(), mergeResultList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }


    public static List<Map<String, Object>> mergeData(List<Map<String, String>> tableHeaderList, List<Map<String, Object>> mapList) {
        List<Map<String, Object>> mergeResultList = new ArrayList<>();

        for (Map<String, Object> map : mapList) {
            String requestJsonData = map.get("requestJsonData").toString();
            JSONObject jsonObject = JSONObject.parseObject(requestJsonData);
            JSONArray billReportList = jsonObject.getJSONArray("billReportList");

            for (int i = 0; i < billReportList.size(); i++) {
                JSONObject billReport = billReportList.getJSONObject(i);
                Map<String, Object> mergedMap = new HashMap<>();

                for (Map<String, String> header : tableHeaderList) {
                    String key = header.keySet().iterator().next();
                    String value = billReport.getString(key);
                    log.warn("headerKey: " + key + " value: " + value);
                    mergedMap.put(key, value);
                }

                mergeResultList.add(mergedMap);
            }
        }

        return mergeResultList;
    }
}
