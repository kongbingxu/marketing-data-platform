package com.br.marketing.app.service.mqfactadapt.impl;

import com.br.marketing.app.service.mqfactadapt.AbstractMqFactAdapt;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.domain.marketingtransferuser.model.entity.CodeAndRidOfTransferEntity;
import com.br.marketing.domain.marketingtransferuser.repository.ITransferUserRepository;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.Data;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Data
@Service
public class TransferMqFactAdapt extends AbstractMqFactAdapt {

    private SceneTypeEnum sceneTypeEnum = SceneTypeEnum.TRANSFER_FILTER_PUSH;

    @Resource
    private ITransferUserRepository iTransferUserRepository;

    @Override
    public MqFactAdapt getOrigin(MrpMqFact mqFact) {
        CodeAndRidOfTransferEntity transferInfoById = iTransferUserRepository.getTransferInfoById(mqFact.getSourceId());
        if(transferInfoById == null){
            return null;
        }
        MqFactAdapt res = new MqFactAdapt();
        res.setId(mqFact.getSourceId());
        res.setRequestId(transferInfoById.getRequestId());
        res.setApiCode(transferInfoById.getApiCode());
        return res;
    }
}
