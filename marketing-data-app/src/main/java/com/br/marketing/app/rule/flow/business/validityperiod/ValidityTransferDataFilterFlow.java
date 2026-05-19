package com.br.marketing.app.rule.flow.business.validityperiod;

import cn.hutool.core.util.ObjectUtil;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.ValidityTransferDataFilterConfig;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.service.MarketingTransferService;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Slf4j
public class ValidityTransferDataFilterFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【ValidityTransferDataFilterFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;


    @Resource
    @IceIgnore
    private SyncDataValidityPeriodService syncDataValidityPeriodService;

    @Resource
    @IceIgnore
    MarketingTransferService marketingTransferService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            ValidityTransferDataFilterConfig config = conditionFactory.applyAndValidate(condition, ValidityTransferDataFilterConfig.class);

            List<String> contextItems = config.getContextItems();

            // supply all from roam
            CommonContext context = ContextFactory.supplyAll(CommonContext.class, roam);

            List<MarketingTransferUserEntity> validityTransferDataList =
                    (List<MarketingTransferUserEntity>) context.get(contextItems.get(0));

            if (!enhanceParams(config, context)) {
                return false;
            }
            Set<String> userType = config.getUserType();
            String requestDate = config.getRequestDate();
            String apiCode = config.getApiCode();
            String expression = config.getExcludeExpression();


            MarketingDataValidConfigEntity validity = syncDataValidityPeriodService.getValidity(apiCode, requestDate, userType);

            if (ObjectUtil.isEmpty(validityTransferDataList)) {
                log.warn(TITLE + "validityTransferDataList is empty");
                return false;
            } else {
                List<String> custNumList = validityTransferDataList.stream()
                        .map(MarketingTransferUserEntity::getCustNum)
                        .collect(Collectors.toList());

                if (ObjectUtil.isNotEmpty(expression)) {
                    List<MarketingTransferUserEntity> transferExcludeData =
                            marketingTransferService.getExcludeData(custNumList, apiCode, expression, validity);
                    // 获取需要剔除的 custNum 集合，确保不为空
                    if (ObjectUtil.isNotEmpty(transferExcludeData)) {
                        Set<String> excludeCustNumSet = transferExcludeData.stream()
                                .map(MarketingTransferUserEntity::getCustNum)
                                .collect(Collectors.toSet());
                        // 剔除后的转化数据集合
                        List<MarketingTransferUserEntity> transferDataList = validityTransferDataList.stream()
                                .filter(entity -> !excludeCustNumSet.contains(entity.getCustNum()))
                                .collect(Collectors.toList());
                        if (ObjectUtil.isNotEmpty(config.getResultName())) {
                            String resultName = config.getResultName();
                            roam.put(resultName, transferDataList);
                        }
                        log.warn(TITLE + "结束");
                        return true;
                    }
                }
                if (ObjectUtil.isNotEmpty(config.getResultName())) {
                    String resultName = config.getResultName();
                    roam.put(resultName, validityTransferDataList);
                }
            }


            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }

    private boolean enhanceParams(ValidityTransferDataFilterConfig config, CommonContext context) {
        Set<String> userTypeList = ObjectUtil.isNotEmpty(config.getUserType()) ? config.getUserType() :
                Collections.emptySet();
        String requestDate = StringUtils.defaultString(config.getRequestDate(), "");
        String requestRelativeDate = StringUtils.defaultString(config.getRequestRelativeDate(), "0");
        String excludeExpression = StringUtils.defaultString(config.getExcludeExpression(), "");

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

        config.setUserType(userTypeList);
        config.setRequestDate(requestDate);
        config.setApiCode(apiCode);
        config.setExcludeExpression(excludeExpression);
        return true;
    }

    private String calculateRequestData(String requestRelativeDate) {
        LocalDate requestDate = LocalDate.now().plusDays(Integer.parseInt(requestRelativeDate));
        return requestDate.toString();
    }
}
