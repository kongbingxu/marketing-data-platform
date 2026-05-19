package com.br.marketing.app.service.mqfactadapt;

import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.Data;


@Data
public abstract class AbstractMqFactAdapt {

    /**
     * 场景枚举
     */
    private SceneTypeEnum sceneTypeEnum;


    /**
     * 对mq接收到的参数 进行场景参数的适配
     * @param mqFact 消费信息对象
     * @return
     */
    public abstract MqFactAdapt getOrigin(MrpMqFact mqFact);
}
