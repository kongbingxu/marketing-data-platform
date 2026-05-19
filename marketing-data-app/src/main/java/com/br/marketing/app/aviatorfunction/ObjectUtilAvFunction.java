package com.br.marketing.app.aviatorfunction;

import cn.hutool.core.util.ObjectUtil;
import com.googlecode.aviator.annotation.Function;
import com.googlecode.aviator.annotation.Import;
import com.googlecode.aviator.annotation.ImportScope;


/**
 * ObjectUtilAvFunction
 */
@Import(ns = "objectUtilAvFunction", scopes = {ImportScope.Static})
public class ObjectUtilAvFunction {

    /**
     * isEmpty
     */
    @Function(rename = "isEmpty")
    public static Boolean isEmpty(Object object) {
        return ObjectUtil.isEmpty(object);
    }

    /**
     * isNotEmpty
     */
    @Function(rename = "isNotEmpty")
    public static Boolean isNotEmpty(Object object) {
        return ObjectUtil.isNotEmpty(object);
    }

    /**
     * isNull
     */
    @Function(rename = "isNull")
    public static Boolean isNull(Object object) {
        return ObjectUtil.isNull(object);
    }

    /**
     * isNotNull
     */
    @Function(rename = "isNotNull")
    public static Boolean isNotNull(Object object) {
        return ObjectUtil.isNotNull(object);
    }

    /**
     * 判断对象是否相等
     */
    @Function(rename = "equals")
    public static Boolean equals(Object obj1, Object obj2) {
        if (ObjectUtil.isEmpty(obj1) || ObjectUtil.isEmpty(obj2)) {
            return false;
        }
        return ObjectUtil.equal(obj1, obj2);
    }

    /**
     * 判断对象是否不相等
     */
    @Function(rename = "notEquals")
    public static Boolean notEquals(Object obj1, Object obj2) {
        if (ObjectUtil.isEmpty(obj1) || ObjectUtil.isEmpty(obj2)) {
            return true;
        }
        return !ObjectUtil.equal(obj1, obj2);
    }



}