package com.br.marketing.infrastructure.service.validity;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.infrastructure.db.mapper.MarketingDataValidConfigMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingTransferSyncMapper;
import com.br.marketing.infrastructure.db.po.MarketingCustomizeDataValidConfigPO;
import com.br.marketing.infrastructure.db.po.MarketingDataValidConfigPO;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.validdate.model.entity.PeriodOfValidityBO;
import com.br.marketing.infrastructure.service.TableCreateServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @ClassName SyncDataValidityPeriods
 * @Author kongbx
 * @Date 2024/5/23 10:12
 */
@Service
@Slf4j
public class SyncDataValidityPeriods {

    private final static String DATEFORMATPATTERN = "yyyy-MM-dd";

    @Resource
    private MarketingDataValidConfigMapper marketingDataValidConfigMapper;

    @Resource
    private TableCreateServiceImpl tableCreateService;

    @Resource
    MarketingTransferSyncMapper transferSyncMapper;

    private final static DateTimeFormatter DATE_FORMAT_PATTERN = DateTimeFormatter.ofPattern(DATEFORMATPATTERN);

    /**
     * 2023-07-28 16:36
     * 转换日期
     * 支持数据格式 String(yyyy-MM-dd)、Date、LocalDate、LocalDateTime、Long、Calendar
     *
     * @param requestDateObj 请求日期对象
     * @return 日期字符串，格式yyyy-MM-dd
     */
    public String switchDateStr(Object requestDateObj) {
        String requestDateStr;
        if (requestDateObj == null) {
            requestDateStr = LocalDate.now().toString();
        } else if (requestDateObj instanceof Date) {
            requestDateStr = ((Date) requestDateObj).toInstant().atZone(ZoneId.systemDefault()).toLocalDate().toString();
        } else if (requestDateObj instanceof String) {
            requestDateStr = (String) requestDateObj;
        } else if (requestDateObj instanceof LocalDate) {
            requestDateStr = ((LocalDate) requestDateObj).toString();
        } else if (requestDateObj instanceof LocalDateTime) {
            requestDateStr = ((LocalDateTime) requestDateObj).atZone(ZoneId.systemDefault()).toLocalDate().toString();
        } else if (requestDateObj instanceof Long) {
            requestDateStr = new Date((Long) requestDateObj)
                    .toInstant().atZone(ZoneId.systemDefault()).toLocalDate().toString();
        } else if (requestDateObj instanceof Calendar) {
            requestDateStr = ((Calendar) requestDateObj).getTime()
                    .toInstant().atZone(ZoneId.systemDefault()).toLocalDate().toString();
        } else {
            throw new IllegalArgumentException("非法的参数：" + requestDateObj
                    + ",支持格式 String(yyyy-MM-dd)、Date、LocalDate、LocalDateTime、Long、Calendar");
        }
        return requestDateStr;
    }

    /**
     * 2023-07-28 13:31
     * 验证数据及获取合法的有效期配置
     *
     * @param apiCode     编号
     * @param dateStr     日期
     * @param userTypeSet 场景集合
     * @return 有效期集合，未配置有效期时返回空集合
     */
    public List<MarketingDataValidConfigEntity> getDataValidConfig(String apiCode, String dateStr, Set<String> userTypeSet
            , Integer page, Integer pageSize) {
        // apicode有效期配置
        List<MarketingDataValidConfigEntity> configList = marketingDataValidConfigMapper
                .findListByApiCodeAndUserTypeSetPagetikv_(
                        apiCode, dateStr, userTypeSet, page, pageSize);
        // 未配置任何有效期
        if (page != null && page == 0 && isNotExistDataValidConfig(configList, apiCode)) {
            return Collections.emptyList();
        }
        return configList;
    }

    /**
     * 构建有效期信息
     *
     * @param syncUserList 有效上传数据集合
     * @param configList   有效期配置集合
     * @param resultMap    返回结果集
     * @author senyang.zheng
     * @date 2023/10/08
     */
    public void buildValidityPeriodsInfo(List<MarketingSyncUserEntity> syncUserList, List<MarketingDataValidConfigEntity> configList,
                                          Map<String, SyncUserValidityPeriodsBO> resultMap) {
        Map<String, List<MarketingSyncUserEntity>> custNumMap = syncUserList.stream().collect(Collectors.groupingBy(MarketingSyncUserEntity::getCustNum));
        Map<String, MarketingDataValidConfigEntity> configMap =
                configList.stream().collect(Collectors.toMap(config -> config.getUserType() + config.getAppletDate(), Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparing(c -> c.getUpdateTime() == null ? c.getCreateTime() : c.getUpdateTime()))));
        custNumMap.forEach((key, value) -> resultMap.put(key, buildSyncUserValidityPeriodsBO(value, configMap)));
    }

    /**
     * 2023-07-13 17:31
     * 是否存在有效期配置
     *
     * @return true 不存在，false 存在
     */
    public boolean isNotExistDataValidConfig(List<MarketingDataValidConfigEntity> configList, String apiCode) {
        // 未配置任何有效期
        if (CollectionUtils.isEmpty(configList)) {
            LambdaQueryWrapper<MarketingDataValidConfigPO> wrapper = new LambdaQueryWrapper();
            wrapper.eq(MarketingDataValidConfigPO::getApiCode, apiCode)
                    .eq(MarketingDataValidConfigPO::getValidType, 1)
                    .eq(MarketingDataValidConfigPO::getIsDel, 1);
            int i = Math.toIntExact(marketingDataValidConfigMapper.selectCount(wrapper));
            if (i < 1) {
                log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXCEPTION_VALIDITY_PERIOD.getCode()
                        , "未配置任何有效期，请配置对应的有效期规则;apiCode:" + apiCode
                        , apiCode + AlarmSendCodeEnum.EXCEPTION_VALIDITY_PERIOD.getMessage()));
                return true;
            }
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXCEPTION_VALIDITY_PERIOD.getCode()
                    , "数据不在有效期范围;apiCode:" + apiCode
                    , apiCode + AlarmSendCodeEnum.EXCEPTION_VALIDITY_PERIOD.getMessage()));
            return true;
        }
        return false;
    }

    /**
     * @param syncUsers 上传数据集合
     * @param configMap 根据 userType + appletDate 将有效期集合分组的结果集
     * @return {@link SyncUserValidityPeriodsBO }
     * @author senyang.zheng
     * @date 2023/10/08
     */
    public SyncUserValidityPeriodsBO buildSyncUserValidityPeriodsBO(List<MarketingSyncUserEntity> syncUsers,
                                                                     Map<String, MarketingDataValidConfigEntity> configMap) {
        SyncUserValidityPeriodsBO validityPeriodsBO = new SyncUserValidityPeriodsBO();
        syncUsers.forEach( (MarketingSyncUserEntity syncUser) -> {
            String configKey = syncUser.getUserType() + syncUser.getAppletDate();
            MarketingDataValidConfigEntity config = configMap.get(configKey);
            if (config != null) {
                PeriodOfValidityBO.Builder builder = PeriodOfValidityBO.custom(
                        Date.from(LocalDate.parse(config.getValidStartDate(), DATE_FORMAT_PATTERN).atStartOfDay(ZoneId.systemDefault()).toInstant()),
                        Date.from(LocalDate.parse(config.getValidEndDate(), DATE_FORMAT_PATTERN).atStartOfDay(ZoneId.systemDefault()).toInstant()));
                validityPeriodsBO.getSyncUsers().add(syncUser);
                validityPeriodsBO.getBuilders().add(builder);
            }
        });
        //倒序排序
        validityPeriodsBO.getBuilders().sort(Comparator.comparing(b -> b.builder().getEnDate(), Comparator.reverseOrder()));
        validityPeriodsBO.getSyncUsers().sort(Comparator.comparing(MarketingSyncUserEntity::getAppletTime, Comparator.reverseOrder()));
        return validityPeriodsBO;
    }

    public void buildValidityPeriodsInfoByKeyMapper(Function<MarketingSyncUserEntity, String> keyMapper,
                                                     List<MarketingSyncUserEntity> syncUserList,
                                                     List<MarketingDataValidConfigEntity> configList,
                                                     Map<String, SyncUserValidityPeriodsBO> resultMap) {
        // key: cell, value: List<MarketingSyncUser>>
        Map<String, List<MarketingSyncUserEntity>> custNumMap = syncUserList.stream().collect(Collectors.groupingBy(keyMapper));
        // key: UserType + appletDate, value: MarketingDataValidConfig
        Map<String, MarketingDataValidConfigEntity> configMap =
                configList.stream().collect(Collectors.toMap(config -> config.getUserType() + config.getAppletDate(), Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparing(c -> c.getUpdateTime() == null ? c.getCreateTime() : c.getUpdateTime()))));
        // key: cell, value: SyncUserValidityPeriodsBO
        custNumMap.forEach((key, value) -> resultMap.put(key, buildSyncUserValidityPeriodsBO(value, configMap)));
    }

    public void buildCustomizeValidityPeriodsInfoByKeyMapper(Function<MarketingSyncUserEntity, String> keyMapper,
                                                              List<MarketingSyncUserEntity> syncUserList,
                                                              List<MarketingCustomizeDataValidConfigPO> configList,
                                                              Map<String, SyncUserValidityPeriodsBO> resultMap) {
        Map<String, List<MarketingSyncUserEntity>> custNumMap = syncUserList.stream().collect(Collectors.groupingBy(keyMapper));
        Map<String, MarketingCustomizeDataValidConfigPO> configMap = configList.stream()
                .collect(Collectors.toMap(config -> config.getUserType() + config.getAppletDate() + config.getTaskId(), Function.identity(),
                        BinaryOperator.maxBy(Comparator.comparing(c -> c.getUpdateTime() == null ? c.getCreateTime() : c.getUpdateTime()))));
        custNumMap.forEach((key, value) -> resultMap.put(key, buildSyncUserCustomizeValidityPeriodsBO(value, configMap)));
    }
    private SyncUserValidityPeriodsBO buildSyncUserCustomizeValidityPeriodsBO(List<MarketingSyncUserEntity> syncUsers,
                                                                              Map<String, MarketingCustomizeDataValidConfigPO> configMap) {
        SyncUserValidityPeriodsBO validityPeriodsBO = new SyncUserValidityPeriodsBO();
        syncUsers.forEach(syncUser -> {
            String configKey = syncUser.getUserType() + syncUser.getAppletDate() + syncUser.getCusBatch();
            MarketingCustomizeDataValidConfigPO config = configMap.get(configKey);
            if (config != null) {
                PeriodOfValidityBO.Builder builder = PeriodOfValidityBO.custom(
                        Date.from(LocalDate.parse(config.getValidStartDate(), DATE_FORMAT_PATTERN).atStartOfDay(ZoneId.systemDefault()).toInstant()),
                        Date.from(LocalDate.parse(config.getValidEndDate(), DATE_FORMAT_PATTERN).atStartOfDay(ZoneId.systemDefault()).toInstant()));
                validityPeriodsBO.getSyncUsers().add(syncUser);
                validityPeriodsBO.getBuilders().add(builder);
            }
        });
        // 倒序排序
        validityPeriodsBO.getBuilders().sort(Comparator.comparing(b -> b.builder().getEnDate(), Comparator.reverseOrder()));
        validityPeriodsBO.getSyncUsers().sort(Comparator.comparing(MarketingSyncUserEntity::getAppletTime, Comparator.reverseOrder()));
        return validityPeriodsBO;
    }


    public MarketingDataValidConfigEntity getDataValidConfig(String apiCode, String requestDate, Set<String> userType) {
        MarketingDataValidConfigEntity configList = new MarketingDataValidConfigEntity();
        // 返回的数据
        String switchDateStr = switchDateStr(requestDate);

        // apicode有效期配置
        if (ObjectUtil.isEmpty(userType)) {
            configList = marketingDataValidConfigMapper
                    .getMarketingDataValidConfig(apiCode, switchDateStr, null);
        } else {
            configList = marketingDataValidConfigMapper
                    .getMarketingDataValidConfig(apiCode, switchDateStr, userType);
        }

        return configList;
    }

}
