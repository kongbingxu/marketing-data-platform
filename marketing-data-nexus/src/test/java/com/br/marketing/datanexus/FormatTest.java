package com.br.marketing.datanexus;

import cn.hutool.core.util.NumberUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.math.BigDecimal;

@RunWith(SpringJUnit4ClassRunner.class)
public class FormatTest {

    @Test
    public void test() {
        double v = new BigDecimal("1.5551").doubleValue();
        System.out.println(v);
        String content1 = NumberUtil.decimalFormat(",###.00", new BigDecimal("1.555").doubleValue());
        String content2 = NumberUtil.decimalFormat(",###.00", new BigDecimal("1.5551").doubleValue());
        String content3 = NumberUtil.decimalFormat(",###.00", new BigDecimal("1.554").doubleValue());
        String s = NumberUtil.decimalFormat("#0.00%", new BigDecimal(String.valueOf("1.555551")));
        System.out.println(content1);
        System.out.println(content2);
        System.out.println(content3);
        System.out.println(s);
    }


}
