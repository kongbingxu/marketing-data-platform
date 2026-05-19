package com.br.marketing.app.aviatorfunction;

import cn.hutool.core.util.ObjectUtil;
import com.googlecode.aviator.annotation.Function;
import com.googlecode.aviator.annotation.Import;
import com.googlecode.aviator.annotation.ImportScope;

/**
 * ObjectUtilAvFunction
 */
@Import(ns = "numericalCalculationFunction", scopes = {ImportScope.Static})
public class NumericalCalculationFunction {

    /**
     * 比较数值
     * 操作符: >, >=, <, <=, ==, !=
     */
    @Function(rename = "compareNumber")
    public static Boolean compareNumber(String numStr1, String numStr2, String operator) {
        if (ObjectUtil.isEmpty(numStr1) || ObjectUtil.isEmpty(numStr2) || ObjectUtil.isEmpty(operator)) {
            return false;
        }
        try {
            Double num1 = Double.parseDouble(numStr1);
            Double num2 = Double.parseDouble(numStr2);
            int compareResult = num1.compareTo(num2);

            switch (operator) {
                case ">": return compareResult > 0;
                case ">=": return compareResult >= 0;
                case "<": return compareResult < 0;
                case "<=": return compareResult <= 0;
                case "==": return compareResult == 0;
                case "!=": return compareResult != 0;
                default: return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * 判断数值是否在范围内
     */
    @Function(rename = "isNumberBetween")
    public static Boolean isNumberBetween(String numStr, String minStr, String maxStr) {
        if (ObjectUtil.hasEmpty(numStr, minStr, maxStr)) {
            return false;
        }
        try {
            Double num = Double.parseDouble(numStr);
            Double min = Double.parseDouble(minStr);
            Double max = Double.parseDouble(maxStr);
            return num >= min && num <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}