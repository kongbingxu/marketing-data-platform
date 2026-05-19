package com.br.marketing.app.rule.flow.extra;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.FilterScriptConfig;
import com.br.marketing.infrastructure.db.po.MrpScriptPO;
import com.br.marketing.infrastructure.service.aviator.AviatorScriptConverter;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@Slf4j
public class FilterScriptFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【FilterScriptFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private AviatorScriptConverter aviatorScriptConverter;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            FilterScriptConfig filterScriptConfig = conditionFactory.applyAndValidate(condition, FilterScriptConfig.class);

            List<String> contextItems = filterScriptConfig.getContextItems();
            List sourceList = (List) ContextFactory.supply(contextItems.get(0), roam);
            if (CollectionUtils.isEmpty(sourceList)) {
                return false;
            }

            String scriptContent = acquireScriptContent(filterScriptConfig);

            List filteredList = (List) sourceList.stream().filter((Object sourceData) -> {
                try {
                    Map sourceMap;
                    if (!(sourceData instanceof Map)) {
                        sourceMap = BeanMap.create(sourceData);
                    } else {
                        sourceMap = (Map) sourceData;
                    }
                    Boolean execute = (Boolean) AviatorEvaluator.execute(scriptContent, sourceMap);
                    return execute;
                } catch (Exception e) {
                    return false;
                }
            }).collect(Collectors.toList());

            String resultName = filterScriptConfig.getResultName();
            roam.put(resultName, filteredList);
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
    }

    private String acquireScriptContent(FilterScriptConfig config) throws Exception {
        String script = config.getScript();
        if(!StringUtils.isBlank(script)){
            return script;
        }

        String scriptId = config.getScriptId();
        if(!StringUtils.isBlank(scriptId)){
            MrpScriptPO mrpScriptPO = aviatorScriptConverter.findByScripId(scriptId);
            if(mrpScriptPO == null){
                throw new ParamsCheckException("scriptId未查询到脚本内容");
            }
            String scriptContent = mrpScriptPO.getScriptContent();
            config.setScript(scriptContent);
            return scriptContent;
        }

        String scriptName = config.getScriptName();
        if(!StringUtils.isBlank(scriptName)){
            MrpScriptPO mrpScriptPO = aviatorScriptConverter.findByScripName(scriptName);
            if(mrpScriptPO == null){
                throw new ParamsCheckException("scriptName未查询到脚本内容");
            }
            String scriptContent = mrpScriptPO.getScriptContent();
            config.setScript(scriptContent);
            return scriptContent;
        }
        throw new ParamsCheckException("脚本参数未配置");
    }
}
