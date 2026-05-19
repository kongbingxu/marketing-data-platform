package com.br.marketing.infrastructure.db.bo;

import com.br.marketing.domain.pushexport.model.entity.InterfaceParams;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.RealTimeUserDataSoleDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 电销数据与外呼数据
 *
 * @author Guo Zeqiang
 * @dateTime 2023-08-24 16:08
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DaasAndConversionData extends InterfaceParams {
    /**
     * 2023-08-24 16:12
     * 实时推送用户名单 对应单条接口
     */
    private RealTimeUserDataSoleDTO realTimeUserDataSoleDTO;

    /**
     * 2023-08-24 16:12
     * 客服转化
     */
    private ConversionData conversionData;
}
