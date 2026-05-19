package com.br.marketing.app.factory;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.app.config.rulecontext.RuleConfig;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.ConditionConfig;
import com.br.marketing.infrastructure.validate.ValidateFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @Description ConditionFactory
 * @Author LiXiang
 * @Date 2024-08-27
 */
@Slf4j
@Component
public class ConditionFactory {

    @Resource
    private ValidateFactory validateFactory;

    public <T extends RuleConfig> T transferConfig(String condition, Class<T> classType) {
        if (StringUtils.isEmpty(condition)) {
            return null;
        }
        T config = JSONObject.parseObject(condition, classType);
        return config;
    }

    public <T extends ConditionConfig> T apply(String condition, Class<T> classType) throws ParamsCheckException {
        if (StringUtils.isEmpty(condition)) {
            throw new ParamsCheckException("condition为空");
        }
        T config = JSONObject.parseObject(condition, classType);
        if (config == null) {
            throw new ParamsCheckException("condition格式错误");
        }
        return config;
    }

    public boolean validate(ConditionConfig config) throws ParamsCheckException {
        boolean validate = validateFactory.validate(config);
        return validate;
    }

    public <T extends ConditionConfig> T applyAndValidate(String condition, Class<T> classType)
            throws ParamsCheckException {
        T config = apply(condition, classType);
        validate(config);
        return config;
    }
}
