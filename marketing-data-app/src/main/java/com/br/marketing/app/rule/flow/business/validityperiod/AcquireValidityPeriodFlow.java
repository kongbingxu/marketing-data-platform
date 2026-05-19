package com.br.marketing.app.rule.flow.business.validityperiod;

import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Set;

@Data
@Slf4j
public class AcquireValidityPeriodFlow extends BaseLeafRoamFlow {

    private static final String TITLE = "AcquireValidityPeriodFlow";

    private String condition;

    @Resource
    @IceIgnore
    private ITransferUserRepository iTransferUserRepository;

    @Resource
    @IceIgnore
    private SyncDataValidityPeriodService syncDataValidityPeriodService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            Map conditionMap = JSONObject.parseObject(condition, Map.class);
            // judgeMethod 有效期判断方式  1-custNum, 2-cell
            String judgeMethod = StringUtils.defaultString(conditionMap.get("judgeMethod"), "");
            String userType = StringUtils.defaultString(conditionMap.get("userType"), "");
            String apiCode = StringUtils.defaultString(roam.get(ContextItemConstants.API_CODE), "");
            String requestDate = StringUtils.defaultString(conditionMap.get("requestDate"), "");

            Map<String, SyncUserValidityPeriodsBO> keyToSyncUserMap = null;
            if("1".equals(judgeMethod) && StringUtils.isEmpty(userType)) {
                Set<String> custNumSet = (Set<String>) roam.get(ContextItemConstants.CUST_NUM_SET);
                keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNum(custNumSet, apiCode, requestDate);
            }

            if("1".equals(judgeMethod) && StringUtils.isNotEmpty(userType)) {
                Set<String> custNumSet = (Set<String>) roam.get(ContextItemConstants.CUST_NUM_SET);
                keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNumAndUserType(custNumSet, userType, apiCode, requestDate);
            }

            if("2".equals(judgeMethod)) {
                Set<String> cellSet = (Set<String>) roam.get(ContextItemConstants.CELL_SET);
                keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCellAndUserType(cellSet, userType, apiCode, requestDate);
            }

            roam.put(ContextItemConstants.KEY_TO_SYNC_USER_MAP, keyToSyncUserMap);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }
}
