package com.br.marketing.common.enums;
/**
 * 有效期判断方式枚举类
 * 1 - custNum维度
 * 2 - cell维度
 * 有特殊需求，请说明
 */
public enum JudgeMethodEnum {

    CUSTNUM(1, "custNum"),
    CELL(2, "cell");

    private final int value;
    private final String description;

    /**
     * 枚举构造函数
     *
     * @param value       数字值
     * @param description 数字描述
     */
    JudgeMethodEnum(int value, String description) {
        this.value = value;
        this.description = description;
    }

    /**
     * 获取枚举的数字值
     *
     * @return 数字值
     */
    public int getValue() {
        return value;
    }

    /**
     * 获取枚举的描述
     *
     * @return 描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 根据数字值查找对应的枚举
     *
     * @param value 数字值
     * @return 对应的枚举，如果未找到则返回 null
     */
    public static JudgeMethodEnum fromValue(int value) {
        for (JudgeMethodEnum number : JudgeMethodEnum.values()) {
            if (number.value == value) {
                return number;
            }
        }
        return null;
    }

    /**
     * 重写 toString 方法以显示枚举的详细信息
     *
     * @return 枚举的字符串表示
     */
    @Override
    public String toString() {
        return "RequestTypeEnum{" +
                "value=" + value +
                ", description='" + description + '\'' +
                '}';
    }
}
