package com.br.marketing.app.service.mqfactadapt.impl;

import com.br.marketing.app.service.mqfactadapt.AbstractMqFactAdapt;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.Data;
import org.springframework.stereotype.Service;

@Data
@Service
public class CallRecordMqFactAdapt extends AbstractMqFactAdapt {

    private SceneTypeEnum sceneTypeEnum = SceneTypeEnum.CALL_RECORD_FILTER_PUSH;

    @Override
    public MqFactAdapt getOrigin(MrpMqFact mqFact) {
        MqFactAdapt res = new MqFactAdapt();
        res.setId(mqFact.getSourceId());
        res.setApiCode(mqFact.getApiCode());
        return res;
    }
}
