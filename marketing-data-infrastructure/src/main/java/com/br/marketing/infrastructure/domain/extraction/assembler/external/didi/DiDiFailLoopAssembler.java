package com.br.marketing.infrastructure.domain.extraction.assembler.external.didi;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import com.br.marketing.infrastructure.db.mapper.DidiCallRecordMapper;
import com.br.marketing.infrastructure.db.mapper.DidiDataMapper;
import com.br.marketing.infrastructure.db.po.DidiCallRecordPO;
import com.br.marketing.infrastructure.db.po.DidiDataPO;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonLoopAssembler;
import com.br.marketing.domain.extraction.model.entity.AssembleData;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.domain.pushexport.model.entity.external.didi.DidiData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description diDiFailAssembler
 * @Author
 * @CreateTime 2024-04-09
 */

@Service("diDiFailAssembler")
@Slf4j
public class DiDiFailLoopAssembler extends AbstractCommonLoopAssembler {

    @Resource
    private DidiDataMapper didiDataMapper;

    @Resource
    private DidiCallRecordMapper didiCallRecordMapper;

    @Override
    public Result<List<DidiDataPO>> getSourceDataList(AssembleContext assembleContext) throws Exception {
        LambdaQueryWrapper<DidiDataPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(DidiDataPO::getLocalId, "")
                .eq(DidiDataPO::getStatus, 2)
                .eq(DidiDataPO::getPushStatus, 1)
                .eq(DidiDataPO::getPushDate, "")
                .orderByAsc(DidiDataPO::getId);
        List<DidiDataPO> didiDataList = didiDataMapper.selectList(wrapper);

        if(didiDataList.size()>0){
            return new Result<>().setCode(ResultCode.FAIL.getValue());
        }
        return new Result<>().setCode(ResultCode.SUCCESS.getValue()).setDate(didiDataList);
    }

    @Override
    public boolean isNeedAssemble(Object sourceData, AssembleConfig assembleDataConfig, AssembleContext assembleContext) throws Exception {
        DidiDataPO didiData = (DidiDataPO) sourceData;
        Long localId = didiData.getLocalId();
        String apiCode = didiData.getApiCode();
        String pushDate = didiData.getPushDate();
        Integer intDate = Integer.valueOf(pushDate.replace("-", ""));
        List<DidiDataPO> originAssembleDataList = (List<DidiDataPO>) assembleContext.get("originAssembleDataList");
        if(CollectionUtils.isEmpty(originAssembleDataList)){
            return false;
        }

        Set<String> cellSets = originAssembleDataList.stream().map(t -> t.getCell()).collect(Collectors.toSet());

        LambdaQueryWrapper<DidiCallRecordPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(DidiCallRecordPO::getStatus, 1)
                .eq(DidiCallRecordPO::getApiCode, apiCode)
                .eq(DidiCallRecordPO::getCreateDate, intDate)
                .in(DidiCallRecordPO::getCell, cellSets);
        List<DidiCallRecordPO> didiCallRecordPOList = didiCallRecordMapper.selectList(wrapper);
        Set<String> collect = didiCallRecordPOList.stream().map(t -> t.getCustNum()).collect(Collectors.toSet());

        boolean isUpload = collect.contains(didiData.getCell());
        if(isUpload){
            return false;
        }
        return true;
    }

    @Override
    public AssembleData assemble(Object sourceData, AssembleContext assembleContext) throws Exception {
        AssembleData assembleData = OrikaBeanMapperUtil.map(sourceData, AssembleData.class);
        return assembleData;
    }

    @Override
    public String label() {
        return "diDiAssembler";
    }

    @Override
    public List transferToPushDataList(List assembleDataList) {
        List<DidiData> didiDataList= OrikaBeanMapperUtil.mapAsList(assembleDataList, DidiData.class);
        return didiDataList;
    }
}
