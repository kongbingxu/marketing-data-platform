package com.br.marketing.domain.pushexport.strategy;

import com.br.marketing.domain.pushexport.model.entity.push.PushSoleRule;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;

public interface SoleStrategy {

    boolean sole(PushSoleData pushSoleData, PushSoleRule pushSoleRule);

}
