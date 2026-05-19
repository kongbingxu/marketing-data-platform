package com.br.marketing.app.factory;

import com.br.marketing.common.util.context.CommonContext;
import com.ice.core.context.IceRoam;

import java.util.List;

public class ContextFactory {

    public static<T extends CommonContext> T supply(Class<T> contextType, List<String> itemNames, IceRoam iceRoam)
            throws Exception {
        T context = contextType.newInstance();
        supply(context, itemNames, iceRoam);
        return context;
    }

    public static void supply(CommonContext context, List<String> itemNames, IceRoam iceRoam) throws Exception {
        for (String contextItemName : itemNames) {
            supply(context, contextItemName, iceRoam);
        }
    }

    public static void supply(CommonContext context, String itemName, IceRoam iceRoam) throws Exception {
        if(iceRoam.get(itemName)==null) {
            throw new Exception(String.format("context item %s has not found in roam", itemName));
        }
        context.set(itemName, iceRoam.get(itemName));
    }

    public static Object supply(String itemName, IceRoam iceRoam) throws Exception {
        Object o = iceRoam.get(itemName);
        if(o == null) {
            throw new Exception(String.format("context item %s has not found in roam", itemName));
        }
        return o;
    }

    public static<T extends CommonContext> T supplyAll(Class<T> contextType, IceRoam iceRoam) throws Exception {
        T context = contextType.newInstance();
        context.getContext().putAll(iceRoam);
        return context;
    }
}
