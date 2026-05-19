package com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata;

import com.br.marketing.domain.pushexport.model.entity.InterfaceParams;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import lombok.Data;

/**
 * 实时推送用户名单 接口入参
 *
 * @author lizhen
 * @dateTime 2022/3/17 13:36
 */

@Data
public class RealTimeUserDataDTO extends InterfaceParams {

    /**
     * 调用Dass 入参
     */
    private DassSingleImportAdapDTO dassSingleImportAdapDTO;

    /**
     * 插入b_phone_sale_extend_info表入参
     */
    private PhoneSaleExtendInfo phoneSaleExtendInfo;

}
