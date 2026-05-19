package com.br.marketing.app.service.mqfactadapt.impl;

import com.br.marketing.app.service.mqfactadapt.AbstractMqFactAdapt;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.domain.marketingsyncuser.model.entity.CodeAndRidOfUploadEntity;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncUserRepository;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Data
@Service
public class InitMqFactAdapt extends AbstractMqFactAdapt {

    private SceneTypeEnum sceneTypeEnum = SceneTypeEnum.INIT_FILTER_PUSH;

    @Resource
    private IMarketingSyncUserRepository iMarketingSyncUserRepository;

    @Override
    public MqFactAdapt getOrigin(MrpMqFact mqFact) {
        CodeAndRidOfUploadEntity uploadInfoById = iMarketingSyncUserRepository.getUploadInfoById(mqFact.getSourceId());
        if(uploadInfoById == null){
            return null;
        }
        MqFactAdapt res = new MqFactAdapt();
        res.setId(mqFact.getSourceId());
        res.setRequestId(uploadInfoById.getRequestId());
        res.setApiCode(uploadInfoById.getApiCode());
        res.setMrpMqFact(mqFact);
        return res;
    }
}
