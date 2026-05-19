package com.br.marketing.infrastructure.interceptor.mybatis;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.br.marketing.infrastructure.constant.ConstantCommon;
import com.br.marketing.infrastructure.context.ContainerContext;
import com.br.marketing.infrastructure.db.mapper.MarketingCustomerMapper;
import com.br.marketing.infrastructure.db.po.MarketingCustomerPO;
import lombok.Data;

import java.util.List;

@Data
public class DynamicTableVO {

    private String apiCode;

    private String tCid;

    public static DynamicTableVO build(){
        return new DynamicTableVO();
    }

    public static DynamicTableVO build(String apiCode){
        DynamicTableVO dynamicTableVO = new DynamicTableVO();
        dynamicTableVO.setApiCode(apiCode);
        MarketingCustomerMapper customerMapper = ContainerContext.applicationContext.getBean(MarketingCustomerMapper.class);
        List<MarketingCustomerPO> marketingCustomerEntities = customerMapper
                .selectList(
                        new QueryWrapper<MarketingCustomerPO>()
                                .eq("api_code", apiCode)
                                .eq("status", ConstantCommon.DATA_VALID));
        if(marketingCustomerEntities.size()>0){
            dynamicTableVO.setTCid(marketingCustomerEntities.get(0).getCid().replaceFirst("-",""));
        }
        return dynamicTableVO;
    }
}
