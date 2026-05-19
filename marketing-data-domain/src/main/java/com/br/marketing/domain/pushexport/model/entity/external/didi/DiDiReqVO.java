package com.br.marketing.domain.pushexport.model.entity.external.didi;

import com.br.marketing.domain.pushexport.model.entity.push.PushOutData;
import lombok.Data;

/**
 * @Description SmsReqDTO
 * @Author hong.chen
 * @CreateTime 2023/04/23
 */
@Data
public class DiDiReqVO extends PushOutData {
    // md5手机号
    private String custMobileMd5;

    // 媒体名称
    // bairong/bairongA
    private String mediaName;

}
