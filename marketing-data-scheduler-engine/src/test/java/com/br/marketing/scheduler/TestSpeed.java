package com.br.marketing.scheduler;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataSchedulerEngineMain.class)
@Slf4j
public class TestSpeed {

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private MarketingCommonConfig marketingCommonConfig;

    @Test
    public void test01() {
        Map<String, String> mrpTestMap = mrpCommonConfig.getMrpInnerSftpConfig();
        log.warn(JSONObject.toJSONString(mrpTestMap));

        Map<String, List<String>> biReportStepConfig = marketingCommonConfig.getBiReportStepConfig();
        log.warn(JSONObject.toJSONString(biReportStepConfig));
    }

}
