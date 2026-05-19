package com.br.marketing.app.rule.flow.extra;

import com.alibaba.fastjson.JSON;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.aviator.AviatorScriptUtil;
import com.br.marketing.domain.extraction.domainservice.AssembleDomainService;
import com.br.marketing.domain.extraction.model.entity.config.AssembleScriptConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.infrastructure.db.po.MrpScriptPO;
import com.br.marketing.infrastructure.service.aviator.AviatorScriptConverter;
import com.googlecode.aviator.AviatorEvaluator;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Data
@Slf4j
public class AssembleScriptFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【AssembleScriptFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private AssembleDomainService assembleDomainService;

    @Resource
    @IceIgnore
    private AviatorScriptConverter aviatorScriptConverter;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            AssembleScriptConfig config = conditionFactory.applyAndValidate(condition, AssembleScriptConfig.class);

            // create assembleContext by contextItems
            List<String> contextItems = config.getContextItems();
            AssembleContext assembleContext = ContextFactory.supply(AssembleContext.class, contextItems, roam);

            String scriptContent = acquireScriptContent(config);

            if(!AviatorScriptUtil.validate(scriptContent)){
                log.warn(TITLE + "AviatorScript语法错误，请检查");
                return false;
            }

            scriptDebug(config);

            Map<String, Object> context = assembleContext.getContext();

            Map<String, Object> executeMap = (Map<String, Object>) AviatorEvaluator.execute(scriptContent, context);
            if (executeMap == null) {
                log.warn(TITLE + "AviatorScript执行错误，请检查");
                return false;
            }

            List<String> resultList = config.getResultList();
            for (String resultName : resultList) {
                Object o = executeMap.get(resultName);
                if (o != null) {
                    roam.put(resultName, executeMap.get(resultName));
                }
            }
            log.warn(TITLE + "结束");
            return true;
        } catch (Exception e) {
            log.error(TITLE + String.format("error;【roam】:%s", JSON.toJSONString(roam)), e);
            return false;
        }
    }

    private void scriptDebug(AssembleScriptConfig config){
        if(!"1".equals(config.getScriptDebug())){
            log.warn(TITLE + "AviatorScript debug开关未开启");
            return;
        }
        log.warn(TITLE + "AviatorScript debug开关开启");
        String script = config.getScript();
        String debug = AviatorScriptUtil.debug(script);
        config.setScript(debug);
    }

    private String acquireScriptContent(AssembleScriptConfig config) throws Exception {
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

        String scriptPath = config.getScriptPath();
        if(!StringUtils.isBlank(scriptPath)){
            String scriptContent = AviatorScriptUtil.fileToContent(scriptPath);
            if(StringUtils.isBlank(scriptContent)){
                throw new ParamsCheckException("scriptContent为空");
            }
            config.setScript(scriptContent);
            return scriptContent;
        }

        throw new ParamsCheckException("脚本参数未配置");
    }
}
