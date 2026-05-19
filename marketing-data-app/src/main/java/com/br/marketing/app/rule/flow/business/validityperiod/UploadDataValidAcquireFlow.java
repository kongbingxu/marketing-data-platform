package com.br.marketing.app.rule.flow.business.validityperiod;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.UploadDataValidAcquireConfig;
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
public class UploadDataValidAcquireFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【UploadDataValidAcquireFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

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
            UploadDataValidAcquireConfig config = conditionFactory.applyAndValidate(condition, UploadDataValidAcquireConfig.class);

            // enhanceParams

            // supply all from roam
            CommonContext context = ContextFactory.supplyAll(CommonContext.class, roam);

            // judgeMethod 有效期判断方式  1-custNum, 2-cell
            String judgeMethod = StringUtils.defaultString(config.getJudgeMethod(), "");
            String userType = StringUtils.defaultString(config.getUserType(), "");
            String requestDate = StringUtils.defaultString(config.getRequestDate(), "");

            String apiCode = StringUtils.defaultString(context.get(ContextItemConstants.API_CODE), "");

            Map<String, SyncUserValidityPeriodsBO> keyToSyncUserMap = null;
            if("1".equals(judgeMethod)) {
                Set<String> custNumSet = (Set<String>) roam.get(ContextItemConstants.CUST_NUM_SET);
                if(!StringUtils.isEmpty(userType)) {
                    keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNumAndUserType(custNumSet, userType, apiCode, requestDate);
                }else{
                    keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNum(custNumSet, apiCode, requestDate);
                }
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
