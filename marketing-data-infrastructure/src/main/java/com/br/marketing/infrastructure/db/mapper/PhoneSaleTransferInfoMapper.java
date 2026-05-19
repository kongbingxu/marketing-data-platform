package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.PhoneSaleTransferInfoPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.PhoneSaleTransferInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 电销转化信息 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface PhoneSaleTransferInfoMapper extends BaseMapper<PhoneSaleTransferInfoPO> {
    void insertBatch(@Param("list") List<PhoneSaleTransferInfo> list);

}
