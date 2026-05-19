package com.br.marketing.app.service.transferDataDeal.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.common.encryption.BrCipherMaker;
import com.br.common.encryption.Sha256Util;
import com.br.marketing.app.service.transferDataDeal.MergeFieldService;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingsyncuser.service.MarketingSyncService;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author guangxiu.li
 * @date 2025/2/18
 * @description
 */
@Slf4j
@Service
public class MergeFieldServiceImpl implements MergeFieldService {

    public static final Set<String> FILTER_KEY_SET = new HashSet<>(Arrays.asList("id", "reserveField1", "reserveField2", "createTime"
            , "updateTime", "createTimeZone", "updateTimeZone", "emergencyNameOriginal"));
    public static final Set<String> THREE_KEY_SET = new HashSet<>(Arrays.asList("idCard", "name", "cell"));

    public static final String SSS = ":000";

    @Resource
    MarketingSyncService marketingSyncService;

    @Override
    public Map<Long, DataValidSimpleUserEntity> transferSimpleValidUser(List<MarketingTransferUserEntity> transferList,
                                                                          List<MarketingSyncUserEntity> syncUserList) {
        if (CollectionUtils.isEmpty(transferList)) {
            return new ConcurrentHashMap<>();
        }

        if (CollectionUtils.isEmpty(syncUserList)) {
            String apiCode = transferList.get(0).getApiCode();
            Set<String> custNums = transferList.stream().map(t -> t.getCustNum()).collect(Collectors.toSet());
            syncUserList = marketingSyncService.getCellLatestByCustNum(apiCode, custNums);
            if (CollectionUtils.isEmpty(syncUserList)) {
                log.warn("syncUserList is empty apiCode:{}", apiCode);
                return new ConcurrentHashMap<>();
            }
        }
        Map<Long, DataValidSimpleUserEntity> res = new HashMap<>();
        Map<String, MarketingSyncUserEntity> syncUserMap = syncUserList.stream()
                .collect(Collectors.toMap(MarketingSyncUserEntity::getCustNum, Function.identity(), (a, b) -> a));

        for (MarketingTransferUserEntity transferUser : transferList) {
            String custNum = transferUser.getCustNum();
            MarketingSyncUserEntity marketingSyncUserEntity = syncUserMap.get(custNum);

            if (marketingSyncUserEntity == null) {
                continue;
            }

            DataValidSimpleUserEntity dataValidSimpleUserEntity = new DataValidSimpleUserEntity();
            BeanUtils.copyProperties(marketingSyncUserEntity, dataValidSimpleUserEntity);

            String decodeCell = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getCell());
            dataValidSimpleUserEntity.setCellExposed(decodeCell);
            dataValidSimpleUserEntity.setCellMd5(DigestUtils.md5DigestAsHex(decodeCell.getBytes()));
            dataValidSimpleUserEntity.setCellSha256(Sha256Util.getSHA256Encrypt(decodeCell));
            JSONObject jsonObject = new JSONObject();
            formatSSSTransfer(transferUser);
            mergeUploadAndTransfer(jsonObject, transferUser, marketingSyncUserEntity);
            dataValidSimpleUserEntity.setVarDto(jsonObject);
            res.put(transferUser.getId(), dataValidSimpleUserEntity);
        }

        return res;
    }


    public void mergeUploadAndTransfer(JSONObject result, MarketingTransferUserEntity transfer, MarketingSyncUserEntity syncUser) {
        try {
            JSONObject transferObject = (JSONObject) JSON.toJSON(transfer);
            JSONObject syncUserObject = (JSONObject) JSON.toJSON(syncUser);
            if (null != transferObject && !transferObject.isEmpty()) {
                mergeJSONObject(result, transferObject);
                mergeReserveField1(result, transferObject);
            }
            if (null != syncUserObject && !syncUserObject.isEmpty()) {
                formatMarketingSyncUserEntity(syncUserObject);
                mergeReserveField1(result, syncUserObject);
                mergeJSONObject(result, syncUserObject);
            }
        } catch (Exception e) {
            log.warn("transfer and MarketingSyncUserEntity merge error,transfer:{}--MarketingSyncUserEntity:{}--"
                    , JSON.toJSONString(transfer), JSON.toJSONString(syncUser), e);
        }
    }

    private void mergeReserveField1(JSONObject result, JSONObject jsonObject) {
        JSONObject reserveField1 = jsonObject.getJSONObject("reserveField1");
        if (null != reserveField1 && !reserveField1.isEmpty()) {
            for (Map.Entry<String, Object> reserveField1Entry : reserveField1.entrySet()) {
                String field1Key = reserveField1Entry.getKey();
                Object field1Value = reserveField1Entry.getValue();
                if (null != result.get(field1Key)) {
                    if (null != field1Value && StringUtils.isNotBlank(field1Value.toString())) {
                        result.put(field1Key, field1Value);
                    }
                } else {
                    result.put(field1Key, field1Value);
                }
            }
        }
    }

    private void mergeJSONObject(JSONObject result, JSONObject jsonObject) {
        for (Map.Entry<String, Object> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!FILTER_KEY_SET.contains(key)) {
                if (THREE_KEY_SET.contains(key) && null != value) {
                    String decode = BrCipherMaker.getInstance().decode(value.toString());
                    result.put(key, decode);
                } else {
                    if (null != result.get(key)) {
                        if (null != value && StringUtils.isNotBlank(value.toString())) {
                            result.put(key, value);
                        }
                    } else {
                        result.put(key, value);
                    }
                }
            }
        }
    }

    public void formatSSSTransfer(MarketingTransferUserEntity transfer) {
        if (StringUtils.isNotBlank(transfer.getRegisterTime())) {
            transfer.setRegisterTime(transfer.getRegisterTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getLoginTime())) {
            transfer.setLoginTime(transfer.getLoginTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getApplyDt())) {
            transfer.setApplyDt(transfer.getApplyDt().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getApplyTime())) {
            transfer.setApplyTime(transfer.getApplyTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getRefuseTime())) {
            transfer.setRefuseTime(transfer.getRefuseTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getAuditTime())) {
            transfer.setAuditTime(transfer.getAuditTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getLentTime())) {
            transfer.setLentTime(transfer.getLentTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getSettleTime())) {
            transfer.setSettleTime(transfer.getSettleTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getTransformTime())) {
            transfer.setTransformTime(transfer.getTransformTime().replace(SSS, ""));
        }
        if (StringUtils.isNotBlank(transfer.getInsertTime())) {
            transfer.setInsertTime(transfer.getInsertTime().replace(SSS, ""));
        }
    }

    public static JSONObject formatMarketingSyncUserEntity(JSONObject jsonObject) {
        if (jsonObject == null || jsonObject.isEmpty()) {
            return jsonObject;
        }
        if (StringUtils.isNotBlank(jsonObject.getString("registerDate"))) {
            jsonObject.put("registerDate", formatStringDate(jsonObject.getString("registerDate")));
        }
        if (StringUtils.isNotBlank(jsonObject.getString("appletDate"))) {
            jsonObject.put("appletDate", formatStringDate(jsonObject.getString("appletDate")));
        }
        if (StringUtils.isNotBlank(jsonObject.getString("appletTime"))) {
            jsonObject.put("appletTime", formatLocalDateTime(jsonObject.getString("appletTime")));
        }
        if (StringUtils.isNotBlank(jsonObject.getString("taskTime"))) {
            jsonObject.put("taskTime", formatLocalDateTime(jsonObject.getString("taskTime")));
        }
        return jsonObject;
    }

    private static String formatStringDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return "";
        }

        if (dateStr.matches("\\d{4}/\\d{2}/\\d{2}")) {
            return dateStr.replace("/", "-");
        } else if (dateStr.matches("\\d{8}")) {
            return dateStr.substring(0, 4) + "-" + dateStr.substring(4, 6) + "-" + dateStr.substring(6, 8);
        }
        return dateStr;
    }

    private static String formatLocalDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.isEmpty()) {
            return "";
        }

        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try {
            if (dateTimeStr.contains("T")) {
                LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                return dateTime.format(outputFormatter);
            }

            LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return dateTime.format(outputFormatter);
        } catch (Exception e) {
            return dateTimeStr;
        }
    }


}