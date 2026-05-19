package com.br.marketing.app.rule.flow.business.validityperiod;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.br.marketing.infrastructure.db.bo.CallRecordBO;
import com.googlecode.aviator.Expression;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
public class CallRecordValidityPeriodFlow extends BaseLeafRoamFlow {

    private static final String TITLE = "CallRecordValidityPeriodFlow";

    private String condition;

    @Resource
    @IceIgnore
    ITransferUserRepository iTransferUserRepository;

    @Resource
    @IceIgnore
    SyncDataValidityPeriodService syncDataValidityPeriodService;

    @IceIgnore
    private Expression compiledExpression;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            Map conditionMap = JSONObject.parseObject(condition, Map.class);
            // judgeMethod 有效期判断方式  1-custNum, 2-cell
            String judgeMethod = StringUtils.defaultString(conditionMap.get("judgeMethod"), "");
            String userType = StringUtils.defaultString(conditionMap.get("userType"), "");
            String apiCode = StringUtils.defaultString(roam.get(ContextItemConstants.API_CODE), "");
            String requestDate = StringUtils.defaultString(conditionMap.get("requestDate"), null);

            List<CallRecordBO> callRecordBoList = (List<CallRecordBO>) roam.get(ContextItemConstants.CALL_RECORD_BO_List);
            Set<String> custNumSet = callRecordBoList.stream().map(CallRecordBO::getCaseNum).collect(Collectors.toSet());

            Map<String, SyncUserValidityPeriodsBO> custNumToSyncUserBoMap = null;
            if("1".equals(judgeMethod) && StringUtils.isEmpty(userType)) {
                custNumToSyncUserBoMap = syncDataValidityPeriodService.getValidityPeriodsByCustNum(custNumSet, apiCode, requestDate);
            }

            if("1".equals(judgeMethod) && StringUtils.isNotEmpty(userType)) {
                custNumToSyncUserBoMap = syncDataValidityPeriodService.getValidityPeriodsByCustNumAndUserType(custNumSet, userType, apiCode, requestDate);
            }

            if (CollectionUtils.isEmpty(custNumToSyncUserBoMap)) {
                log.warn(TITLE + "未获取到上传数据或未配置有效期, apiCode: {}, requestDate: {}", apiCode, requestDate);
                return false;
            }

            Map<String, SyncUserValidityPeriodsBO> finalCustNumToSyncUserBoMap = custNumToSyncUserBoMap;
            List<CallRecordBO> periodList = callRecordBoList.stream().filter((CallRecordBO bo) -> {
                String custNum = bo.getCaseNum();
                if (finalCustNumToSyncUserBoMap.get(custNum) == null) {
                    return false;
                }
                return true;
            }).collect(Collectors.toList());

            if(CollectionUtils.isEmpty(periodList)){
                log.warn(TITLE + "未过滤到有效期内的数据");
                return false;
            }

            String resultName = (String) conditionMap.get("resultName");
            roam.put(resultName, periodList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
