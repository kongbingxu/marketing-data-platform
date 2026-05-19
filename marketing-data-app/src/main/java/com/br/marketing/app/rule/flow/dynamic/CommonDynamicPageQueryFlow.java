package com.br.marketing.app.rule.flow.dynamic;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.extraction.model.entity.config.CommonDynamicPageQueryConfig;
import com.br.marketing.infrastructure.service.business.dynamic.MrpCommonDynamicDbService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Data
@Slf4j
public class CommonDynamicPageQueryFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【CommonDynamicQueryFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private MrpCommonDynamicDbService commonDynamicDbService;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            CommonDynamicPageQueryConfig config = conditionFactory.applyAndValidate(condition, CommonDynamicPageQueryConfig.class);

            String sqlContent = config.getSqlContent();
            Integer pageSize = config.getPageSize();
            Long indexId = (Long) roam.get("indexId");
            if(pageSize==null || pageSize<1){
                pageSize = 2000;
            }
            List<Map<String, Object>> dataList = commonDynamicDbService.queryByPageAndIndexId(sqlContent, indexId, pageSize);
            if(CollectionUtils.isEmpty(dataList)){
                return false;
            }
            String resultName = config.getResultName();
            indexId = (Long) dataList.get(dataList.size() - 1).get("id");
            roam.put(resultName, dataList);
            roam.put("indexId", indexId);
            roam.put("pageSize", pageSize);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }
}
