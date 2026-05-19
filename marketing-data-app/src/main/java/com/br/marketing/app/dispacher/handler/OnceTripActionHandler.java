package com.br.marketing.app.dispacher.handler;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import com.ice.core.Ice;
import com.ice.core.context.IcePack;
import com.ice.core.context.IceRoam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class OnceTripActionHandler implements ProcessActionHandler{

    public Result handle(ActionContext actionContext) {
        Result result = new Result().failure();
        try {
            String traceId = actionContext.getTraceId();
            String content = actionContext.getContent();
            Map<String, Object> contentMap = JSONObject.parseObject(content, Map.class);
            String scene = actionContext.getScene();

            IceRoam roam = new IceRoam();
            roam.put(RomaContextConstants.TRACE_ID, traceId);
            roam.put(RomaContextConstants.CONTENT, contentMap);

            IcePack pack = new IcePack();
            pack.setScene(scene);
            pack.setRoam(roam);

            Ice.syncProcess(pack);
            return result.success();
        } catch (Exception e) {
            log.error("handle error", e);
            return result.failure();
        }
    }
}
