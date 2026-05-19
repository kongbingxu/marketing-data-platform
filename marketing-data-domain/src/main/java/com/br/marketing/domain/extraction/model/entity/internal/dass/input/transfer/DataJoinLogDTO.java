package com.br.marketing.domain.extraction.model.entity.internal.dass.input.transfer;

import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DataDistributeDetailLog;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DataJoinLogDTO extends DataDistributeDetailLog {
    private Integer dataCode;
    private String dataMd5;
}
