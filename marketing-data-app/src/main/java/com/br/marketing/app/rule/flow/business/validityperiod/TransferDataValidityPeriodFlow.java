package com.br.marketing.app.rule.flow.business.validityperiod;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.TransferDataValidityPeriodConfig;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Data
@Slf4j
public class TransferDataValidityPeriodFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【TransferDataValidityPeriodFlow】";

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
            TransferDataValidityPeriodConfig config = conditionFactory.applyAndValidate(condition, TransferDataValidityPeriodConfig.class);

            // supply all from roam
            CommonContext context = ContextFactory.supplyAll(CommonContext.class, roam);

            // enhanceParams
            if (!enhanceParams(config, context)) {
                return false;
            }

            // judgeMethod 有效期判断方式  1-custNum, 2-cell
            String judgeMethod = config.getJudgeMethod();
            String userType = config.getUserType();
            String requestDate = config.getRequestDate();
            String apiCode = config.getApiCode();
            String outValidUserKey = config.getOutValidUserKey();
            String resultName = config.getResultName();

            List<MarketingTransferUserEntity> transferUserList = (List<MarketingTransferUserEntity>) roam.get(ContextItemConstants.TRANSFER_USER_LIST);

            if ("3".equals(judgeMethod)) {
                Map<String, Map<String, SyncUserValidityPeriodsBO>> validityPeriodsBOMap
                        = syncDataValidityPeriodService.newCustomerSyncUserValidityPeriodAndUserType(transferUserList,
                        apiCode, requestDate);
                if (CollectionUtils.isEmpty(validityPeriodsBOMap)) {
                    log.warn(TITLE + "未获取到上传数据或未配置有效期, apiCode: {}, requestDate: {}", apiCode, requestDate);
                    return false;
                }
                List<MarketingTransferUserEntity> transferPeriodList = transferUserList.stream()
                        .filter((MarketingTransferUserEntity data) -> {
                            String custNum = data.getCustNum();
                            String newUserType = data.getUserType();
                            Map<String, SyncUserValidityPeriodsBO> syncUserValidityPeriodsBOMap = validityPeriodsBOMap.get(newUserType);
                            if (syncUserValidityPeriodsBOMap == null || syncUserValidityPeriodsBOMap.get(custNum) == null) {
                                return false;
                            }
                            return true;
                        }).collect(Collectors.toList());
                roam.put(resultName, transferPeriodList);
                if (StringUtils.isNotBlank(outValidUserKey)) {
                    Map<String, DataValidSimpleUserEntity> resMap = syncDataValidityPeriodService.transferSimpleValidUserTwo(validityPeriodsBOMap);
                    roam.put(outValidUserKey, resMap);
                }
                log.warn(TITLE + "结束");
                return true;
            }

            Map<String, SyncUserValidityPeriodsBO> keyToSyncUserMap = null;
            if ("1".equals(judgeMethod)) {
                Set<String> custNumSet = (Set<String>) roam.get(ContextItemConstants.CUST_NUM_SET);
                if (!StringUtils.isEmpty(userType)) {
                    keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNumAndUserType(custNumSet, userType, apiCode, requestDate);
                } else {
                    keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNum(custNumSet, apiCode, requestDate);
                }
            }

            if ("2".equals(judgeMethod)) {
                Set<String> cellSet = (Set<String>) roam.get(ContextItemConstants.CELL_SET);
                keyToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCellAndUserType(cellSet, userType, apiCode, requestDate);
            }

            if (CollectionUtils.isEmpty(keyToSyncUserMap)) {
                log.warn(TITLE + "未获取到上传数据或未配置有效期, apiCode: {}, requestDate: {}", apiCode, requestDate);
                return false;
            }

            Map<String, SyncUserValidityPeriodsBO> finalCustNumToSyncUserBoMap = keyToSyncUserMap;
            List<MarketingTransferUserEntity> transferPeriodList = transferUserList.stream()
                    .filter((MarketingTransferUserEntity data) -> {
                        String custNum = data.getCustNum();
                        if (finalCustNumToSyncUserBoMap.get(custNum) == null) {
                            return false;
                        }
                        return true;
                    }).collect(Collectors.toList());

            roam.put(ContextItemConstants.KEY_TO_SYNC_USER_MAP, keyToSyncUserMap);
            roam.put(resultName, transferPeriodList);

            if (StringUtils.isNotBlank(outValidUserKey)) {
                Map<String, DataValidSimpleUserEntity> resMap = syncDataValidityPeriodService.transferSimpleValidUser(keyToSyncUserMap);
                roam.put(outValidUserKey, resMap);
            }

            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }

    private boolean enhanceParams(TransferDataValidityPeriodConfig config, CommonContext context) {
        // judgeMethod 有效期判断方式  1-custNum, 2-cell
        String judgeMethod = StringUtils.defaultString(config.getJudgeMethod(), "");
        String userType = StringUtils.defaultString(config.getUserType(), "");
        String requestDate = StringUtils.defaultString(config.getRequestDate(), "");
        String requestRelativeDate = StringUtils.defaultString(config.getRequestRelativeDate(), "0");
        String outValidUserKey = StringUtils.defaultString(config.getOutValidUserKey(), "");

        if (StringUtils.isEmpty(requestDate)) {
            if (StringUtils.isEmpty(requestRelativeDate)) {
                return false;
            }
            requestDate = calculateRequestData(requestRelativeDate);
        }
        String apiCode = config.getApiCode();
        if (StringUtils.isEmpty(apiCode)) {
            apiCode = (String) context.get(ContextItemConstants.API_CODE);
        }

        config.setJudgeMethod(judgeMethod);
        config.setUserType(userType);
        config.setRequestDate(requestDate);
        config.setApiCode(apiCode);
        config.setOutValidUserKey(outValidUserKey);
        return true;
    }

    private String calculateRequestData(String requestRelativeDate) {
        LocalDate requestDate = LocalDate.now().plusDays(Integer.parseInt(requestRelativeDate));
        return requestDate.toString();
    }
}
