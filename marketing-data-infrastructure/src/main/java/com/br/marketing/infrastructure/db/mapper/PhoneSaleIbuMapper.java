package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.PhoneSaleIbuPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * ibu定制 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface PhoneSaleIbuMapper extends BaseMapper<PhoneSaleIbuPO> {
    List<PhoneSaleIbuPO> getPushDassTransferData(@Param("localId") Long localId, @Param("dataId")  Long dataId);


}
