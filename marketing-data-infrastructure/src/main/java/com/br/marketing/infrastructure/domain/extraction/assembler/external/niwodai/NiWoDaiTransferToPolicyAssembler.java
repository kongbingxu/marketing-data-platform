package com.br.marketing.infrastructure.domain.extraction.assembler.external.niwodai;

import com.alibaba.fastjson.JSONObject;
import com.br.common.util.BrCipherMaker;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.ScoreThreeKeyEncryptEnum;
import com.br.marketing.common.enums.SoleFieldEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.pushexport.model.entity.internal.intelligentcustomerservice.input.PushMarketingUserDetailByRuleDTO;
import com.br.marketing.infrastructure.service.encrypt.EncryptManager;
import com.br.marketing.infrastructure.service.speedconfig.MarketingCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description niWoDaiTransferToCustomerAssembler
 * @Author
 * @CreateTime
 */

@Service("niWoDaiTransferToPolicyAssembler")
@Slf4j
public class NiWoDaiTransferToPolicyAssembler extends AbstractCommonAssembler<MarketingTransferUserEntity, PushMarketingUserDetailByRuleDTO> {

    @Resource
    private MarketingCommonConfig marketingCommonConfig;

    @Resource
    private EncryptManager encryptManager;

    @Override
    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        Result res = new Result();
        Map resMap = new HashMap();
        String sourceDataListName = assembleConfig.getContextItems().get(0);
        List<MarketingTransferUserEntity> sourceDataList = (List<MarketingTransferUserEntity>) assembleContext.get(sourceDataListName);
        if(CollectionUtils.isEmpty(sourceDataList)){
            return res.success().setDate(resMap);
        }

        List<PushMarketingUserDetailByRuleDTO> assembleDataList = new ArrayList<>();
        for(MarketingTransferUserEntity sourceData : sourceDataList){
            PushMarketingUserDetailByRuleDTO assembleData = assemble(sourceData, assembleContext);
            if(assembleData == null ){
                continue;
            }
            assembleDataList.add(assembleData);
        }

        List<String> resultList = assembleConfig.getResultList();
        String resultName = resultList.get(0);
        resMap.put(resultName, assembleDataList);
        return res.success().setDate(resMap);
    }

    public PushMarketingUserDetailByRuleDTO assemble(MarketingTransferUserEntity transfer, AssembleContext assembleContext) throws Exception {
        JSONObject jsonObject = JSONObject.parseObject(transfer.getReserveField1());
        String status;
        if (("1".equals(jsonObject.getString("A"))) && ("0".equals(jsonObject.getString("B"))) && ("0".equals(jsonObject.getString("C")))) {
            status = "a";
        } else {
            status = "b";
        }
        HashMap<String, Integer> pushCellEncPolicy = marketingCommonConfig.getPushCellEncPolicy();
        Integer encType = ScoreThreeKeyEncryptEnum.md5.getValue();
        String apiCode = String.valueOf(assembleContext.get("apiCode"));
        if (pushCellEncPolicy != null && pushCellEncPolicy.get(apiCode) != null) {
            encType = pushCellEncPolicy.get(apiCode);
        }
        PushMarketingUserDetailByRuleDTO pushMarketingUserDetailByRuleDTO = new PushMarketingUserDetailByRuleDTO();
        pushMarketingUserDetailByRuleDTO.setInitId(transfer.getId());
        pushMarketingUserDetailByRuleDTO.setCaseNumber(transfer.getCustNum());
        Map<String, SyncUserValidityPeriodsBO> syncUserValidityPeriodMap = (Map<String, SyncUserValidityPeriodsBO>) assembleContext.get(ContextItemConstants.KEY_TO_SYNC_USER_MAP);

        SyncUserValidityPeriodsBO bo = syncUserValidityPeriodMap.get(transfer.getCustNum());
        MarketingSyncUserEntity marketingSyncUser = bo.getSyncUsers().get(0);
        String phone = encryptManager.encrypt3k(encType, BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
        pushMarketingUserDetailByRuleDTO.setPhone(phone);
        pushMarketingUserDetailByRuleDTO.setCell(BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
        JSONObject varDto = new JSONObject();
        varDto.put("userType", transfer.getUserType());
        varDto.put("status", status);
        pushMarketingUserDetailByRuleDTO.setBatchNumber(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "_" + status + "_" + marketingCommonConfig.getNiWoDaiPushPolicyTargetApiCode());
        pushMarketingUserDetailByRuleDTO.setVariables(varDto);
        pushMarketingUserDetailByRuleDTO.setStrategyCode("");
        //去重参数设置
        pushMarketingUserDetailByRuleDTO.setSoleField(SoleFieldEnum.CELL_SOLE.getValue());
        pushMarketingUserDetailByRuleDTO.setStatus(status);
        return pushMarketingUserDetailByRuleDTO;
    }
}
