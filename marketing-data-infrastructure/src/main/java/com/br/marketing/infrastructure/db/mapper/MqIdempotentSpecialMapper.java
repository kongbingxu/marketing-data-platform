package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.MqIdempotentSpecialPO;
import com.br.marketing.infrastructure.service.mq.idempotent.IdempotentRecordInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * MQ消息消费幂等-特殊表(处理规则中心和mrp服务消息) Mapper 接口
 * </p>
 *
 * @author DEFAULT
 * @since 2025-12-11
 */
public interface MqIdempotentSpecialMapper extends BaseMapper<MqIdempotentSpecialPO> {

    /**
     * 根据幂等键删除记录
     * @param idempotentKey 幂等键
     * @return 删除的记录数
     */
    int deleteByIdempotentKey(@Param("idempotentKey") Long idempotentKey);

    /**
     * 根据幂等键查询记录
     * @param idempotentKey 幂等键
     * @return 幂等记录信息（包含id和apiCode），如果不存在返回null
     */
    IdempotentRecordInfo selectByIdempotentKey(@Param("idempotentKey") Long idempotentKey);

}
