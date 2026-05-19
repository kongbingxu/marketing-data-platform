package com.br.marketing.app.rule.flow.business.transferuser;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.extractfile.ExtractFileService;
import com.br.marketing.domain.extraction.model.entity.config.ExtractSqlPredicateConfig;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;


@Data
@Slf4j
public class ExtractSqlPredicateFlow extends BaseLeafRoamFlow {


    private String condition;

    private static final String TITLE = "ExtractSqlPredicateFlow";

    @Resource
    @IceIgnore
    ITransferUserRepository iTransferUserRepository;

    @Resource
    @IceIgnore
    ExtractFileService extractFileService;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            ExtractSqlPredicateConfig config = conditionFactory.applyAndValidate(condition, ExtractSqlPredicateConfig.class);

            String sql = StringUtils.defaultString(config.getSql(), "");
            String apiCode = StringUtils.defaultString(config.getApiCode(), "");
            Boolean transferInfoPredicate = iTransferUserRepository.getTransferInfoPredicate(sql);
            if (!transferInfoPredicate) {
                log.warn(TITLE + "结束");
                extractFileService.delAction(apiCode);
                return false;
            }

            return true;
        } catch (ParamsCheckException e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }



}
