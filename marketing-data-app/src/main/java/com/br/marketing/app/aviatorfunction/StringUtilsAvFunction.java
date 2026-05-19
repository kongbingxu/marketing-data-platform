package com.br.marketing.app.aviatorfunction;


import cn.hutool.core.util.ObjectUtil;
import com.br.marketing.common.util.StringUtils;
import com.googlecode.aviator.annotation.Function;
import com.googlecode.aviator.annotation.Import;
import com.googlecode.aviator.annotation.ImportScope;

/**
 * StringUtilsAvFunction
 */
@Import(ns = "stringUtilsAvFunction", scopes = {ImportScope.Static})
public class StringUtilsAvFunction {

    /**
     * isEmpty
     * @param object
     * @return
     */
    @Function(rename = "isEmpty")
    public static Boolean isEmpty(Object object) {
        return StringUtils.isEmpty(object);
    }

    /**
     * 字符串操作
     * 操作类型: contains, startsWith, endsWith
     */
    @Function(rename = "stringOperation")
    public static Boolean stringOperation(String str, String arg, String operation) {
        if (ObjectUtil.isEmpty(str) || ObjectUtil.isEmpty(arg) || ObjectUtil.isEmpty(operation)) {
            return false;
        }

        switch (operation) {
            case "contains": return str.contains(arg);
            case "startsWith": return str.startsWith(arg);
            case "endsWith": return str.endsWith(arg);
            default: return false;
        }
    }
}
