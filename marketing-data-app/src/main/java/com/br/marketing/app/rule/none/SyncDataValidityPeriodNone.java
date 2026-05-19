package com.br.marketing.app.rule.none;

import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.rule.none.contextconfig.SyncDataValidityPeriodConfig;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.TransferDataValidityPeriodConfig;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.infrastructure.service.validity.SyncDataValidityPeriodImpl;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamNone;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Set;

/**
 * @ClassName SyncDataValidityPeriodNone
 * @Description TODO
 * @Author kongbx
 * @Date 2024/5/22 20:22
 */
@Data
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class SyncDataValidityPeriodNone extends BaseLeafRoamNone {

    @IceIgnore
    private final static String TITLE = "SyncDataValidityPeriodNone";

    @Resource
    @IceIgnore
    SyncDataValidityPeriodImpl syncDataValidityPeriod;

    private String condition;

    @Resource
    private ConditionFactory conditionFactory;


    @Override
    protected void doRoamNone(IceRoam roam) {

        log.warn(TITLE + "开始");
        SyncDataValidityPeriodConfig config = conditionFactory.transferConfig(condition, SyncDataValidityPeriodConfig.class);

        Set<String> sets = (Set<String>) roam.get(config.getCollectKeyNm());
        String judgeMethod = config.getJudgeMethod();
        String userType = config.getUserType();
        String apiCode = (String) roam.get("apiCode");
        Object requestDateObj = StringUtils.isNotBlank(config.getRequestDate()) ? config.getRequestDate() : null;

        Map<String, SyncUserValidityPeriodsBO> validityPeriodsMap = null;
        SyncDataValidityPeriodService transferFieldProcessFactory = syncDataValidityPeriod.getTransferFieldProcessFactory(apiCode);
        if ("1".equals(judgeMethod)) {
            if(StringUtils.isNotBlank(userType)) {
                validityPeriodsMap = transferFieldProcessFactory.getValidityPeriodsByCustNumAndUserType(sets, userType, apiCode, requestDateObj);
            }else{
                validityPeriodsMap = transferFieldProcessFactory.getValidityPeriodsByCustNum(sets, apiCode, requestDateObj);
            }
        } else if ("2".equals(judgeMethod)) {
            validityPeriodsMap = transferFieldProcessFactory.getValidityPeriodsByCellAndUserType(sets, userType, apiCode, requestDateObj);
        } else if ("3".equals(judgeMethod)) {
            validityPeriodsMap = transferFieldProcessFactory.getValidityPeriodsByCellAndUserType(sets, userType, apiCode, requestDateObj, 1);
        } else if ("4".equals(judgeMethod)) {
            validityPeriodsMap = transferFieldProcessFactory.getValidityPeriodsByCellAndUserType(sets, userType, apiCode, requestDateObj, 2);
        }
        roam.put(config.getResultName(), validityPeriodsMap);

        if (StringUtils.isNotBlank(config.getOutValidUserKey())) {
            Map<String, DataValidSimpleUserEntity> resMap = transferFieldProcessFactory.transferSimpleValidUser(validityPeriodsMap);
            roam.put(config.getOutValidUserKey(), resMap);
        }
    }

}
