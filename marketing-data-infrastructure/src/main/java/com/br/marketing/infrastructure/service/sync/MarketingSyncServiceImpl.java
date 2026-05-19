package com.br.marketing.infrastructure.service.sync;

import cn.hutool.core.util.ObjectUtil;
import com.br.common.log.AlertLog;
import com.br.common.util.BrCipherMaker;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.valobj.CellTypeEnum;
import com.br.marketing.domain.marketingsyncuser.service.MarketingSyncService;
import com.br.marketing.infrastructure.db.mapper.MarketingSyncUserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.reflections.Reflections.log;

@Service
public class MarketingSyncServiceImpl implements MarketingSyncService {

    @Resource
    MarketingSyncUserMapper marketingSyncUserMapper;

    @Override
    public Map<String, String> fetchLatestCellForCustNum(String apiCode, Set<String> custNumSet) {
        Map<String, String> custNumToCellMap = new HashMap<>();
        try {
            List<MarketingSyncUserEntity> marketingSyncUserEntityList =
                    marketingSyncUserMapper.getCellLatestByCustNum(apiCode, custNumSet);
            if (ObjectUtil.isEmpty(marketingSyncUserEntityList)) {
                return custNumToCellMap;
            }

            for (MarketingSyncUserEntity entity : marketingSyncUserEntityList) {
                if (custNumSet.contains(entity.getCustNum())) {
                    String decodedCell = BrCipherMaker.getInstance().decode(entity.getCell());
                    custNumToCellMap.put(entity.getCustNum(), decodedCell);
                } else {
                    log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.HENGCHANG_SERVICEERROR.getCode()
                            , "恒昌转化黑名单过滤未获取到上传cell！custNum：" + entity.getCustNum()));
                }
            }
            return custNumToCellMap;

        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.HENGCHANG_SERVICEERROR.getCode()
                    , "恒昌转化黑名单过滤获取上传数据异常！异常日志：" + AlarmSendCodeEnum.EXCEPTION_VALIDITY_PERIOD.getMessage()), e);
        }
        return custNumToCellMap;
    }

    @Override
    public List<MarketingSyncUserEntity> getCellLatestByCustNum(String apiCode, Set<String> custNumSet) {
        return marketingSyncUserMapper.getCellLatestByCustNum(apiCode, custNumSet);
    }

    @Override
    public List<MarketingSyncUserEntity> getCellLatestByCell(String apiCode, Set<String> cellSet, Integer cellType) {
        if (CellTypeEnum.INIT.getValue().equals(cellType)) {
            return marketingSyncUserMapper.getCellLatestByCell(apiCode, cellSet);
        }
        if (CellTypeEnum.MD5.getValue().equals(cellType)) {
            return marketingSyncUserMapper.getCellLatestByCellMd5(apiCode, cellSet);
        }
        if (CellTypeEnum.SHA.getValue().equals(cellType)) {
            return marketingSyncUserMapper.getCellLatestByCellSha(apiCode, cellSet);
        }
        return null;
    }
}
