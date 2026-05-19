package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.CustomerInfoPushLogPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.domain.pushexport.model.entity.CustomerInfoPushLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface CustomerInfoPushLogMapper extends BaseMapper<CustomerInfoPushLogPO> {
    int insertSelective(CustomerInfoPushLog record);

    List<CustomerInfoPushLog> getPushLog(@Param("mId") Long mId, @Param("realStatusList") List<String> realStatusList);

    int updateByPrimaryKeySelective(CustomerInfoPushLog record);


}
