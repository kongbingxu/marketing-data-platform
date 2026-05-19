package com.br.marketing.datanexus.controller;

import com.br.marketing.infrastructure.db.mapper.MarketingSyncMapper;
import com.br.marketing.infrastructure.db.po.MarketingSyncPO;
import com.br.marketing.infrastructure.service.redis.RedisClient;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncUserRepository;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import com.ice.core.utils.JacksonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
public class TestController {

    Logger log = LoggerFactory.getLogger(TestController.class);

    @Autowired
    IMarketingSyncUserRepository iMarketingSyncService;

    @Resource
    MarketingSyncMapper marketingSyncMapper;

    @RequestMapping("/")
    String home() {
        return "Hello World!";
    }

    @RequestMapping(value = "/uploadToDx", method = RequestMethod.GET)
    public String uploadToDx() {
        IcePack pack = new IcePack();
        pack.setScene("上传数据推送电销");
        IceRoam roam = new IceRoam();
        pack.setRoam(roam);
        Ice.syncProcess(pack);
        return JacksonUtils.toJsonString(roam);
    }

    @RequestMapping(value = "/uploadTest", method = RequestMethod.GET)
    public String uploadTest() {
        IcePack pack = new IcePack();
        pack.setScene("kbx_test");
        IceRoam roam = new IceRoam();
        roam.put("id","5735999");
        roam.put("pageNo",1);
        roam.put("pageSize",10);
        pack.setRoam(roam);
        Ice.syncProcess(pack);
        return JacksonUtils.toJsonString(roam);
    }

    @GetMapping("/testDyTable")
    public String testDyTable(){
        if (log.isInfoEnabled()) {
            log.info("哈哈哈123");
        }

//        List<MarketingSyncUserEntity> marketingSyncs = iMarketingSyncService.getMarketingSyncs();
//        return marketingSyncs.toString();
        return "111";
    }




    @GetMapping("/testDyMapperTable")
    public String testDyMapperTable(){
        List<MarketingSyncPO> marketingSyncs = marketingSyncMapper.getUsers();
        return marketingSyncs.toString();
    }

    @Autowired
    RedisClient redisClient;

    @GetMapping("testRedis")
    public String testRedis(){
        String key = "jm:test:haha";
        redisClient.set(key,"123");
        String s = redisClient.get(key);
        redisClient.del(key);
        return key+": "+s;
    }
}
