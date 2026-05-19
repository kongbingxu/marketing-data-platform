package com.br.marketing.app.rule.flow.business.report;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CustomSqlAssembleConfig;
import com.br.marketing.domain.extraction.model.entity.config.ReportSqlAssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.ReportSqlAssembleContext;
import com.br.marketing.infrastructure.service.business.report.assembler.CustomerPlaceHolderAssembler;
import com.br.marketing.infrastructure.service.business.report.assembler.ReportSqlAssembler;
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

@Data
@Slf4j
public class CustomSqlAssembleFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CustomSqlAssembleFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private CustomerPlaceHolderAssembler customerPlaceHolderAssembler;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            CustomSqlAssembleConfig config = conditionFactory.applyAndValidate(condition, CustomSqlAssembleConfig.class);

            // supply all from roam
            ReportSqlAssembleContext context = ContextFactory.supplyAll(ReportSqlAssembleContext.class, roam);
            // assembleSqlList
            List<String> sqlList = assemble(config, context.getContext());

            printSqlList(sqlList);
            roam.put(config.getResultName(), sqlList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private List<String> assemble(CustomSqlAssembleConfig config, Map<String, Object> context) throws Exception {
        List<String> sqlTemplateList = config.getSqlTemplateList();
        if(CollectionUtils.isEmpty(sqlTemplateList)){
            return new ArrayList<>();
        }
        List<String> sqlList = customerPlaceHolderAssembler.assemble(sqlTemplateList, context);
        return sqlList;
    }

    private void printSqlList(List<String> sqlList){
        StringBuffer buf = new StringBuffer();
        for(String sql: sqlList){
            buf.append(sql).append(";\n");
        }
        log.warn(TITLE+"printSqlList: \n"+buf);
    }
}
