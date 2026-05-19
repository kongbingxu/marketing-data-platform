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
@RequestMapping("/expression")
@Slf4j
public class ExpressionFlowController {

    @RequestMapping(value = "/filter", method = RequestMethod.GET)
    public String filter() {
        log.warn("filter");
        IcePack pack = new IcePack();
        pack.setScene("expressionTest");
        IceRoam roam = new IceRoam();
        roam.put("apiCode", "7410994");
        roam.put("requestId", "ad8b18c29e1d11eebd4a98fa9b8cb178");
        pack.setRoam(roam);
        Ice.syncProcess(pack);
        return JSONObject.toJSONString(roam);
    }
}
