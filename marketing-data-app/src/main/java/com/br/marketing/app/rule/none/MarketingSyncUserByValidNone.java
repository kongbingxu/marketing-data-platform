package com.br.marketing.app.rule.none;

import com.br.marketing.domain.marketingsyncuser.model.dto.UserValidDTO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.repository.IMarketingSyncUserRepository;
import com.br.marketing.domain.validdate.model.entity.DataValidEntity;
import com.br.marketing.domain.validdate.repository.IDataValidRepository;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamNone;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Data
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class MarketingSyncUserByValidNone extends BaseLeafRoamNone {

    @Resource
    @IceIgnore
    IMarketingSyncUserRepository iMarketingSyncUserRepository;

    @Resource
    @IceIgnore
    IDataValidRepository iDataValidRepository;

    @Override
    protected void doRoamNone(IceRoam roam) {
        UserValidDTO userValidDTO = new UserValidDTO();
        String apiCode = (String) roam.get("apiCode");
        List<String> custNums = (List<String>) roam.get("custNums");
        List<HashMap<String, String>> dateList = new ArrayList<>();
        userValidDTO.setApiCode(apiCode);
        userValidDTO.setCustNums(custNums);
        userValidDTO.setAppletUserTypeList(dateList);
        if (custNums.isEmpty()) {
            return;
        }
        List<DataValidEntity> dataValidToday = iDataValidRepository.getDataValidToday(apiCode);
        for (DataValidEntity dataValidEntity : dataValidToday) {
            HashMap<String, String> dateUserType = new HashMap<>();
            dateUserType.put("appletDate", dataValidEntity.getAppletDate());
            dateUserType.put("userType", dataValidEntity.getUserType());
            dateList.add(dateUserType);
        }

        List<MarketingSyncUserEntity> marketingSyncs = iMarketingSyncUserRepository.getMarketingSyncs(userValidDTO);
        roam.put("marketingSyncUserList", marketingSyncs);
    }
}
