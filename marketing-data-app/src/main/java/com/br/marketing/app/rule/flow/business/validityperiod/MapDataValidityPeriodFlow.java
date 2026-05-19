package com.br.marketing.app.rule.flow.business.validityperiod;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.enums.JudgeMethodEnum;
import com.br.marketing.common.enums.RequestTypeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.MapDataValidityPeriodConfig;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
public class MapDataValidityPeriodFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【MapDataValidityPeriodFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private SyncDataValidityPeriodService syncDataValidityPeriodService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            MapDataValidityPeriodConfig config = conditionFactory.applyAndValidate(condition, MapDataValidityPeriodConfig.class);

            // enhanceParams

            // supply all from roam
            CommonContext context = ContextFactory.supplyAll(CommonContext.class, roam);

            // judgeMethod 有效期判断方式  1-custNum, 2-cell
            String judgeMethod = StringUtils.defaultString(config.getJudgeMethod(), "");
            String apiCode = StringUtils.defaultString(config.getApiCode(), "");
            String userType = StringUtils.defaultString(config.getUserType(), "");
            String requestDate = StringUtils.defaultString(config.getRequestDate(), "");
            String requestType = StringUtils.defaultString(config.getRequestType(), "");
            String validRecentMapName = StringUtils.defaultString(config.getValidRecentMapName(), "");

            if (StringUtils.isEmpty(requestType)) {
                requestType = String.valueOf(RequestTypeEnum.ZERO.getValue());
                requestDate = LocalDate.now().toString();
            } else if (requestType.equals(String.valueOf(RequestTypeEnum.ONE.getValue()))) {
                requestDate = LocalDate.now().minusDays(1).toString();
            }

            List<Map<String, Object>> mapList = (List<Map<String, Object>>) context.get(RomaContextConstants.EXTRA_DATA_LIST);

            Map<String, SyncUserValidityPeriodsBO> keyToSyncUserMap = null;
            List<Map<String, Object>> extraDataList = null;
            if (String.valueOf(JudgeMethodEnum.CUSTNUM.getValue()).equals(judgeMethod)) {
                Set<String> custNumSet = mapList.stream().map(map -> map.get("custNum").toString()).collect(Collectors.toSet());

                if (!StringUtils.isEmpty(userType)) {
                    keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNumAndUserType(custNumSet, userType, apiCode, requestDate);
                } else {
                    keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNum(custNumSet, apiCode, requestDate);
                }
            }

            if (String.valueOf(JudgeMethodEnum.CELL.getValue()).equals(judgeMethod)) {
                Set<String> cellSet = mapList.stream().map(map -> map.get("cellSet").toString()).collect(Collectors.toSet());

                keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCellAndUserType(cellSet, userType, apiCode, requestDate);
            }

            if (CollectionUtils.isEmpty(keyToSyncUserMap)) {
                log.warn(TITLE + "未获取到上传数据或未配置有效期, apiCode: {}, requestDate: {}", apiCode, requestDate);
                return false;
            }

            Map<String, SyncUserValidityPeriodsBO> finalCustNumToSyncUserBoMap = keyToSyncUserMap;
            if (String.valueOf(JudgeMethodEnum.CUSTNUM.getValue()).equals(judgeMethod)) {
                extraDataList = mapList.stream()
                        .filter(map -> {
                            Object custNum = map.get("custNum");
                            return custNum != null && finalCustNumToSyncUserBoMap.containsKey(custNum.toString());
                        })
                        .collect(Collectors.toList());
            } else if (String.valueOf(JudgeMethodEnum.CELL.getValue()).equals(judgeMethod)) {
                extraDataList = mapList.stream()
                        .filter(map -> {
                            Object custNum = map.get("cell");
                            return custNum != null && finalCustNumToSyncUserBoMap.containsKey(custNum.toString());
                        })
                        .collect(Collectors.toList());
            }

            if (StringUtils.isNotBlank(validRecentMapName)) {
                Map<String, DataValidSimpleUserEntity> resMap = syncDataValidityPeriodService.transferSimpleValidUser(keyToSyncUserMap);
                roam.put(validRecentMapName, resMap);
            }

            String resultName = config.getResultName();
            roam.put(resultName, extraDataList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
