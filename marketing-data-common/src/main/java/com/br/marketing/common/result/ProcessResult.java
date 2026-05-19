package com.br.marketing.common.result;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class ProcessResult extends Result<Map<String, Object>> {

    public ProcessResult() {
        Map<String, Object> data = new HashMap<>();
        super.setDate(data);
    }

    public Object get(String key){
        if(super.getData()==null){
            return null;
        }
        Map<String, Object> data = super.getData();
        return data.get(key);
    }

    public void set(String key, Object object){
        Map<String, Object> data = super.getData();
        data.put(key, object);
    }

}
