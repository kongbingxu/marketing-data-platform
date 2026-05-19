package com.br.marketing.infrastructure.service.validity;

import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @ClassName SyncDataValidityPeriodImpl
 * @Description 有效期
 * @Author kongbx
 * @Date 2024/5/22 19:28
 */
@Service
public class SyncDataValidityPeriodImpl {
    @Autowired
    ApplicationContext applicationContext;

    Map<String, List<SyncDataValidityPeriodService>> map;

    @Autowired
    MarketingCommonConfig marketingCommonConfig;

    @PostConstruct
    void init() {
        Map<String, SyncDataValidityPeriodService> beans = applicationContext.getBeansOfType(SyncDataValidityPeriodService.class);
        this.map = beans.values().stream().collect(Collectors.groupingBy(t -> t.getApiCode()));
    }

    public SyncDataValidityPeriodService getTransferFieldProcessFactory(String apiCode) {
        Map<String, String> transferProcessFieldApiCode = marketingCommonConfig.getSyncDataValidityPeriodApiCode();
        String s = transferProcessFieldApiCode.get(apiCode);
        if (StringUtils.isBlank(s)) {
            s = "Default";
        }
        List<SyncDataValidityPeriodService> transferFieldProcessFactories = this.map.get(s);
        if (transferFieldProcessFactories.size() <= 0) {
            return null;
        }
        return transferFieldProcessFactories.get(0);
    }
}
