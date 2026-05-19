package com.br.marketing.app.rule.flow.collection;

import cn.hutool.core.util.ObjectUtil;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.common.util.regex.RegexUtil;
import com.br.marketing.domain.extraction.model.entity.config.RelatedDataAcquisitionConfig;
import com.br.marketing.infrastructure.enums.DataSourceEnum;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.br.marketing.infrastructure.service.business.dynamic.impl.PlaceHolderProcessor;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;

@Data
@Slf4j
public class RelatedDataAcquisitionFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【RelatedDataAcquisitionFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService mrpCommonDynamicDbService;

    @Resource
    @IceIgnore
    private PlaceHolderProcessor placeHolderProcessor;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            RelatedDataAcquisitionConfig config = conditionFactory.applyAndValidate(condition, RelatedDataAcquisitionConfig.class);
            // enhanceParams
            if (!enhanceParams(config)) {
                log.warn(TITLE + "参数校验不正确");
                return false;
            }
            // supply context
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            String sqlCondition = config.getSqlCondition();
            
            // 处理 sqlCondition 中的占位符替换
            sqlCondition = placeHolderProcessor.newApplyPlaceholder(sqlCondition, (Map<String, Object>) roam);

            // extra operate
            List<Map<String, Object>> resList = new ArrayList<>();
            if (config.getDataSource().equals(DataSourceEnum.MARKETING_BI.getSourceCode())){
                resList  = mrpCommonDynamicDbService.queryBySqlContentMktBi(sqlCondition);
            } else if (config.getDataSource().equals(DataSourceEnum.MARKETING_LINK.getSourceCode())){
                resList  = mrpCommonDynamicDbService.marketingLinkDataByPageAndIndexId(sqlCondition);
            } else {
                resList  = mrpCommonDynamicDbService.queryBySqlContent(sqlCondition);
            }

            roam.put(config.getResultName(), resList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(RelatedDataAcquisitionConfig config) {
        // contextItems
        List<String> contextItems = config.getContextItems();
        if(CollectionUtils.isEmpty(contextItems)){
            config.setContextItems(new ArrayList<>());
        }

        // sqlContent
        String sqlContent = config.getSqlCondition();
        Matcher matcher1 = RegexUtil.matchWord(sqlContent, "select");
        if(!matcher1.find()) {
            log.warn(TITLE + "sql脚本不包含select");
            return false;
        }
        Matcher matcher2 = RegexUtil.matchWord(sqlContent, "from");
        if(!matcher2.find()) {
            log.warn(TITLE + "sql脚本不包含from");
            return false;
        }
        return true;

    }
}
