package com.br.marketing.domain.rulescene.model.entity;

import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import lombok.Data;

/**
 * 场景
 */
@Data
public abstract class RuleScene {

    /**
     * apiCode
     */
    private String apiCode;

    /**
     * 场景类型
     */
    private SceneTypeEnum sceneType;

    /**
     * 获取规则场景
     * @return
     */
    public abstract String getSceneDesc(String apiCode);
}
