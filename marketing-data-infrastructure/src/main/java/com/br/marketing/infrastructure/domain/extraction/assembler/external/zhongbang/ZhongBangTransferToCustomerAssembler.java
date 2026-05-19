package com.br.marketing.infrastructure.domain.extraction.assembler.external.zhongbang;

import com.br.common.util.BrCipherMaker;
import com.br.common.util.DateUtils;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import com.br.marketing.domain.validdate.model.entity.PeriodOfValidityBO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description zhongBangTransferToCustomerTransferAssembler
 * @Author
 * @CreateTime 2024-08-19
 */

@Service("zhongBangTransferToCustomerTransferAssembler")
@Slf4j
public class ZhongBangTransferToCustomerAssembler extends AbstractCommonAssembler<MarketingTransferUserEntity, ConversionData> {

    @Override
    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        Result res = new Result();
        Map resMap = new HashMap();
        String sourceDataListName = assembleConfig.getContextItems().get(0);
        List<MarketingTransferUserEntity> dataList = (List<MarketingTransferUserEntity>) assembleContext.get(sourceDataListName);
        if(CollectionUtils.isEmpty(dataList)){
            return res.success().setDate(resMap);
        }

        List<ConversionData> conversionDataList = new ArrayList<>();
        for(MarketingTransferUserEntity entity : dataList){
            ConversionData conversionData = assemble(entity, assembleContext);
            if(conversionData == null ){
                continue;
            }
            conversionDataList.add(conversionData);
        }

        List<String> resultList = assembleConfig.getResultList();
        String resultName = resultList.get(0);
        resMap.put(resultName, conversionDataList);
        return res.success().setDate(resMap);
    }

    public ConversionData assemble(MarketingTransferUserEntity transfer, AssembleContext assembleContext) throws Exception {
        ConversionData conversionData = new ConversionData();
        conversionData.setDataId(transfer.getId().toString());
        conversionData.setCid(transfer.getCid());
        conversionData.setCaseNum(transfer.getCustNum());
        conversionData.setPartnerProcessDate(DateUtils.format(transfer.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        conversionData.setInversionStatus("0");

        // 从assembleContext获取keyToSyncUserMap
        Map<String, SyncUserValidityPeriodsBO> syncUserPeriodMap =
                (Map<String, SyncUserValidityPeriodsBO>) assembleContext.get(ContextItemConstants.KEY_TO_SYNC_USER_MAP);
        SyncUserValidityPeriodsBO bo = syncUserPeriodMap.get(transfer.getCustNum());
        if (bo == null) {
            return null;
        }
        MarketingSyncUserEntity marketingSyncUser = bo.getSyncUsers().get(0);
        conversionData.setPhone(BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
        // 去重参数设置
        conversionData.setInitId(transfer.getId());
        // conversionData.setSoleField(SoleFieldEnum.CELL_SOLE.getValue());
        // conversionData.setSoleType(-1);
        PeriodOfValidityBO periodOfValidityBO = bo.getBuilders().get(0).addDateString().addOfDayTimeStrString().builder();
        conversionData.setExpireBeginDate(periodOfValidityBO.getBeginDateStr());
        conversionData.setExpireEndDate(periodOfValidityBO.getEnDateStr());
        conversionData.setExpireDate(periodOfValidityBO.getEndOfDayTimeStr());
        return conversionData;
    }
}
