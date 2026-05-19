package com.br.marketing.infrastructure.db.repository;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.br.marketing.infrastructure.context.DynamicTableNmContext;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncInfoMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncMapper;
import com.br.marketing.infrastructure.db.po.MarketingSyncInfoPO;
import com.br.marketing.infrastructure.db.po.MarketingSyncPO;
import com.br.marketing.infrastructure.interceptor.mybatis.DynamicTableVO;
import com.br.marketing.domain.marketingsyncuser.model.dto.UserValidDTO;
import com.br.marketing.domain.marketingsyncuser.model.entity.CodeAndRidOfUploadEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncUserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MarketingSyncUserImplRepository implements IMarketingSyncUserRepository {


    @Resource
    MarketingSyncMapper marketingSyncMapper;

    @Resource
    MarketingSyncInfoMapper marketingSyncInfoMapper;

    @Override
    public List<MarketingSyncUserEntity> getMarketingSyncs() {
        DynamicTableNmContext.setRequestData(DynamicTableVO.build("7410797"));
        IPage<MarketingSyncPO> pageList = marketingSyncMapper
                .selectPage(
                        new Page<MarketingSyncPO>(1, 10)
                        , new QueryWrapper<MarketingSyncPO>().eq("api_code", "7410797").select("cust_num,api_code,cell"));
        System.out.println(pageList.getRecords().toString());
        ArrayList<MarketingSyncUserEntity> res = new ArrayList<>();
        pageList.getRecords().forEach((MarketingSyncPO t) -> {
            MarketingSyncUserEntity marketingSyncUserEntity = new MarketingSyncUserEntity();
            BeanUtils.copyProperties(t, marketingSyncUserEntity);
            res.add(marketingSyncUserEntity);
        });
        return res;
    }

    @Override
    public List<MarketingSyncUserEntity> getMarketingSyncs(UserValidDTO userValidDTO) {
        ArrayList<MarketingSyncUserEntity> res = new ArrayList<>();
        List<MarketingSyncPO> list = marketingSyncMapper.getUsersByCustNumAndUserDate(userValidDTO);
        for (MarketingSyncPO marketingSyncEntity : list) {
            MarketingSyncUserEntity marketingSyncUserEntity = new MarketingSyncUserEntity();
            BeanUtils.copyProperties(marketingSyncEntity,marketingSyncUserEntity);
            res.add(marketingSyncUserEntity);
        }
        return res;
    }

    @Override
    public CodeAndRidOfUploadEntity getUploadInfoById(Long id) {
        MarketingSyncInfoPO infoPO = new LambdaQueryChainWrapper<>(marketingSyncInfoMapper)
                .eq(MarketingSyncInfoPO::getId, id)
                .select(MarketingSyncInfoPO::getRequestBatch
                        ,MarketingSyncInfoPO::getApiCode)
                .one();

        if(infoPO == null){
            return null;
        }
        CodeAndRidOfUploadEntity codeAndRidOfUploadEntity = new CodeAndRidOfUploadEntity();
        codeAndRidOfUploadEntity.setApiCode(infoPO.getApiCode());
        codeAndRidOfUploadEntity.setRequestId(infoPO.getRequestBatch());
        return codeAndRidOfUploadEntity;
    }
}
