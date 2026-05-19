package com.br.marketing.infrastructure.service.business.processaction;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * ProcessActionManager
 * @author LiXiang
 * @since 2024-11-12
 */
@Service
@Slf4j
public class ProcessActionManager {

    public Result action(String consumerName, String consumerAction, String content) {
        Result result = new Result().failure();
        if(StringUtils.isEmpty(consumerAction)){
            return result.success();
        }
        switch (consumerAction){
            case "1" :
                actionLog(consumerName, content);
                break;
            case "2" :
                actionDb(consumerName, content);
                break;
            default:
                actionLog(consumerName, content);
        }
        return result.success();
    }

    public Result actionLog(String consumerName, String content) {
        log.warn("consumerName: {}, content: {}", consumerName, content);
        return new Result().success();
    }

    public Result actionDb(String consumerName, String content) {
        // log.warn("consumerName: {}, content: {}", consumerName, content);
        return new Result().success();
    }
}
