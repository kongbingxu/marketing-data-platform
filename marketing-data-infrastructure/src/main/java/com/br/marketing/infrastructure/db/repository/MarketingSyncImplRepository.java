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
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncInfoEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName MarketingSyncImplRepository
 * @Description TODO
 * @Author kongbx
 * @Date 2024/5/15 16:34
 */
@Repository
public class MarketingSyncImplRepository implements IMarketingSyncRepository {

    @Resource
    MarketingSyncInfoMapper marketingSyncInfoMapper;
    @Resource
    MarketingSyncMapper marketingSyncMapper;

    @Override
    public List<MarketingSyncInfoEntity> getMarketingSync(Long id) {
        List<MarketingSyncInfoEntity> res = new ArrayList<>();

        List<MarketingSyncInfoPO> list = new LambdaQueryChainWrapper<>(marketingSyncInfoMapper)
                .eq(MarketingSyncInfoPO::getId, id)
                .list();

        if (list.isEmpty()) {
            return res;
        }
        for (MarketingSyncInfoPO marketingSyncInfoPO : list) {
            MarketingSyncInfoEntity dataValidEntity = new MarketingSyncInfoEntity();
            BeanUtils.copyProperties(marketingSyncInfoPO, dataValidEntity);
            res.add(dataValidEntity);
        }
        return res;
    }

    @Override
    public List<MarketingSyncUserEntity> getMarketingSyncsByRequest(String apiCode, String requestBatch,Integer pageNo, Integer pageSize) {
        DynamicTableNmContext.setRequestData(DynamicTableVO.build(apiCode));
        List<MarketingSyncPO> list;
        if (pageNo == null || pageSize == null) {
            // 如果 pageNo 或 pageSize 为空，则查询全部数据
            list = new LambdaQueryChainWrapper<>(marketingSyncMapper)
                    .eq(MarketingSyncPO::getRequestBatch, requestBatch)
                    .eq(MarketingSyncPO::getStatus,1)
                    .list();
        } else {
             //如果分页参数不为空，则正常分页查询
            IPage<MarketingSyncPO> pageList = marketingSyncMapper.selectPage(
                    new Page<>(pageNo, pageSize),
                    new QueryWrapper<MarketingSyncPO>().eq("request_batch", requestBatch).eq("status", 1)
            );
            list = pageList.getRecords();
        }

        ArrayList<MarketingSyncUserEntity> res = new ArrayList<>();
        if (list.isEmpty()) {
            return res;
        }
        for (MarketingSyncPO marketingSyncPO : list) {
            MarketingSyncUserEntity marketingSyncUserEntity = new MarketingSyncUserEntity();
            BeanUtils.copyProperties(marketingSyncPO, marketingSyncUserEntity);
            res.add(marketingSyncUserEntity);
        }
        return res;
    }


    @Override
    public List<MarketingSyncUserEntity> getMarketingSyncsByIds(String apiCode, List<Long> ids) {
        ArrayList<MarketingSyncUserEntity> res = new ArrayList<>();
        DynamicTableNmContext.setRequestData(DynamicTableVO.build(apiCode));
        List<MarketingSyncPO> list = new LambdaQueryChainWrapper<>(marketingSyncMapper)
                .in(MarketingSyncPO::getId, ids)
                .list();

        for (MarketingSyncPO marketingSyncPO : list) {
            MarketingSyncUserEntity marketingSyncUserEntity = new MarketingSyncUserEntity();
            BeanUtils.copyProperties(marketingSyncPO, marketingSyncUserEntity);
            res.add(marketingSyncUserEntity);
        }
        return res;
    }
}
