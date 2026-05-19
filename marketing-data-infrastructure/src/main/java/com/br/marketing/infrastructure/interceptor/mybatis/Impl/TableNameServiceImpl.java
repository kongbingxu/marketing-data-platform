package com.br.marketing.infrastructure.interceptor.mybatis.Impl;

import com.br.marketing.infrastructure.interceptor.mybatis.ITableNmDynamicService;
import com.br.marketing.infrastructure.interceptor.mybatis.ITableNmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class TableNameServiceImpl implements ITableNmService {

    @Autowired
    private Map<String, ITableNmDynamicService> iTableNmDynamicServiceMap;

    private Map<String, ITableNmDynamicService> tablePrefixServiceMap;

    @PostConstruct
    void Init() {
        tablePrefixServiceMap =new HashMap<>();
        iTableNmDynamicServiceMap.entrySet().forEach( t -> {
            tablePrefixServiceMap.put(t.getValue().getTableNmSuffixEnum().getTableNm(),t.getValue());
        });
    }

    @Override
    public String getTableNm(String tableNm) {
        ITableNmDynamicService iTableNmDynamicService = tablePrefixServiceMap.get(tableNm.toLowerCase());
        if(iTableNmDynamicService !=null){
            return iTableNmDynamicService.getDynamicTableNm();
        }
        return tableNm;
    }
}
