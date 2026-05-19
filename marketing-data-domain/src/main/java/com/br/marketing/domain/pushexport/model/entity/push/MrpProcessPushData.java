package com.br.marketing.domain.pushexport.model.entity.push;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 *
 */
@Data
public class MrpProcessPushData implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private String traceId;
    private String processResult;
    private String extend;
    private Integer deleteFlag;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
