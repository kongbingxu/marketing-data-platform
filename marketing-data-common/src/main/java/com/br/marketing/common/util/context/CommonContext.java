package com.br.marketing.common.util.context;

import lombok.Data;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class CommonContext {

    private Map<String, Object> context;

    public CommonContext() {
        this.context = new ConcurrentHashMap();
    }

    public Object get(String key) {
        return context.get(key);
    }

    public Object set(String key, Object item) {
        Object value = context.put(key, item);
        return value;
    }

}