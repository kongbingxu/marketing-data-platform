package com.br.marketing.domain.rulescene.model.valueobj;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
@Getter
public enum SceneTypeEnum {

    /**
     * 命名规则
     * 数据类型_动作_结果
     */
    TRANSFER_FILTER_PUSH(1,"转化断点数据_过滤_推送下游","断点过滤_"),
    CALL_RECORD_FILTER_PUSH(2,"通话明细数据_过滤_推送下游","明细过滤_"),
    TRANSFER_DATA_SET_PUSH(5, "转化数据_断点集合过滤_推送下游","断点集合过滤_"),
    INIT_FILTER_PUSH(6,"代运营数据_过滤_推送下游","代运营过滤_"),
    INIT_DETAIL_DATA_PUSH(7,"代运营原始数据_明细_推送下游","代运营过滤_"),

    ;

    /**
     * 标记场景的枚举值
     */
    private Integer value;

    /**
     * 描述
     */
    private String desc;

    /**
     * 场景拼接前缀
     */
    private String rulePrefix;

    private final static Map<Integer,SceneTypeEnum> sceneTypeMap = new HashMap<>();

    static {
        for (SceneTypeEnum value : SceneTypeEnum.values()) {
            sceneTypeMap.putIfAbsent(value.getValue(),value);
        }
    }

    public static SceneTypeEnum getEnumByValue(Integer value){
        return sceneTypeMap.get(value);
    }


}
