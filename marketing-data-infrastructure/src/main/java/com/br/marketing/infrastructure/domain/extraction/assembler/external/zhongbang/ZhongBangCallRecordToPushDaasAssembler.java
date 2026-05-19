package com.br.marketing.infrastructure.domain.extraction.assembler.external.zhongbang;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.common.util.BrCipherMaker;
import com.br.common.util.DateUtils;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.SoleFieldEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.component.assembler.AbstractCommonAssembler;
import com.br.marketing.domain.extraction.model.entity.config.AssembleConfig;
import com.br.marketing.domain.extraction.model.entity.context.AssembleContext;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.service.SyncDataValidityPeriodService;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.PhoneSaleExtendInfo;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.transfer.DistributeSourceTypeEnum;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportAdapSoleDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.DassSingleImportDataDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.dass.input.userdata.RealTimeUserDataSoleDTO;
import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.ConversionData;
import com.br.marketing.domain.validdate.model.entity.PeriodOfValidityBO;
import com.br.marketing.infrastructure.db.bo.CallRecordBO;
import com.br.marketing.infrastructure.db.bo.DaasAndConversionData;
import com.br.marketing.infrastructure.db.mapper.MarketingTransferSyncMapper;
import com.br.marketing.infrastructure.db.po.MarketingTransferSyncPO;
import com.br.marketing.infrastructure.service.TableCreateServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * @Description zhongBangTransferToCustomerTransferAssembler
 * @Author
 * @CreateTime
 */

@Service("zhongBangCallRecordToPushDaasAssembler")
@Slf4j
public class ZhongBangCallRecordToPushDaasAssembler extends AbstractCommonAssembler<MarketingTransferUserEntity, DaasAndConversionData> {

    @Resource
    private SyncDataValidityPeriodService syncDataValidityPeriodService;

    @Resource
    private MarketingTransferSyncMapper marketingTransferSyncUserMapper;

    @Resource
    private TableCreateServiceImpl tableCreateService;

    @Override
    public Result assemble(AssembleConfig assembleConfig, AssembleContext assembleContext) throws Exception {
        Result res = new Result();
        Map resMap = new HashMap();
        // TODO 暂定先取第1个参数，作为待组装的元数据
        String sourceDataListName = assembleConfig.getContextItems().get(0);
        List<CallRecordBO> callRecordBoList = (List<CallRecordBO>) assembleContext.get(sourceDataListName);
        if(CollectionUtils.isEmpty(callRecordBoList)){
            return res.success().setDate(resMap);
        }

        CallRecordBO callRecordBO = callRecordBoList.get(0);

        String apiCode = String.valueOf(assembleContext.get(ContextItemConstants.API_CODE));
        String tCid = tableCreateService.getTcId(apiCode);

        String caseNum = callRecordBO.getCaseNum();
        Set<String> caseNumSet = new HashSet<>();
        caseNumSet.add(caseNum);

        // marketingTransferSyncUserList
        List<MarketingTransferSyncPO> marketingTransferSyncUserList = marketingTransferSyncUserMapper.getTransferByCustNumOrderDatatikv_(tCid, new ArrayList<>(caseNumSet));
        if(CollectionUtils.isEmpty(marketingTransferSyncUserList)){
            return res.success().setDate(resMap);
        }
        MarketingTransferSyncPO transferSyncUser = marketingTransferSyncUserList.get(0);

        // custNumToSyncUserMap
        Map<String, SyncUserValidityPeriodsBO> custNumToSyncUserMap = syncDataValidityPeriodService.getValidityPeriodsByCustNum(caseNumSet, apiCode, new Date());
        if(CollectionUtils.isEmpty(custNumToSyncUserMap)){
            return res.success().setDate(resMap);
        }
        SyncUserValidityPeriodsBO uploadUserValidityPeriodsBO = custNumToSyncUserMap.get(callRecordBO.getCaseNum());

        // DaasAndConversionData
        DaasAndConversionData dataDTO = new DaasAndConversionData();
        dataDTO.setConversionData(handleConversionData(callRecordBO, uploadUserValidityPeriodsBO));
        dataDTO.setRealTimeUserDataSoleDTO(handleRealTimeUserData(callRecordBO, uploadUserValidityPeriodsBO, transferSyncUser));

        // realTimeUserDataSoleDTOList and conversionDataList
        List<RealTimeUserDataSoleDTO> realTimeUserDataSoleDTOList = new ArrayList<>();
        realTimeUserDataSoleDTOList.add(dataDTO.getRealTimeUserDataSoleDTO());
        List<ConversionData> conversionDataList = new ArrayList<>();
        conversionDataList.add(dataDTO.getConversionData());

        List<String> resultList = assembleConfig.getResultList();
        resMap.put(resultList.get(0), realTimeUserDataSoleDTOList);
        resMap.put(resultList.get(1), conversionDataList);
        return res.success().setDate(resMap);
    }

    private RealTimeUserDataSoleDTO handleRealTimeUserData(CallRecordBO dto, SyncUserValidityPeriodsBO userValidityPeriodsBO
            , MarketingTransferSyncPO transferSyncUser) {
        MarketingSyncUserEntity marketingSyncUser = userValidityPeriodsBO.getSyncUsers().get(0);

        RealTimeUserDataSoleDTO realTimeUserDataSoleDTO = new RealTimeUserDataSoleDTO();
        realTimeUserDataSoleDTO.setDassSingleImportAdapDTO(handlerDaasSingleData(marketingSyncUser, transferSyncUser));

        realTimeUserDataSoleDTO.setDistributeSourceTypeEnum(DistributeSourceTypeEnum.CALL_RECORD);

        realTimeUserDataSoleDTO.setPhoneSaleExtendInfo(handlerPhoneSaleInfo(dto, marketingSyncUser));

        realTimeUserDataSoleDTO.setSoleField(SoleFieldEnum.CELL_SOLE.getValue());
        realTimeUserDataSoleDTO.setSoleType(1);

        return realTimeUserDataSoleDTO;

    }

    private DassSingleImportAdapSoleDTO handlerDaasSingleData(MarketingSyncUserEntity syncUser
            , MarketingTransferSyncPO transferSyncUser) {
        DassSingleImportAdapSoleDTO dassSingleImportAdapSoleDTO = new DassSingleImportAdapSoleDTO();
        DassSingleImportDataDTO dassSingleImportDataDTO = new DassSingleImportDataDTO();
        String reserveField1 = syncUser.getReserveField1();
        dassSingleImportDataDTO.setName("1");
        if (org.springframework.util.StringUtils.hasText(reserveField1)) {
            JSONObject jsonObject = JSON.parseObject(reserveField1);
            String firstName = jsonObject.getString("firstName");
            if (StringUtils.isNotEmpty(firstName)) {
                dassSingleImportDataDTO.setName(firstName.replaceAll("\\*", ""));
            }
        }
        String idCard = BrCipherMaker.getInstance().decode(syncUser.getIdCard());
        if (org.apache.commons.lang3.StringUtils.isNotBlank(idCard)) {
            dassSingleImportDataDTO.setGender(StringUtils.getGenderByIdCard(idCard));
        }
        String cell = BrCipherMaker.getInstance().decode(syncUser.getCell());
        //传输明文
        dassSingleImportDataDTO.setPhone(cell);
        dassSingleImportDataDTO.setOrgname("zhongbang");
        dassSingleImportDataDTO.setUid(syncUser.getCustNum());
        dassSingleImportDataDTO.setUserType("1");
        if (transferSyncUser != null) {
            dassSingleImportDataDTO.setRegisterTime(replaceZero(transferSyncUser.getRegisterTime(),""));
            dassSingleImportDataDTO.setLoginTime(replaceZero(transferSyncUser.getLoginTime(), ""));
            dassSingleImportDataDTO.setAuditTime(replaceZero(transferSyncUser.getAuditTime(), ""));
            dassSingleImportDataDTO.setAuditAmount(transferSyncUser.getAuditAmount());
        }
        dassSingleImportDataDTO.setSource("33");
        dassSingleImportAdapSoleDTO.setDassSingleImportDataDTO(dassSingleImportDataDTO);
        return dassSingleImportAdapSoleDTO;

    }

    private ConversionData handleConversionData(CallRecordBO dto, SyncUserValidityPeriodsBO userValidityPeriodsBO) {
        MarketingSyncUserEntity marketingSyncUser = userValidityPeriodsBO.getSyncUsers().get(0);
        ConversionData conversionData = new ConversionData();
        conversionData.setDataId(dto.getId().toString());
        conversionData.setCid(dto.getCid().toString());
        conversionData.setCaseNum(dto.getCaseNum());
        conversionData.setPartnerProcessDate(DateUtils.format(marketingSyncUser.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
        conversionData.setInversionStatus("0");
        conversionData.setPhone(BrCipherMaker.getInstance().decode(marketingSyncUser.getCell()));
        // 去重参数设置
        conversionData.setInitId(dto.getId());
        //conversionData.setSoleField(SoleFieldEnum.CELL_SOLE.getValue());
        // conversionData.setSoleType(-1);
        PeriodOfValidityBO periodOfValidityBO = userValidityPeriodsBO.getBuilders().get(0)
                .addDateString().addOfDayTimeStrString().builder();
        conversionData.setExpireBeginDate(periodOfValidityBO.getBeginDateStr());
        conversionData.setExpireEndDate(periodOfValidityBO.getEnDateStr());
        conversionData.setExpireDate(periodOfValidityBO.getEndOfDayTimeStr());
        conversionData.setDistributeSourceTypeEnum(DistributeSourceTypeEnum.CALL_RECORD);
        return conversionData;

    }

    private PhoneSaleExtendInfo handlerPhoneSaleInfo(CallRecordBO dto, MarketingSyncUserEntity marketingSyncUser) {
        PhoneSaleExtendInfo phoneSaleExtendInfo = new PhoneSaleExtendInfo();
        phoneSaleExtendInfo.setApiCode(dto.getApiCode());
        phoneSaleExtendInfo.setCustNum(dto.getCaseNum());
        phoneSaleExtendInfo.setUserType(dto.getUserType());
        phoneSaleExtendInfo.setAppletDate(dto.getCreateTime().toInstant().atZone(ZoneId.systemDefault())
                .toLocalDate().format(DateTimeFormatter.ISO_LOCAL_DATE));
        phoneSaleExtendInfo.setAppletTime(dto.getCreateTime().toInstant().atZone(ZoneId.systemDefault())
                .toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        phoneSaleExtendInfo.setTaskId(marketingSyncUser.getCusBatch());
        phoneSaleExtendInfo.setStatus(dto.getDetail().getIntentionGrade().toLowerCase());
        phoneSaleExtendInfo.setPStatus(1);
        phoneSaleExtendInfo.setCreateTime(new Date());
        phoneSaleExtendInfo.setPushDxTime(new Date());
        phoneSaleExtendInfo.setSourceId(dto.getId());
        phoneSaleExtendInfo.setCell(marketingSyncUser.getCell());
        phoneSaleExtendInfo.setGroupNo(1);
        phoneSaleExtendInfo.setDxUserType("1");
        return phoneSaleExtendInfo;
    }

    private String replaceZero(String s1, String s2) {
        return org.apache.commons.lang3.StringUtils.isBlank(s1) ? (org.apache.commons.lang3.StringUtils.isBlank(s2) ? s2 : s2.replace(":000", ""))
                : s1.replace(":000", "");
    }

    @Override
    public DaasAndConversionData assemble(MarketingTransferUserEntity assembleSourceData, AssembleContext assembleContext) throws Exception {
        return null;
    }
}
