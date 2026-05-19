package com.br.marketing.datanexus;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.googlecode.aviator.AviatorEvaluator;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
@Slf4j
public class TestAviatorEvaluator {

    @Test
    public void test(){
        List sourceList = new ArrayList();

        MarketingTransferUserEntity entity1= new MarketingTransferUserEntity();
        entity1.setReserveField1("{\"availableAmount\":\"1901\",\"rate\":\"1\",\"raiseLimiType\":\"1\",\"registerChannel\":\"\",\"recommendType\":\"学历\",\"transformType\":\"0\",\"raiseLimiSuccess\":\"3\",\"applyLoan\":\"1\"}");
        sourceList.add(entity1);

        MarketingTransferUserEntity entity2= new MarketingTransferUserEntity();
        entity2.setReserveField1("{\"availableAmount\":\"1902\",\"rate\":\"1\",\"raiseLimiType\":\"1\",\"registerChannel\":\"\",\"recommendType\":\"学历\",\"transformType\":\"1\",\"raiseLimiSuccess\":\"3\",\"applyLoan\":\"1\"}");
        sourceList.add(entity2);

        MarketingTransferUserEntity entity3= new MarketingTransferUserEntity();
        entity3.setReserveField1(null);
        sourceList.add(entity3);

        String expression = "stringUtilsAvFunction.isEmpty(reserveField1) || (!stringUtilsAvFunction.isEmpty(reserveField1) && !(jsonAv.extraStr(reserveField1, 'transformType') == '1'))";

        List filteredList = new ArrayList();
        Iterator iterator = sourceList.iterator();
        while (iterator.hasNext()){
            Object sourceData = iterator.next();
            Boolean execute = (Boolean) AviatorEvaluator.execute(expression, BeanMap.create(sourceData));
            if (execute) {
                filteredList.add(sourceData);
            }
        }
        log.warn("result: "+JSONObject.toJSONString(filteredList));
    }

    @Test
    public void testExpression(){
        List sourceList = new ArrayList();

        MarketingTransferUserEntity entity1= new MarketingTransferUserEntity();
        entity1.setIfLogin("1");
        entity1.setLoginTime("2024-08-13 19:00:00");
        sourceList.add(entity1);

        MarketingTransferUserEntity entity2= new MarketingTransferUserEntity();
        entity2.setIfLogin("1");
        entity2.setLoginTime("2024-08-13 19:00:00");
        sourceList.add(entity2);

        String expression= "ifLogin=='1' && dateHelperAv.compareLocalDate(dateHelperAv.strToLocalDate(loginTime),dateHelperAv.getLocalDate(-1))==0";
        String expression1= "dateHelperAv.compareLocalDate(dateHelperAv.strToLocalDate(loginTime),dateHelperAv.getLocalDate(-1))==0";

        List filteredList = new ArrayList();
        Iterator iterator = sourceList.iterator();
        while (iterator.hasNext()){
            Object sourceData = iterator.next();
            Map sourceMap;
            if(!(sourceData instanceof Map)) {
                sourceMap = BeanMap.create(sourceData);
            }else {
                sourceMap = (Map) sourceData;
            }
            Boolean execute1 = (Boolean) AviatorEvaluator.execute(expression1, sourceMap);
            Boolean execute = (Boolean) AviatorEvaluator.execute(expression, sourceMap);
            if (execute) {
                filteredList.add(sourceData);
            }
        }
    }

}
