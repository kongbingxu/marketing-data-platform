package com.br.marketing.app.dispacher.handler;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;

public interface ProcessActionHandler {

    Result handle(ActionContext actionContext);
}