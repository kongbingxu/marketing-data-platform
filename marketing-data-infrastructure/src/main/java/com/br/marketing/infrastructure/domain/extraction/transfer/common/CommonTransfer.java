package com.br.marketing.infrastructure.domain.extraction.transfer.common;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.domain.extraction.component.transfer.AbstractCommonTransfer;
import com.br.marketing.domain.extraction.model.entity.config.TransferConfig;
import com.br.marketing.domain.extraction.model.entity.config.TransferMappingRule;
import com.br.marketing.domain.extraction.model.entity.context.TransferContext;
import com.googlecode.aviator.AviatorEvaluator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description commonTransfer
 * @Author
 * @CreateTime
 */
@Service("commonTransfer")
@Slf4j
public class CommonTransfer extends AbstractCommonTransfer {

    @Override
    public Result<List> getSourceDataList(TransferConfig transferConfig, TransferContext transferContext) throws Exception {
        List<String> contextItems = transferConfig.getContextItems();
        List sourceList = (List) transferContext.get(contextItems.get(0));
        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(sourceList);
    }

    @Override
    public Result transfer(Object sourceData, TransferConfig transferConfig, TransferContext transferContext) throws Exception {
        Map<String, Object> targetMap = new HashMap<>();
        try {
            List<TransferMappingRule> mappingList = transferConfig.getMappingList();
            for (TransferMappingRule mappingRule : mappingList) {
                String key = mappingRule.getKey();
                String value = mappingRule.getValue();
                String type = mappingRule.getType();
                Boolean isRequire = "1".equals(mappingRule.getRequired())? true: false;
                String defaultValue = mappingRule.getDefaultValue();

                String execute = String.valueOf(AviatorEvaluator.execute(value, BeanMap.create(sourceData)));
                if(execute == null && isRequire){
                    execute = defaultValue;
                }
                targetMap.put(key, execute);
            }
        }catch (Exception e) {
            throw new Exception("transfer data error");
        }
        return new Result().success().setDate(targetMap);
    }
}
