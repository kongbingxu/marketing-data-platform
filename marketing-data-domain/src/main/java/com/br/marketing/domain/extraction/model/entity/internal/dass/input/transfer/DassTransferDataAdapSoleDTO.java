package com.br.marketing.domain.extraction.model.entity.internal.dass.input.transfer;

import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DassAssembleTransferDataSoleDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DataDistributeLogBase;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.InterfaceHandlerEnum;
import lombok.Data;

import java.util.List;

/**
 * 调电销推转化数据入参 数据组合
 *
 * @author zeqiang.guo
 * @dateTime 2023/08/23 17:13
 */
@Data
public class DassTransferDataAdapSoleDTO extends DataDistributeLogBase<DassAssembleTransferDataSoleDTO> {

    private List<PhoneSaleExtendInfo> phoneSaleExtendInfoList;

    private Long transferInfoId;

    private InterfaceHandlerEnum interfaceHandlerEnum;


}
