package com.br.marketing.app.service.mqfactadapt.entity;

import com.br.marketing.domain.rulescene.model.dto.MrpMqFact;
import lombok.Data;

@Data
public class MqFactAdapt {

    private String apiCode;

    private String requestId;

    private Long id;

    private MrpMqFact mrpMqFact;
}
