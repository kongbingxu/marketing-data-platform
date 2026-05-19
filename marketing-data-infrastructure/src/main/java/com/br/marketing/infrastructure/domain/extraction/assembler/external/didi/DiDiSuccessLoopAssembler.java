package com.br.marketing.infrastructure.domain.extraction.assembler.external.didi;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.infrastructure.db.mapper.DidiCallRecordMapper;
import com.br.marketing.infrastructure.db.po.DidiCallRecordPO;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonLoopAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @Description diDiSuccessAssembler
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("diDiSuccessAssembler")
@Slf4j
public class DiDiSuccessLoopAssembler extends AbstractCommonLoopAssembler<DidiCallRecordPO, DidiCallRecordPO, DidiCallRecordPO> {

    @Resource
    private DidiCallRecordMapper didiCallRecordMapper;

    @Resource
    private SyncDataValidityPeriodService transferDataValidityPeriodService;

    @Override
    public Result<List<DidiCallRecordPO>> getSourceDataList(AssembleContext assembleContext) throws Exception {
        LambdaQueryWrapper<DidiCallRecordPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(DidiCallRecordPO::getCreateDate, 20240416)
                .eq(DidiCallRecordPO::getStatus, 1)
                .orderByAsc(DidiCallRecordPO::getId)
                .last("limit 2000");
        List<DidiCallRecordPO> didiCallRecordList = didiCallRecordMapper.selectList(wrapper);
        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(didiCallRecordList);
    }

    @Override
    public boolean isNeedAssemble(DidiCallRecordPO sourceData, AssembleConfig assembleDataConfig, AssembleContext assembleContext) throws Exception {
        // TODO 判断有效期
        Map<String, SyncUserValidityPeriodsBO> validityPeriodsBOMap = transferDataValidityPeriodService
                .getValidityPeriodsByCustNum(Collections.singleton(sourceData.getCustNum()), sourceData.getApiCode(), null);
        SyncUserValidityPeriodsBO bo = validityPeriodsBOMap.get(sourceData.getCustNum());
        if(bo == null){
            return false;
        }
        return true;
    }

    @Override
    public DidiCallRecordPO assemble(DidiCallRecordPO sourceData, AssembleContext assembleContext) throws Exception {
        return sourceData;
    }

    @Override
    public String label() {
        return "diDiSuccessAssembler";
    }

    @Override
    public List transferToPushDataList(List<DidiCallRecordPO> assembleDataList) {
        return assembleDataList;
    }
}
