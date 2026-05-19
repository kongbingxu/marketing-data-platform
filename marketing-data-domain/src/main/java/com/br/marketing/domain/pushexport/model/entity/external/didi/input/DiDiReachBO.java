package com.br.marketing.domain.pushexport.model.entity.external.didi.input;

import com.br.marketing.domain.pushexport.model.entity.external.didi.DiDiReqVO;
import lombok.Data;

/**
 * 触达组合
 *
 * @author 华强
 * @dateTime 2023/07/23
 */
@Data
public class DiDiReachBO {

    /**
     * 2023-08-08 14:43
     * 显示
     */
    private DiDiReqVO diDiReqVO;

    /**
     * 2023-08-08 14:43
     * 请求
     */
    private DiDiReachRequestTO diDiReachRequestTO;

}
