package com.br.marketing.domain.pushexport.model.entity.internal.dass.input.ibu;

import com.br.marketing.domain.pushexport.model.entity.InterfaceParams;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.IbuReqDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import lombok.Data;


/**
 * @Description : 调用ibu人工定制接口 入参
 * ---------------------------------
 * @Author : lizhen
 * @Date : Create in 2023/02/15 15:35
 */
@Data
public class IbuAdapDTO extends InterfaceParams {

    /**
     * 调用ibu人工定制接口 入参
     */
    private IbuReqDTO.Datum datum;
    /**
     * 电销扩展表 入参
     */
    private PhoneSaleExtendInfo phoneSaleExtendInfo;
    /**
     * 调用客服转化接口 入参
     */
    private ConversionData conversionData;

    /**
     * 调用渠道
     * @desc a:实时推送 b:周期性推送
     */
    private String pushType;

}
