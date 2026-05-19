package com.br.marketing.datanexus.controller;

import com.alibaba.fastjson.JSONObject;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import com.ice.core.utils.JacksonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/didi")
@Slf4j
public class DidiController {

    @RequestMapping(value = "/didiSuccess", method = RequestMethod.GET)
    public String didiSuccess() {
        log.warn("didiSuccess");
        IcePack pack = new IcePack();
        pack.setScene("didiSuccess");
        IceRoam roam = new IceRoam();
        roam.put("key1", "value1");
        pack.setRoam(roam);
        Ice.syncProcess(pack);
        return JSONObject.toJSONString(roam);
    }
}
