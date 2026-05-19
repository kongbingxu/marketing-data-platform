package com.br.marketing.infrastructure.db.repository;

import com.br.marketing.infrastructure.db.mapper.CallRecordMapper;
import com.br.marketing.infrastructure.db.po.CallRecordPO;
import com.br.marketing.domain.call.model.entity.CallDetailsEntity;
import com.br.marketing.domain.call.repository.ICallDetailsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;

/**
 * @ClassName CallDetailsRepository
 * @Description TODO
 * @Author kongbx
 * @Date 2024/5/14 20:14
 */
@Repository
public class CallDetailsRepository implements ICallDetailsRepository {

    @Resource
    CallRecordMapper callRecordMapper;

    @Override
    public CallDetailsEntity getCallDetailsById(Long id) {

        CallRecordPO callRecordPO = callRecordMapper.selectById(id);

        if (callRecordPO == null) {
            return null;
        }

        CallDetailsEntity callDetailsEntity = new CallDetailsEntity();
        BeanUtils.copyProperties(callRecordPO, callDetailsEntity);

        return callDetailsEntity;
    }
}
