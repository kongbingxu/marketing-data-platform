package com.br.marketing.infrastructure.service.mq.idempotent;


import com.br.marketing.common.enums.MqIdempotentTableType;

/**
 * MQ幂等性服务接口
 */
public interface MqIdempotentService {
    
    /**
     * 插入幂等记录
     * @param tableType 表类型
     * @param idempotentKey 幂等键
     * @param apiCode 客户编号
     * @param tag MQ消息标签
     * @return 幂等记录ID
     */
    Long insertIdempotentRecord(MqIdempotentTableType tableType, Long idempotentKey, String apiCode, String tag);

    /**
     * 根据幂等键删除幂等记录（物理删除）
     * @param tableType 表类型
     * @param idempotentKey 幂等键
     */
    void deleteIdempotentRecordByKey(MqIdempotentTableType tableType, Long idempotentKey);
    
    /**
     * 更新apiCode
     * @param tableType 表类型
     * @param recordId 记录ID
     * @param apiCode 客户编号
     */
    void updateApiCode(MqIdempotentTableType tableType, Long recordId, String apiCode);

    /**
     * 更新isFinished标记业务已完成
     * @param tableType 表类型
     * @param recordId 记录ID
     */
    void updateIsFinished(MqIdempotentTableType tableType, Long recordId);

    /**
     * 同时更新isFinished和apiCode（用一个SQL完成）
     * @param tableType 表类型
     * @param recordId 记录ID
     * @param apiCode 客户编号（可为null，如果为null则更新为null）
     */
    void updateIsFinishedAndApiCode(MqIdempotentTableType tableType, Long recordId, String apiCode);

    /**
     * 根据幂等键查询幂等记录
     * @param tableType 表类型
     * @param idempotentKey 幂等键
     * @return 幂等记录信息（包含id、apiCode和isFinished），如果不存在返回null
     */
    IdempotentRecordInfo selectByIdempotentKey(MqIdempotentTableType tableType, Long idempotentKey);
}

