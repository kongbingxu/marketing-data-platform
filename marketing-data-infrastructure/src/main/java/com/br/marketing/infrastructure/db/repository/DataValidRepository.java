package com.br.marketing.infrastructure.db.repository;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.br.marketing.infrastructure.constant.ConstantCommon;
import com.br.marketing.infrastructure.db.mapper.MarketingDataValidConfigMapper;
import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import com.br.marketing.domain.validdate.model.entity.DataValidEntity;
import com.br.marketing.domain.validdate.repository.IDataValidRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DataValidRepository implements IDataValidRepository {


    @Resource
    MarketingDataValidConfigMapper marketingDataValidConfigMapper;

    @Override
    public List<DataValidEntity> getDataValidToday(String apiCode) {

        String nowDayStr = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        List<DataValidEntity> res = new ArrayList<>();

        List<MarketingDataValidConfigPO> list = new LambdaQueryChainWrapper<>(marketingDataValidConfigMapper)
                .eq(MarketingDataValidConfigPO::getApiCode, apiCode)
                .eq(MarketingDataValidConfigPO::getIsDel, ConstantCommon.DATA_VALID)
                .ge(MarketingDataValidConfigPO::getValidEndDate, nowDayStr)
                .le(MarketingDataValidConfigPO::getValidStartDate, nowDayStr).list();

        if (list.isEmpty()) {
            return res;
        }

        for (MarketingDataValidConfigPO marketingDataValidConfigEntity : list) {
            DataValidEntity dataValidEntity = new DataValidEntity();
            BeanUtils.copyProperties(marketingDataValidConfigEntity, dataValidEntity);
            res.add(dataValidEntity);
        }

        return res;
    }
}
