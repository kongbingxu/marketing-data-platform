package com.br.marketing.infrastructure.domain.extraction.assembler.external.zhongbang;

import com.br.common.util.BrCipherMaker;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.BlackDetailDTO;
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

@Service("zhongBangTransferToCustomerBlackAssembler")
@Slf4j
public class ZhongBangToCustomerBlackAssembler extends AbstractCommonAssembler<MarketingTransferUserEntity, BlackDetailDTO> {

    @Override
    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        Result res = new Result();
        Map resMap = new HashMap();
        String sourceDataListName = assembleConfig.getContextItems().get(0);
        List<MarketingTransferUserEntity> dataList = (List<MarketingTransferUserEntity>) assembleContext.get(sourceDataListName);
        if(CollectionUtils.isEmpty(dataList)){
            return res.success().setDate(resMap);
        }

        List<BlackDetailDTO> blackList = new ArrayList<>();
        for(MarketingTransferUserEntity entity : dataList){
            BlackDetailDTO blackData = assemble(entity, assembleContext);
            if(blackData == null ){
                continue;
            }
            blackList.add(blackData);
        }

        List<String> resultList = assembleConfig.getResultList();
        String resultName = resultList.get(0);
        resMap.put(resultName, blackList);
        return res.success().setDate(resMap);
    }

    public BlackDetailDTO assemble(MarketingTransferUserEntity transfer, AssembleContext assembleContext) throws Exception {
        // 转化接口isBlack=1的custNum取有效期内的上传接口的cell
        Map<String, SyncUserValidityPeriodsBO> syncUserPeriodMap =
                (Map<String, SyncUserValidityPeriodsBO>) assembleContext.get(ContextItemConstants.KEY_TO_SYNC_USER_MAP);

        SyncUserValidityPeriodsBO bo = syncUserPeriodMap.get(transfer.getCustNum());
        MarketingSyncUserEntity marketingSyncUser = bo.getSyncUsers().get(0);

        BlackDetailDTO blackDetailDTO = new BlackDetailDTO();
        blackDetailDTO.setDataId(String.valueOf(transfer.getId()));
        blackDetailDTO.setPhone(BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
        return blackDetailDTO;
    }
}
