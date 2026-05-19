package com.br.marketing.infrastructure.service.mq.idempotent;

import com.br.marketing.common.enums.MqIdempotentTableType;
import com.br.marketing.common.util.DateHelper;
import com.br.marketing.infrastructure.db.mapper.MqIdempotentCommonMapper;
import com.br.marketing.infrastructure.db.mapper.MqIdempotentSpecialMapper;
import com.br.marketing.infrastructure.db.po.MqIdempotentCommonPO;
import com.br.marketing.infrastructure.db.po.MqIdempotentSpecialPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MQ幂等性服务实现
 */
@Service
@Slf4j
public class MqIdempotentServiceImpl implements MqIdempotentService {
    
    @Resource
    private MqIdempotentCommonMapper mqIdempotentCommonMapper;

    @Resource
    private MqIdempotentSpecialMapper mqIdempotentSpecialMapper;

    private static final Integer NOT_DELETED = 0;
    private static final Integer NOT_FINISHED = 0;
    private static final Integer FINISHED = 1;

    @Override
    public Long insertIdempotentRecord(MqIdempotentTableType tableType, Long idempotentKey, String apiCode, String tag) {
        LocalDateTime now = LocalDateTime.now();

        switch (tableType) {
            case COMMON:
                MqIdempotentCommonPO commonRecord = createCommonRecord(idempotentKey, apiCode, tag, now);
                mqIdempotentCommonMapper.insert(commonRecord);
                return commonRecord.getId();
            case SPECIAL:
                MqIdempotentSpecialPO specialRecord = createSpecialRecord(idempotentKey, apiCode, tag, now);
                mqIdempotentSpecialMapper.insert(specialRecord);
                return specialRecord.getId();
            default:
                throw new IllegalArgumentException("不支持的幂等表类型: " + tableType);
        }
    }

    @Override
    public void deleteIdempotentRecordByKey(MqIdempotentTableType tableType, Long idempotentKey) {
        switch (tableType) {
            case COMMON:
                mqIdempotentCommonMapper.deleteByIdempotentKey(idempotentKey);
                break;
            case SPECIAL:
                mqIdempotentSpecialMapper.deleteByIdempotentKey(idempotentKey);
                break;
            default:
                throw new IllegalArgumentException("不支持的幂等表类型: " + tableType);
        }
    }

    @Override
    public void updateApiCode(MqIdempotentTableType tableType, Long recordId, String apiCode) {
        if (!StringUtils.hasText(apiCode)) {
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        switch (tableType) {
            case COMMON:
                MqIdempotentCommonPO commonRecord = new MqIdempotentCommonPO();
                commonRecord.setId(recordId);
                commonRecord.setApiCode(apiCode);
                commonRecord.setUpdateTime(now);
                mqIdempotentCommonMapper.updateById(commonRecord);
                break;
            case SPECIAL:
                MqIdempotentSpecialPO specialRecord = new MqIdempotentSpecialPO();
                specialRecord.setId(recordId);
                specialRecord.setApiCode(apiCode);
                specialRecord.setUpdateTime(now);
                mqIdempotentSpecialMapper.updateById(specialRecord);
                break;
            default:
                throw new IllegalArgumentException("不支持的幂等表类型: " + tableType);
        }
    }

    @Override
    public void updateIsFinished(MqIdempotentTableType tableType, Long recordId) {
        LocalDateTime now = LocalDateTime.now();

        switch (tableType) {
            case COMMON:
                MqIdempotentCommonPO commonRecord = new MqIdempotentCommonPO();
                commonRecord.setId(recordId);
                commonRecord.setIsFinished(FINISHED);
                commonRecord.setUpdateTime(now);
                mqIdempotentCommonMapper.updateById(commonRecord);
                break;
            case SPECIAL:
                MqIdempotentSpecialPO specialRecord = new MqIdempotentSpecialPO();
                specialRecord.setId(recordId);
                specialRecord.setIsFinished(FINISHED);
                specialRecord.setUpdateTime(now);
                mqIdempotentSpecialMapper.updateById(specialRecord);
                break;
            default:
                throw new IllegalArgumentException("不支持的幂等表类型: " + tableType);
        }
    }

    @Override
    public void updateIsFinishedAndApiCode(MqIdempotentTableType tableType, Long recordId, String apiCode) {
        LocalDateTime now = LocalDateTime.now();

        switch (tableType) {
            case COMMON:
                MqIdempotentCommonPO commonRecord = new MqIdempotentCommonPO();
                commonRecord.setId(recordId);
                commonRecord.setIsFinished(FINISHED);
                commonRecord.setApiCode(apiCode); // 如果apiCode为null，则更新为null
                commonRecord.setUpdateTime(now);
                mqIdempotentCommonMapper.updateById(commonRecord);
                break;
            case SPECIAL:
                MqIdempotentSpecialPO specialRecord = new MqIdempotentSpecialPO();
                specialRecord.setId(recordId);
                specialRecord.setIsFinished(FINISHED);
                specialRecord.setApiCode(apiCode); // 如果apiCode为null，则更新为null
                specialRecord.setUpdateTime(now);
                mqIdempotentSpecialMapper.updateById(specialRecord);
                break;
            default:
                throw new IllegalArgumentException("不支持的幂等表类型: " + tableType);
        }
    }

    /**
     * 创建通用表记录
     */
    private MqIdempotentCommonPO createCommonRecord(Long idempotentKey, String apiCode, String tag, LocalDateTime now) {
        MqIdempotentCommonPO record = new MqIdempotentCommonPO();
        record.setIdempotentKey(idempotentKey);
        record.setApiCode(apiCode);
        record.setTag(tag);
        record.setIsDeleted(NOT_DELETED);
        record.setIsFinished(NOT_FINISHED); // 初始化业务未完成
        String yyyyMMdd = LocalDate.now().format(DateTimeFormatter.ofPattern(DateHelper.SHORT_DATE_FORMAT));
        record.setCreateDate(Integer.valueOf(yyyyMMdd));
        record.setCreateTime(now);
        record.setUpdateTime(now);
        return record;
    }
    
    /**
     * 创建特殊表记录
     */
    private MqIdempotentSpecialPO createSpecialRecord(Long idempotentKey, String apiCode, String tag, LocalDateTime now) {
        MqIdempotentSpecialPO record = new MqIdempotentSpecialPO();
        record.setIdempotentKey(idempotentKey);
        record.setApiCode(apiCode);
        record.setTag(tag);
        record.setIsDeleted(NOT_DELETED);
        record.setIsFinished(NOT_FINISHED); // 初始化业务未完成
        String yyyyMMdd = LocalDate.now().format(DateTimeFormatter.ofPattern(DateHelper.SHORT_DATE_FORMAT));
        record.setCreateDate(Integer.valueOf(yyyyMMdd));
        record.setCreateTime(now);
        record.setUpdateTime(now);
        return record;
    }

    @Override
    public IdempotentRecordInfo selectByIdempotentKey(MqIdempotentTableType tableType, Long idempotentKey) {
        return switch (tableType) {
            case COMMON -> mqIdempotentCommonMapper.selectByIdempotentKey(idempotentKey);
            case SPECIAL -> mqIdempotentSpecialMapper.selectByIdempotentKey(idempotentKey);
        };
    }
}

