package com.br.marketing.app.rule.result;

import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamResult;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class PushCommonResult extends BaseLeafRoamResult {

    @Override
    protected boolean doRoamResult(IceRoam roam) {
        log.warn("推送结果：" + roam.toString());
        return false;
    }
}
