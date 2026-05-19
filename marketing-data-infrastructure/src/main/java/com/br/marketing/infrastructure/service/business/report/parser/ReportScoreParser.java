package com.br.marketing.infrastructure.service.business.report.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ReportScoreParser
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
@Slf4j
public class ReportScoreParser extends AbstractReportRuleParser {

    @Resource
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

    @Resource
    private MarketingCommonConfig marketingCommonConfig;

    @Override
    public Map<String, Object> parse(JSONObject scoreJo, Map<String, Object> contextMap) throws Exception {
        Map<String, Object> paramMap = new HashMap<>();
        if(scoreJo == null){
            return paramMap;
        }

        String batchNumber = scoreJo.getString("batchNumber");
        JSONArray fieldJa = scoreJo.getJSONArray("field");
        JSONArray multiHeadFieldJa = scoreJo.getJSONArray("multiHeadField");
        List<String> multiHeadFieldList = JSONObject.parseArray(multiHeadFieldJa.toJSONString(), String.class);

        List<Map<String, Object>> stepList = new ArrayList<>();
        for (Object jo : fieldJa) {
            if(StringUtils.isEmpty(jo)){
                throw new ParamsCheckException("scoreField格式不正确");
            }
            String scoreField = String.valueOf(jo);
            // step
            String queryMaxStepSql = "select max("+scoreField+") as maxStep from b_score_"+batchNumber;
            List<Map<String, Object>> maxStepList = mrpCommonDynamicDbService.queryBySqlContentMktBi(queryMaxStepSql);
            BigDecimal maxStep = BigDecimal.ZERO;
            if (!CollectionUtils.isEmpty(maxStepList) && maxStepList.get(0) != null) {
                Object maxStepObject = maxStepList.get(0).get("maxStep");
                if (maxStepObject != null) {
                    maxStep = new BigDecimal(String.valueOf(maxStepObject));
                }
            }
            Map<String, Integer> rangeConfig = marketingCommonConfig.getScoreReportRangeConfig();
            int step = maxStep.compareTo(new BigDecimal(rangeConfig.get("scoreNum"))) > 0 ? rangeConfig.get("numRightStep")
                    : rangeConfig.get("numLeftStep");
            Map<String, Object> stepMap = new HashMap<>();

            // reportHolder_score_scoreIntervalTable
            BigDecimal maxStepRound = maxStep.setScale(0, RoundingMode.CEILING);
            Integer maxStepInt = maxStepRound.intValue();
            String scoreIntervalTable = createScoreIntervalTable(maxStepInt, step);

            stepMap.put("field", scoreField);
            stepMap.put("step", step);
            stepMap.put("scoreIntervalTable", scoreIntervalTable);
            stepList.add(stepMap);
        }

        List<Map<String, Object>> multiHeadWhereConditionList = new ArrayList<>();
        for (Object jo : multiHeadFieldJa) {
            if(StringUtils.isEmpty(jo)){
                throw new ParamsCheckException("multiHeadFieldJa格式不正确");
            }
            String multiHead = String.valueOf(jo);
            Map<String, Object> multiHeadWhereConditionMap = new HashMap<>();
            multiHeadWhereConditionMap.put(ReportHolderConstants.SCORE_MULTI_HEAD_WHERE_CONDITION, "and score."+multiHead+" is not null " +
                    "and score."+multiHead+" != 0");
            multiHeadWhereConditionMap.put(ReportHolderConstants.SCORE_MULTI_HEAD_VALUE, multiHead);
            multiHeadWhereConditionList.add(multiHeadWhereConditionMap);
        }

        paramMap.put(ReportHolderConstants.SCORE_BATCH_NUMBER, batchNumber);
        paramMap.put(ReportHolderConstants.SCORE_STEP_LIST, stepList);
        paramMap.put(ReportHolderConstants.SCORE_MULTI_HEAD_FIELD_LIST, multiHeadFieldList);
        paramMap.put(ReportHolderConstants.SCORE_MULTI_HEAD_WHERE_CONDITION_LIST, multiHeadWhereConditionList);
        return paramMap;
    }

    public String createScoreIntervalTable(Integer maxStep, Integer step){
        List<String> bufList;
        switch (step){
            case 5:
                bufList = marketingCommonConfig.getBiReportStepConfig().get("fiveStepLength");
                break;
            case 50:
                bufList = marketingCommonConfig.getBiReportStepConfig().get("fiftyStepLength");
                break;
            default:
                bufList = new ArrayList<>();
        }
        String scoreIntervalTable = bufList.stream().map((String data)-> "select '"+data+"' as scoreInterval")
                .collect(Collectors.joining(" union all "));
        return scoreIntervalTable;
    }

    public static void main(String[] args) {
        ReportScoreParser reportScoreParser = new ReportScoreParser();
        String scoreIntervalTable = reportScoreParser.createScoreIntervalTable(1001, 50);
        log.warn(scoreIntervalTable);
    }

}

