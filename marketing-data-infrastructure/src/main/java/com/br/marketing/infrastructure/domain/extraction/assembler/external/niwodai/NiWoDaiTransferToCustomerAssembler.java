package com.br.marketing.infrastructure.domain.extraction.assembler.external.niwodai;

import com.alibaba.fastjson.JSON;
import com.br.common.util.BrCipherMaker;
import com.br.common.util.DateUtils;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.SoleFieldEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.DateHelper;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.TransferSyncUserToRobotAiVO;
import com.br.marketing.domain.validdate.model.entity.PeriodOfValidityBO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * @Description niWoDaiTransferToCustomerAssembler
 * @Author
 * @CreateTime
 */

@Service("niWoDaiTransferToCustomerAssembler")
@Slf4j
public class NiWoDaiTransferToCustomerAssembler extends AbstractCommonAssembler<Map<String, Object>, ConversionData> {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(
            DateHelper.LINE_DATE_COLON_TIME_FORMAT);

    @Override
    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        Result res = new Result();
        Map resMap = new HashMap();
        String sourceDataListName = assembleConfig.getContextItems().get(0);
        List<Map<String, Object>> sourceDataList = (List<Map<String, Object>>) assembleContext.get(sourceDataListName);
        if(CollectionUtils.isEmpty(sourceDataList)){
            return res.success().setDate(resMap);
        }

        List<ConversionData> conversionDataList = new ArrayList<>();
        for(Map<String, Object> sourceData : sourceDataList){
            ConversionData conversionData = assemble(sourceData, assembleContext);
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

    public ConversionData assemble(Map<String, Object> sourceData, AssembleContext assembleContext) throws Exception {
        ConversionData conversionData = new ConversionData();
        conversionData.setDataId(String.valueOf(sourceData.get("id")));
        conversionData.setCid(String.valueOf(sourceData.get("cid")));
        conversionData.setCaseNum(String.valueOf(sourceData.get("custNum")));
        conversionData.setGroupType(String.valueOf(sourceData.get("UserType")));
        Date createTime = (Date) sourceData.get("createTime");

        String partnerProcessDate = ObjectUtils.isEmpty(createTime) ? LocalDateTime.now().format(DATE_TIME_FORMATTER): DateUtils.format(createTime, DateHelper.LINE_DATE_COLON_TIME_FORMAT);
        conversionData.setPartnerProcessDate(partnerProcessDate);
        conversionData.setInversionStatus(String.valueOf(sourceData.get("inversionStatus")));
        Map<String, SyncUserValidityPeriodsBO> syncUserValidityPeriodMap = (Map<String, SyncUserValidityPeriodsBO>) assembleContext.get(ContextItemConstants.KEY_TO_SYNC_USER_MAP);
        SyncUserValidityPeriodsBO bo = syncUserValidityPeriodMap.get(String.valueOf(sourceData.get("custNum")));
        MarketingSyncUserEntity marketingSyncUser = bo.getSyncUsers().get(0);
        PeriodOfValidityBO.Builder builder = bo.getBuilders().get(0);
        conversionData.setPhone(BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
        PeriodOfValidityBO periodOfValidityBO = builder.addDateString().addOfDayTimeStrString().builder();
        // 有效期设置
        conversionData.setExpireDate(periodOfValidityBO.getEndOfDayTimeStr());
        TransferSyncUserToRobotAiVO vo = new TransferSyncUserToRobotAiVO();
        BeanUtils.copyProperties(sourceData, vo);
        conversionData.setInversionInfo(JSON.toJSONString(vo));
        // 去重参数设置
        conversionData.setInitId(Long.valueOf(String.valueOf(sourceData.get("id"))));
        conversionData.setSoleField(SoleFieldEnum.CELL_SOLE.getValue());
        conversionData.setSoleType(-1);
        conversionData.setExpireBeginDate(periodOfValidityBO.getBeginDateStr());
        conversionData.setExpireEndDate(periodOfValidityBO.getEnDateStr());
        return conversionData;
    }
}
