package com.br.marketing.infrastructure.service.validity;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.infrastructure.db.mapper.MarketingCustomizeDataValidConfigMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncUserMapper;
import com.br.marketing.infrastructure.db.po.MarketingCustomizeDataValidConfigPO;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @ClassName SyncDataValidityPeriodsCustomizationServiceImpl
 * @Description 360定制有效期获取
 * @Author kongbx
 * @Date 2024/5/23 10:37
 */
@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class SyncDataValidityPeriodsCustomizationServiceImpl implements SyncDataValidityPeriodService {
    @Resource
    SyncDataValidityPeriods syncDataValidityPeriods;

    @Autowired
    private MarketingSyncUserMapper marketingSyncUserMapper;

    private final MarketingCustomizeDataValidConfigMapper customizeDataValidConfigMapper;

    @Override
    public String getApiCode() {
        return "360";
    }

    /**
     * 根据上传数据custNum获取多组有效期范围,根据taskId获取有效上传数据 Tips：定制化有效期配置使用，有效期配置valid_start_date和valid_end_date字段都非空
     *
     * @param custNumSet     custNum集合
     * @param apiCode        apiCode
     * @param requestDateObj 日期
     * @return {@link Map }<{@link String }, {@link SyncUserValidityPeriodsBO }>
     * @author senyang.zheng
     * @date 2024/01/15
     */
    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCustNum(Set<String> custNumSet, String apiCode, Object requestDateObj) {
        if (CollectionUtils.isEmpty(custNumSet) || StringUtils.isEmpty(apiCode)) {
            return Collections.emptyMap();
        }
        Map<String, SyncUserValidityPeriodsBO> resultMap = new ConcurrentHashMap<>(2048);
        //统一时间格式
        final String requestDateStr = syncDataValidityPeriods.switchDateStr(requestDateObj);
        LambdaQueryWrapper<MarketingCustomizeDataValidConfigPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(MarketingCustomizeDataValidConfigPO::getApiCode, apiCode)
                .le(MarketingCustomizeDataValidConfigPO::getValidStartDate, requestDateStr)
                .ge(MarketingCustomizeDataValidConfigPO::getValidEndDate, requestDateStr);
        List<MarketingCustomizeDataValidConfigPO> configList = customizeDataValidConfigMapper.selectList(wrapper);

        if (CollectionUtil.isEmpty(configList)) {
            return resultMap;
        }
        //包含请求日期的T,T （范围）模式的配置记录不为空则查询所有符合的上传数据
        List<MarketingSyncUserEntity> syncUserList = marketingSyncUserMapper.getSyncUserByCustNumAndTaskIdsList(apiCode, configList, custNumSet);
        //根据自定义Key组装有效期数据
        syncDataValidityPeriods.buildCustomizeValidityPeriodsInfoByKeyMapper(MarketingSyncUserEntity::getCustNum, syncUserList, configList, resultMap);
        return resultMap;
    }

    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCustNumAndUserType(Set<String> custNumSet, String userType, String apiCode, Object requestDateObj) {
        return new ConcurrentHashMap<>();
    }

    @Override
    public Map<String, Map<String, SyncUserValidityPeriodsBO>> newCustomerSyncUserValidityPeriodAndUserType(
            List<MarketingTransferUserEntity> transferSyncUserList, String apiCode, String requestDateObj) {
        return new ConcurrentHashMap<>();
    }

    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCellAndUserType(Set<String> cellSet, String userType, String apiCode, Object requestDateObj) {
        return new ConcurrentHashMap<>();
    }

    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCellAndUserType(Set<String> cellSet, String userType, String apiCode, Object requestDateObj, Integer cellType) {
        return null;
    }

    @Override
    public MarketingDataValidConfigEntity getValidity(String apiCode, String requestDate, Set<String> userType) {
        return null;
    }
}
