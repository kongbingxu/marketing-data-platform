package com.br.marketing.infrastructure.service.business.dynamic.impl;

import cn.hutool.core.util.ObjectUtil;
import com.br.marketing.common.exception.ParamsCheckException;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collection;
import java.util.Map;

/**
 * PlaceHolderProcessor
 * @author LiXiang
 * @since 2025-01-07
 */
@Service
public class PlaceHolderProcessor {

    public String applyPlaceholder(String sqlContent, Map<String, Object> context) throws ParamsCheckException {
        if(CollectionUtils.isEmpty(context)){
            return sqlContent;
        }
        for(Map.Entry e: context.entrySet()){
            String key = String.valueOf(e.getKey());
            Object o = e.getValue();
            if(o == null){
                throw new ParamsCheckException("key: "+ key+", 未找到对应变量");
            }
            String value = String.valueOf(o);
            sqlContent = sqlContent.replace("${"+key+"}", value);
        }
        return sqlContent;
    }

    public String newApplyPlaceholder(String sqlContent, Map<String, Object> context) throws ParamsCheckException {
        if (CollectionUtils.isEmpty(context)) {
            return sqlContent;
        }

        String result = sqlContent;
        for (Map.Entry<String, Object> entry : context.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            if (ObjectUtil.isEmpty(value)) {
                throw new ParamsCheckException("key: " + key + ", 未找到对应变量");
            }

            String replacement = processValue(value);
            result = result.replace("${" + key + "}", replacement);
        }

        return result;
    }

    private String processValue(Object value) {
        if (value instanceof Collection) {
            return processCollection((Collection<?>) value);
        } else {
            return String.valueOf(value);
        }
    }

    private String processCollection(Collection<?> collection) {
        if (CollectionUtils.isEmpty(collection)) {
            return "''";
        }

        StringBuilder sb = new StringBuilder();
        boolean first = true;

        for (Object item : collection) {
            if (!first) {
                sb.append(", ");
            }
            sb.append("'").append(String.valueOf(item)).append("'");
            first = false;
        }

        return sb.toString();
    }

}

