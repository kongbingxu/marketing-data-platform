package com.br.marketing.scheduler.controller;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.app.factory.ProcessFactory;
import com.br.marketing.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *
 */
@RestController
@RequestMapping("/process")
@Slf4j
public class ProcessController {

    private static final String TITLE = "【ProcessController】";

    private static final String SECRET_KEY = "1F19F6DB119313145671B05219BD5CDCCE3BC";

    @Resource
    private ProcessFactory processFactory;

    @GetMapping({"/processByScene"})
    public String processByScene(@RequestParam("scene") String scene, @RequestParam("secret") String secret) {
        Result result = new Result().failure();
        try {
            if(!SECRET_KEY.equals(secret)){
                result.setMessage("require secret");
                return JSONObject.toJSONString(result);
            }
            result = processFactory.processByScene(scene);
        } catch (Exception e) {
            log.error(TITLE+"processByScene error", e);
            return JSONObject.toJSONString(result);
        }
        return JSONObject.toJSONString(result);
    }

    @GetMapping({"/processByIceId"})
    public String processByIceId(@RequestParam("iceId") Long iceId, @RequestParam("secret") String secret) {
        Result result = new Result().failure();
        try {
            if(!SECRET_KEY.equals(secret)){
                result.setMessage("require secret");
                return JSONObject.toJSONString(result);
            }
            result = processFactory.processByIceId(iceId);
        } catch (Exception e) {
            log.error(TITLE+"processByScene error", e);
            return JSONObject.toJSONString(result);
        }
        return JSONObject.toJSONString(result);
    }
}
