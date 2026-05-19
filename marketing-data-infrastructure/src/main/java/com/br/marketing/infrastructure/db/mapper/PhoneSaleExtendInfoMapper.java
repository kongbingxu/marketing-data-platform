package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.PhoneSaleExtendInfoPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 电销扩展表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface PhoneSaleExtendInfoMapper extends BaseMapper<PhoneSaleExtendInfoPO> {
    int updateByPrimaryKeySelective(PhoneSaleExtendInfo record);

    /**
     * 批量更新
     * @param set
     */
    void updateBatch(@Param("set") Set<String> set);

    int insertSelective(PhoneSaleExtendInfo record);

    /**
     * 批量插入
     * @param list
     */
    void saveBatch(@Param("list") List<PhoneSaleExtendInfo> list);


}
