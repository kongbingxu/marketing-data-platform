package com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DataJoinLogDTO extends DataDistributeDetailLog {
    private Integer dataCode;
    private String dataMd5;
}
