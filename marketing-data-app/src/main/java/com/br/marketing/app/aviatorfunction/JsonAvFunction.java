package com.br.marketing.app.aviatorfunction;


import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.googlecode.aviator.annotation.Function;
import com.googlecode.aviator.annotation.Import;
import com.googlecode.aviator.annotation.ImportScope;

/**
 * JsonAv静态方法类
 */
@Import(ns = "jsonAv", scopes = {ImportScope.Static})
public class JsonAvFunction {

    /**
     * extraStr
     * @param jsonString
     * @param key
     * @return
     */
    @Function(rename = "extraStr")
    public static String extraStr(String jsonString, String key) {
        JSONObject jo = JSONObject.parseObject(jsonString);
        if (ObjectUtil.isNotEmpty(jo)){
            String value = jo.getString(key);
            return value;
        }
        return null;
    }

    @Function(rename = "extraInteger")
    public static Integer extraInteger(String jsonString, String key) {
        JSONObject jo = JSONObject.parseObject(jsonString);
        if (ObjectUtil.isNotEmpty(jo)){
            Integer value = jo.getInteger(key);
            return value;
        }
        return null;
    }
}
