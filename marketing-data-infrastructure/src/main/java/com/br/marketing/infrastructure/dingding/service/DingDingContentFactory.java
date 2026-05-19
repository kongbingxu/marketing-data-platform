package com.br.marketing.infrastructure.dingding.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.db.mapper.MrpMsgTemplateMapper;
import com.br.marketing.infrastructure.db.po.MrpMsgTemplatePO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description DingDingContentFactory
 * @Author lixiang
 * @Date 2024-07-10
 */
@Service
@Slf4j
public class DingDingContentFactory {

    @Resource
    private MrpMsgTemplateMapper mrpMsgTemplateMapper;

    public String findTemplateByName(String templateName) throws ParamsCheckException {
        LambdaQueryWrapper<MrpMsgTemplatePO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(MrpMsgTemplatePO::getTemplateName, templateName)
                .eq(MrpMsgTemplatePO::getDeleteFlag, 0)
                .orderByDesc(MrpMsgTemplatePO::getCreateTime)
                .last("limit 1");

        MrpMsgTemplatePO po = mrpMsgTemplateMapper.selectOne(wrapper);
        if(po==null){
            throw new ParamsCheckException("模板不存在");
        }
        String templateContent = po.getTemplateContent();
        templateContent = templateContent.replace("\\n", "\n");
        return templateContent;
    }

    public String assembleByTemplateName(String title, String templateName, Map<String, String> keyMap
            , Map<String, Object> valueMap) throws ParamsCheckException {
        String content = "";
        try {
            String template = findTemplateByName(templateName);
            if(StringUtils.isEmpty(template)){
                return content;
            }

            content = assembleByTemplate(title, template, keyMap, valueMap);
        }catch (Exception e) {
            throw new ParamsCheckException("组装模板异常");
        }
        return content;
    }

    public String assembleByTemplate(String title, String template, Map<String, String> keyMap, Map<String, Object> valueMap){
        String content = "";
        try {
            Map<String, Object> keyValueMap = new HashMap<>();
            for(Map.Entry<String, String> entry : keyMap.entrySet()){
                String key = entry.getKey();
                String value = entry.getValue();
                keyValueMap.put(key, valueMap.get(value));
            }

            content = assemble(title, template, keyValueMap);
        }catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.ERROR_UNKNOWN.getCode(), e.getMessage()));
            return "";
        }
        return content;
    }

    public String assemble(String title, String template, Map<String, Object> keyValueMap){
        String content = template;
        try {
            for(Map.Entry<String, Object> entry : keyValueMap.entrySet()){
                String key = entry.getKey();
                String value = decorateValue(entry.getValue());
                content = content.replace("${"+key+"}", value);
            }
            if(!StringUtils.isEmpty(title)){
                content = content.replace("${title}", title);
            }
        }catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.ERROR_UNKNOWN.getCode(), e.getMessage()));
            return "";
        }
        return content;
    }

    public String decorateValue(Object value){
        if(value instanceof String){
            return String.valueOf(value);
        }
        if(value instanceof List){
            StringBuffer buf = new StringBuffer();
            List list = (List) value;
            for(Object o : list){
                buf.append(o);
            }
            return buf.toString();
        }
        return String.valueOf(value);
    }
}
