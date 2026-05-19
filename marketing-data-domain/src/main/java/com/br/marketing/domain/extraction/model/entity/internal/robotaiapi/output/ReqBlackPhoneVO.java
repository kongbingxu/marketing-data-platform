package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.output;

import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.RepBlackPhoneDetailVO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.RobotParentVO;
import lombok.Data;

import java.util.List;

@Data
public class ReqBlackPhoneVO extends RobotParentVO {
    private String swiftNumber;
    private List<RepBlackPhoneDetailVO> data;
}
