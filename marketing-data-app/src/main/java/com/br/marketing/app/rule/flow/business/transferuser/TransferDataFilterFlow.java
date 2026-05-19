package com.br.marketing.app.rule.flow.business.transferuser;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.br.common.log.AlertLog;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingsyncuser.service.MarketingSyncService;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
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

@Data
@Slf4j
public class TransferDataFilterFlow extends BaseLeafRoamFlow {

    @Resource
    @IceIgnore
    ITransferUserRepository iTransferUserRepository;

    @Resource
    @IceIgnore
    SyncDataValidityPeriodService syncDataValidityPeriodService;

    @Resource
    @IceIgnore
    MarketingSyncService marketingSyncService;

    private String condition;

    @IceIgnore
    private Expression compiledExpression;

    private static final String TITLE = "TransferDataFilterFlow";

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            Map conditionMap = JSONObject.parseObject(condition, Map.class);
            String apiCode = StringUtils.defaultString(roam.get(ContextItemConstants.API_CODE), "");
            List<MarketingTransferUserEntity> transferUserList = (List<MarketingTransferUserEntity>) roam.get(ContextItemConstants.TRANSFER_USER_LIST);
            Set<String> custNumSet = (Set<String>) roam.get(ContextItemConstants.CUST_NUM_SET);
            String outValidUserKey = StringUtils.defaultString(conditionMap.get("outValidUserKey"), "");

            if (CollectionUtils.isEmpty(transferUserList)) {
                log.warn(TITLE + "未获取到转化数据, apiCode: {}", apiCode);
                return false;
            }

            String resultName = (String) conditionMap.get("resultName");
            roam.put(resultName, transferUserList);

            if (StringUtils.isNotBlank(outValidUserKey)) {
                if (ObjectUtil.isEmpty(custNumSet)) {
                    log.warn(TITLE + "未获取到转化数据custNumSet, apiCode: {}", apiCode);
                    return false;
                }

                Map<String, String> resMap = marketingSyncService.fetchLatestCellForCustNum(apiCode, custNumSet);
                if (ObjectUtil.isEmpty(resMap)) {
                    log.warn("apiCode: {}未查询到上传数据！custNumSet: {}", apiCode, custNumSet);
                }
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

}
