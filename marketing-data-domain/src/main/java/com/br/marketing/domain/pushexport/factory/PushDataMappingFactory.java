package com.br.marketing.domain.pushexport.factory;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.PushInData;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRuleItem;
import com.br.marketing.domain.pushexport.model.entity.push.PushOutData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class PushDataMappingFactory<S, T> {

    public Result<List<T>> mappingPushDataList(List<S> pushInDataList, PushMappingRule pushMappingRule) {
        String source = pushMappingRule.getSource();
        String target = pushMappingRule.getTarget();
        List<PushOutData> pushOutDataList = OrikaBeanMapperUtil.mapAsList(pushInDataList, PushOutData.class);
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushOutDataList);
    }

    public Result<T> mappingPushData(S pushInData, PushMappingRule pushMappingRule) {
        String source = pushMappingRule.getSource();
        String target = pushMappingRule.getTarget();
        PushOutData pushOutData = OrikaBeanMapperUtil.map(pushInData, PushOutData.class);
        return new Result().setCode(ResultCode.SUCCESS.getValue()).setDate(pushOutData);
    }
}
