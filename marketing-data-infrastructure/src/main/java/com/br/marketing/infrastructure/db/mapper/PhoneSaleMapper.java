package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.PhoneSalePO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.DassImportDataDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 电销表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface PhoneSaleMapper extends BaseMapper<PhoneSalePO> {
    List<DassImportDataDTO> getPushDassData(@Param("localId") Long localId, @Param("dataId") Long dataId);

}
