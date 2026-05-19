package com.br.marketing.app.service.mqfactadapt.impl;

import com.br.marketing.app.service.mqfactadapt.AbstractMqFactAdapt;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.Data;
import org.springframework.stereotype.Service;


/**
 * @Description :原始数据明细消息
 * ---------------------------------
 * @Author : zhen.Li
 * @Date : Create in 2025/10/50 11:11
 */
@Data
@Service
public class InitDetailMqFactAdapt extends AbstractMqFactAdapt {


    private SceneTypeEnum sceneTypeEnum = SceneTypeEnum.INIT_DETAIL_DATA_PUSH;


    @Override
    public MqFactAdapt getOrigin(MrpMqFact mqFact) {
        MqFactAdapt res = new MqFactAdapt();
        res.setApiCode(mqFact.getApiCode());
        //赋值原值消息内容
        res.setMrpMqFact(mqFact);
        return res;
    }


}
