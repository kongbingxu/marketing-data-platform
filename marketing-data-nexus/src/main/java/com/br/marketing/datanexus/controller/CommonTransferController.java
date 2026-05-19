package com.br.marketing.datanexus.controller;

import com.alibaba.fastjson.JSONObject;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/common")
@Slf4j
public class CommonTransferController {

    @RequestMapping(value = "/commonTransfer", method = RequestMethod.GET)
    public String commonTransfer() {
        log.warn("commonTransfer");
        IcePack pack = new IcePack();
        pack.setScene("commonTransfer");
        IceRoam roam = new IceRoam();
        roam.put("apiCode", "7410994");
        pack.setRoam(roam);
        Ice.syncProcess(pack);
        return JSONObject.toJSONString(roam);
    }
}
