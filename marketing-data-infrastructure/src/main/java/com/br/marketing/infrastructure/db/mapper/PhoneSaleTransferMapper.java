package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.PhoneSaleTransferPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DassTransferDataDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 电销转化表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface PhoneSaleTransferMapper extends BaseMapper<PhoneSaleTransferPO> {
    List<DassTransferDataDTO> getPushDassTransferData(@Param("localId") Long localId, @Param("dataId")  Long dataId);

}
