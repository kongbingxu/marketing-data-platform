package com.br.marketing.infrastructure.service.rulesence.factory;

import com.br.marketing.infrastructure.context.ContainerContext;
import com.br.marketing.domain.rulescene.model.entity.RuleScene;
import com.br.marketing.domain.rulescene.model.valueobj.SceneTypeEnum;
import com.br.marketing.domain.rulescene.service.factory.SceneFactory;

import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 静态场景工厂
 * todo 后续可以用数据库场景字典工厂替换掉该代码静态场景工厂
 */
public class SceneStaticFactory extends SceneFactory {

    private static Map<SceneTypeEnum, RuleScene> sceneHashMap;

    static {
        Map<String, RuleScene> ruleSceneMap = ContainerContext.applicationContext.getBeansOfType(RuleScene.class);
        sceneHashMap = ruleSceneMap
                .entrySet()
                .stream()
                .map(t -> t.getValue())
                .collect(
                        Collectors.toMap(RuleScene::getSceneType
                                , Function.identity()
                                , BinaryOperator.maxBy(
                                        Comparator.comparing(RuleScene::getSceneType))));
    }

    /**
     * 获取场景方法
     * 暂不使用反射返回对象
     *
     * @param sceneType 场景类别
     * @return
     */
    @Override
    public RuleScene buildScene(Integer sceneType) {
        SceneTypeEnum scene = SceneTypeEnum.getEnumByValue(sceneType);
        RuleScene ruleScene = sceneHashMap.get(scene);
        return ruleScene;
    }
}
