package com.br.marketing.domain.rulescene.service.factory;

import com.br.marketing.domain.rulescene.model.entity.RuleScene;

/**
 * 场景工厂
 */
public abstract class SceneFactory {

    /**
     * 创建场景
     * @param sceneType 场景类别
     * @return
     */
    public abstract RuleScene buildScene(Integer sceneType);
}
