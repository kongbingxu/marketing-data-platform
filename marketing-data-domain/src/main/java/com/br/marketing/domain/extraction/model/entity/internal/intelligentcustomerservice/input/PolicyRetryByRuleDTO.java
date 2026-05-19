package com.br.marketing.domain.extraction.model.entity.internal.intelligentcustomerservice.input;

import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDTO;
import lombok.Data;

import java.util.List;

@Data
public class PolicyRetryByRuleDTO {

    /**
     * 推送数据的id集合
     */
    private List<Long> ids;

    /**
     * 初始数据的infoid
     */
    private Long infoId;

    /**
     * 推送决策参数
     */
    private PushMarketingUserDTO pushMarketingUserDTO;
}
