package com.br.marketing.app.rule.flow.business.compare;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.app.factory.ContextFactory;
import com.br.marketing.common.annoation.Tracing;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.context.CommonContext;
import com.br.marketing.domain.extraction.model.entity.config.ExtendFieldCompareConfig;
import com.br.marketing.infrastructure.db.mapper.FieldChangeHistoryMapper;
import com.br.marketing.infrastructure.db.po.FieldChangeHistoryPO;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Data
@Slf4j
public class ExtendFieldCompareFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【ExtendFieldCompareFlow】";

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private FieldChangeHistoryMapper fieldChangeHistoryMapper;

    @Tracing
    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            ExtendFieldCompareConfig config = conditionFactory.applyAndValidate(condition, ExtendFieldCompareConfig.class);

            enhanceParams(config);

            // create context by contextItems
            List<String> contextItems = config.getContextItems();
            CommonContext context = ContextFactory.supply(CommonContext.class, contextItems, roam);

            FieldChangeHistoryPO fieldChangeHistoryPO = queryLastValue(config);
            List<String> resultList = compare(config, fieldChangeHistoryPO, context);
            if (CollectionUtils.isEmpty(resultList)) {
                resultList = new ArrayList<>();
            }
            roam.put(config.getResultName(), resultList);
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private boolean enhanceParams(ExtendFieldCompareConfig config) {
        List<String> contextItems = config.getContextItems();
        if (CollectionUtils.isEmpty(contextItems)) {
            config.setContextItems(new ArrayList<>());
        }
        return true;
    }

    private FieldChangeHistoryPO queryLastValue(ExtendFieldCompareConfig config) {
        LambdaQueryWrapper<FieldChangeHistoryPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(FieldChangeHistoryPO::getApiCode, config.getApiCode())
                .eq(FieldChangeHistoryPO::getBizType, config.getBizType())
                .eq(FieldChangeHistoryPO::getFieldName, config.getFieldName())
                .eq(FieldChangeHistoryPO::getDeleteFlag, 0)
                .orderByDesc(FieldChangeHistoryPO::getCreateTime)
                .last("limit 1");
        FieldChangeHistoryPO fieldChangeHistoryPO = fieldChangeHistoryMapper.selectOne(wrapper);
        return fieldChangeHistoryPO;
    }

    private List<String> compare(ExtendFieldCompareConfig config, FieldChangeHistoryPO oldValuePO, CommonContext context)
            throws ParamsCheckException {
        List<String> resultList = new ArrayList<>();
        String newValueItem = config.getNewValueItem();
        List<String> newValueList = (List<String>) context.get(newValueItem);
        boolean isUpdate = false;

        if (oldValuePO == null) {
            saveHistory(config, "", JSONObject.toJSONString(newValueList));
            return newValueList;
        }
        String oldValue = oldValuePO.getNewValue();
        List<String> oldValueList = JSONObject.parseArray(oldValue, String.class);
        resultList.addAll(oldValueList);
        for (String v : newValueList) {
            if (!resultList.contains(v)) {
                isUpdate = true;
                resultList.add(v);
            }
        }
        if (isUpdate) {
            saveHistory(config, oldValue, JSONObject.toJSONString(resultList));
        }
        return resultList;
    }

    private void saveHistory(ExtendFieldCompareConfig config, String oldValue, String newValue)
            throws ParamsCheckException {
        FieldChangeHistoryPO po = new FieldChangeHistoryPO();
        po.setApiCode(config.getApiCode());
        po.setBizType(config.getBizType());
        po.setFieldName(config.getFieldName());
        po.setOldValue(oldValue);
        po.setNewValue(newValue);
        int n = fieldChangeHistoryMapper.insert(po);
        if (n < 1) {
            throw new ParamsCheckException("saveHistory error");
        }
    }
}