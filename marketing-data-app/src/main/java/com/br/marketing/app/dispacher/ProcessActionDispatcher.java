package com.br.marketing.app.dispacher;

import com.br.marketing.app.dispacher.enums.ProcessStrategyEnum;
import com.br.marketing.app.dispacher.handler.ProcessActionHandler;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProcessActionDispatcher {

    public Result dispatcher(ActionContext actionContext) {
        try {
            String strategyCode = actionContext.getStrategyCode();
            ProcessStrategyEnum processStrategyEnum = ProcessStrategyEnum.findByCode(strategyCode);
            if (processStrategyEnum == null) {
                return new Result().failure();
            }

            String handlerName = processStrategyEnum.getStrategyHandler();
            ProcessActionHandler handler = SpringContextUtil.getBean(handlerName, ProcessActionHandler.class);
            if (handler == null) {
                return new Result().failure();
            }
            Result handleResult = handler.handle(actionContext);
            if(handleResult == null || !handleResult.isSuccess()){
                return new Result().failure();
            }
            return new Result<>().success();
        } catch (Exception e) {
            log.error("dispatcher error");
            return new Result().failure();
        }
    }
}
