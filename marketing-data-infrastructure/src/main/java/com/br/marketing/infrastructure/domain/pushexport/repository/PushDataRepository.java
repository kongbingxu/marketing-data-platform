package com.br.marketing.infrastructure.domain.pushexport.repository;

import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.domain.pushexport.model.entity.push.MrpProcessPushData;
import com.br.marketing.domain.pushexport.repository.IPushDataRepository;
import com.br.marketing.infrastructure.db.mapper.MrpProcessPushDataMapper;
import com.br.marketing.infrastructure.db.po.MrpProcessPushDataPO;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 *
 */
@Repository
public class PushDataRepository implements IPushDataRepository {

    @Resource
    private MrpProcessPushDataMapper mrpProcessPushDataMapper;

    public int savePushData(MrpProcessPushData entity){
        MrpProcessPushDataPO po = OrikaBeanMapperUtil.map(entity, MrpProcessPushDataPO.class);
        return mrpProcessPushDataMapper.insert(po);
    }

}
