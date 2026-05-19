package com.br.marketing.infrastructure.service.rulesence.impl;

import com.br.marketing.domain.rulescene.model.entity.RuleScene;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import org.springframework.stereotype.Component;

/**
 * 转化断点过滤场景
 */
@Component(value = "transferFilterScene")
public class TransferFilterScene extends RuleScene {

    public TransferFilterScene(){
        setSceneType(SceneTypeEnum.TRANSFER_FILTER_PUSH);
    }

    @Override
    public String getSceneDesc(String apiCode) {
        return this.getSceneType().getRulePrefix().concat(apiCode);
    }
}
