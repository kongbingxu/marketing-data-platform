package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.output;

import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.RepQueryBlackPhoneDetailVO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.RobotParentVO;
import lombok.Data;

@Data
public class RepQueryBlackPhoneVO extends RobotParentVO {

    private String swiftNumber;

    private String accessNumber;

    private RepQueryBlackPhoneDetailVO data;


}
