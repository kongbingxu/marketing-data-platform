package com.br.marketing.datanexus;

import com.br.marketing.infrastructure.dingding.service.DingDingAlertService;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import javax.annotation.Resource;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
@Slf4j
public class TestDingDing {

    @Autowired
    RedisClient redisClient;

    @Resource
    private DingDingAlertService dingDingAlertService;

    @Test
    public void testAlert() {
        String title = "MRP测试";
        String text =
                "#### MRP测试\n"+
                "##### traceId: TRC00000001\n" +
                "![screenshot](https://gd-hbimg.huaban.com/3b1ca4094b3cc3d8e43c6975921807f2c8bdfcd250d1c7-FcLDXE_fw240webp)\n" +
                "> ###### static: item, size, 10\n"+
                "> ###### static: item, size, 7 \n"+
                "> ###### static: item, size, 2 \n"+
                "";
        dingDingAlertService.sendAlert(title, text);
    }

    @Test
    public void testAlert02() {
        String title = "MRP测试";
        String text = "#### 杭州天气 @150XXXXXXXX \n > 9度，西北风1级，空气良89，相对温度73%\n > ![screenshot](https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png)\n > ###### 10点20分发布 [天气](https://www.dingtalk.com) \n";
        dingDingAlertService.sendAlert(title, text);
    }

    @Test
    public void testAlert03() {
        String title = "MRP测试";
        String text =""
                +"##### 【MRP 流程链路追踪】\n"
                +"######  TraceId: ${traceId} \n"
                +"> ###### 【"+71+"】【"+"JudgeExpressionFlow"+"】 \n > ###### flowResult："+"SUCCESS"+", flowExtendInfo:" +"成功"+"\n"
                +"> ###### 【"+72+"】【"+"MarketingTransferUserFlow"+"】 \n > ###### flowResult："+"SUCCESS"+", flowExtendInfo:" +"成功"+"\n"
                +"> ###### 【"+72+"】【"+"AcquireValidityPeriodFlow"+"】 \n > ###### flowResult："+"SUCCESS"+", flowExtendInfo:" +"成功"+"\n"
                +"> ###### 【"+72+"】【"+"FilterExpressionFlow"+"】 \n > ###### flowResult："+"SUCCESS"+", flowExtendInfo:" +"成功"+"\n"
                +"> ###### 【"+73+"】【"+"PushExportFlow"+"】 \n > ###### flowResult："+"SUCCESS"+", flowExtendInfo:" +"成功"+"\n"
                +"";
        dingDingAlertService.sendAlert(title, text);
    }




}
