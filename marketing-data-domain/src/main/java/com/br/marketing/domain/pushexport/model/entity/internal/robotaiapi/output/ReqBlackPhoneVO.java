package com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output;

import lombok.Data;

import java.util.List;

@Data
public class ReqBlackPhoneVO extends RobotParentVO {
    private String swiftNumber;
    private List<RepBlackPhoneDetailVO> data;
}
