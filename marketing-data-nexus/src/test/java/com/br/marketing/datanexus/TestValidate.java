package com.br.marketing.datanexus;

import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.domain.extraction.model.entity.config.CommonDynamicInsertMktBiConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
@Slf4j
public class TestValidate {

    @Autowired
    private ConditionFactory conditionFactory;

    @Test
    public void test01() throws ParamsCheckException {
        String contidion = "{\"contextItems\":[],\"tableName\":\"b_test_rule\",\"fieldList\":[{\"request_time\":\"request_time\"},{\"cus_num\":\"cus_num\"}]}";
        CommonDynamicInsertMktBiConfig config = conditionFactory.applyAndValidate(contidion, CommonDynamicInsertMktBiConfig.class);
    }
}
