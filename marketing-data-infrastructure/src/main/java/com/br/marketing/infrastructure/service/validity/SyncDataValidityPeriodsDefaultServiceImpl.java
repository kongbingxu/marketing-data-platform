package com.br.marketing.infrastructure.service.validity;

import cn.hutool.core.collection.CollectionUtil;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncUserMapper;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.google.common.collect.Sets;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * @ClassName SyncDataValidityPeriodsDefaultServiceImpl
 * @Description 默认有效期获取
 * @Author kongbx
 * @Date 2024/5/23 10:03
 */
@Service
@Primary
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class SyncDataValidityPeriodsDefaultServiceImpl implements SyncDataValidityPeriodService {

    @Resource
    SyncDataValidityPeriods syncDataValidityPeriods;
    @Autowired
    private MarketingSyncUserMapper marketingSyncUserMapper;

    @Override
    public String getApiCode() {
        return "Default";
    }

    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCustNum(Set<String> custNumSet, String apiCode, Object requestDateObj) {
        if (CollectionUtils.isEmpty(custNumSet)) {
            return Collections.emptyMap();
        }
        Map<String, SyncUserValidityPeriodsBO> resultMap = new ConcurrentHashMap<>(2048);
        //统一时间格式
        final String requestDateStr = syncDataValidityPeriods.switchDateStr(requestDateObj);
        //获取有效期配置不分页
        List<MarketingDataValidConfigEntity> configList = syncDataValidityPeriods.getDataValidConfig(apiCode, requestDateStr, null, null, null);
        if (CollectionUtil.isEmpty(configList)) {
            return resultMap;
        }
        //包含请求日期的T,T （范围）模式的配置记录不为空则查询所有符合的上传数据
        List<MarketingSyncUserEntity> syncUserList = marketingSyncUserMapper.getSyncUserByCustNumAndAppletDateList(apiCode, configList, custNumSet);
        //组装有效期数据
        syncDataValidityPeriods.buildValidityPeriodsInfo(syncUserList, configList, resultMap);
        return resultMap;
    }

    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCustNumAndUserType(Set<String> custNumSet, String userType, String apiCode, Object requestDateObj) {
        if (CollectionUtils.isEmpty(custNumSet) || StringUtils.isEmpty(userType) || StringUtils.isEmpty(apiCode)) {
            return Collections.emptyMap();
        }
        Map<String, SyncUserValidityPeriodsBO> resultMap = new ConcurrentHashMap<>(2048);
        //统一时间格式
        final String requestDateStr = syncDataValidityPeriods.switchDateStr(requestDateObj);
        //获取有效期配置不分页
        List<MarketingDataValidConfigEntity> configList = syncDataValidityPeriods.getDataValidConfig(apiCode, requestDateStr, Sets.newHashSet(userType), null, null);
        if (CollectionUtil.isEmpty(configList)) {
            return resultMap;
        }
        //包含请求日期的T,T （范围）模式的配置记录不为空则查询所有符合的上传数据
        List<MarketingSyncUserEntity> syncUserList = marketingSyncUserMapper.getSyncUserByCustNumAndAppletDateList(apiCode, configList, custNumSet);
        //根据自定义Key组装有效期数据
        syncDataValidityPeriods.buildValidityPeriodsInfoByKeyMapper(MarketingSyncUserEntity::getCustNum, syncUserList, configList, resultMap);
        return resultMap;
    }


    @Override
    public Map<String, Map<String, SyncUserValidityPeriodsBO>> newCustomerSyncUserValidityPeriodAndUserType(
            List<MarketingTransferUserEntity> transferSyncUserList, String apiCode, String requestDateObj) {
        final String requestDateStr = syncDataValidityPeriods.switchDateStr(requestDateObj);
        Map<String, Map<String, SyncUserValidityPeriodsBO>> periods = new HashMap<>();

        Map<String, Set<String>> userTypeToCustNumSetMap = transferSyncUserList.stream()
                .collect(Collectors.groupingBy(
                        MarketingTransferUserEntity::getUserType,
                        Collectors.mapping(MarketingTransferUserEntity::getCustNum, Collectors.toSet())
                ));

        for (Map.Entry<String, Set<String>> entry : userTypeToCustNumSetMap.entrySet()) {
            String userType = entry.getKey();
            Set<String> custNumSet = entry.getValue();

            Map<String, SyncUserValidityPeriodsBO> result =
                    getValidityPeriodsByCustNumAndUserType(custNumSet, userType, apiCode, requestDateStr);

            if (result != null && result.size()>0) {
                periods.put(userType, result);
            }
        }

        return periods;
    }


    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCellAndUserType(Set<String> cellSet, String userType, String apiCode, Object requestDateObj) {
        return getValidityPeriodsByCellAndUserType(cellSet, userType, apiCode, requestDateObj, null);
    }

    @Override
    public Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCellAndUserType(Set<String> cellSet, String userType, String apiCode, Object requestDateObj, Integer cellType) {
        if (CollectionUtils.isEmpty(cellSet) || StringUtils.isEmpty(apiCode)) {
            return Collections.emptyMap();
        }
        Map<String, SyncUserValidityPeriodsBO> resultMap = new ConcurrentHashMap<>(2048);
        //统一时间格式
        final String requestDateStr = syncDataValidityPeriods.switchDateStr(requestDateObj);
        //获取有效期配置不分页  apiCode + bizDate + userType
        List<MarketingDataValidConfigEntity> configList = syncDataValidityPeriods.getDataValidConfig(apiCode, requestDateStr, StringUtils.isEmpty(userType) ? null : Sets.newHashSet(userType), null, null);
        if (CollectionUtil.isEmpty(configList)) {
            return resultMap;
        }
        //包含请求日期的T,T （范围）模式的配置记录不为空则查询所有符合的上传数据
        // apiCode + cellSet + (applet_date, user_type)
        List<MarketingSyncUserEntity> syncUserList = null;
        if (cellType == null || cellType==0) {
            syncUserList = marketingSyncUserMapper.getSyncUserByCellAndAppletDateList(apiCode, configList, cellSet);
            syncDataValidityPeriods.buildValidityPeriodsInfoByKeyMapper(MarketingSyncUserEntity::getCell, syncUserList, configList, resultMap);
        } else if (cellType == 1) {
            syncUserList = marketingSyncUserMapper.getSyncUserByCellAndAppletDateListByMd5(apiCode, configList, cellSet);
            syncDataValidityPeriods.buildValidityPeriodsInfoByKeyMapper(MarketingSyncUserEntity::getCellMd5, syncUserList, configList, resultMap);
        } else if (cellType == 2) {
            syncUserList = marketingSyncUserMapper.getSyncUserByCellAndAppletDateListBySha(apiCode, configList, cellSet);
            syncDataValidityPeriods.buildValidityPeriodsInfoByKeyMapper(MarketingSyncUserEntity::getCellSha256, syncUserList, configList, resultMap);
        }

        return resultMap;

    }


    @Override
    public MarketingDataValidConfigEntity getValidity(String apiCode, String requestDate, Set<String> userType) {
        return syncDataValidityPeriods.getDataValidConfig(apiCode, requestDate, userType);
    }

}
