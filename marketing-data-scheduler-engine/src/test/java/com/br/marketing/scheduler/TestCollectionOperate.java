package com.br.marketing.scheduler;

import com.br.marketing.domain.extraction.model.entity.config.DataCollectionCalculateConfig;
import com.br.marketing.infrastructure.service.business.report.collect.DataCollectionCalculator;
import lombok.extern.slf4j.Slf4j;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataSchedulerEngineMain.class)
@Slf4j
public class TestCollectionOperate {

    public static void main(String[] args) throws Exception {
        Map<String, Object> context = new HashMap<>();
        DataCollectionCalculateConfig config = new DataCollectionCalculateConfig();

        List<Map<String, Object>> collection1 = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Map<String, Object> map = new HashMap<>();
            map.put("key1", i+1);
            collection1.add(map);
        }

        List<Map<String, Object>> collection2 = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Map<String, Object> map = new HashMap<>();
            map.put("key1", i*2);
            collection2.add(map);
        }

        List<String> contextItems = new ArrayList<>();
        contextItems.add("collection1");
        contextItems.add("collection2");

        context.put("collection1", collection1);
        context.put("collection2", collection2);

        config.setContextItems(contextItems);
        config.setExpression("collection1.key1 + collection2.key1");
        config.setItemName("key3");
        config.setResultName("res");

        DataCollectionCalculator calculator = new DataCollectionCalculator();
        List<Map<String, Object>> calculate = calculator.calculate(context, config);
        log.warn(calculate.toString());
    }


}
