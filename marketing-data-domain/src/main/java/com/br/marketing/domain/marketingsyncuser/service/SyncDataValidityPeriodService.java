package com.br.marketing.domain.marketingsyncuser.service;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.br.common.encryption.Sha256Util;
import com.br.common.util.BrCipherMaker;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.DataValidSimpleUserEntity;
import com.br.marketing.domain.marketingsyncuser.model.aggregate.SyncUserValidityPeriodsBO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.domain.validdate.model.entity.PeriodOfValidityBO;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author GuangChao.Zhang
 * @version 1.0
 * @date 2023/3/14 14:49
 */
public interface SyncDataValidityPeriodService {

    /**
     * apiCode
     * @return
     */
    String getApiCode();

    /**
     * 根据custNum获取多组有效期期范围 Tips：仅支持新版有效期规则，有效期配置valid_start_date和valid_end_date字段都非空
     *
     * @param custNumSet     custNum集合
     * @param apiCode        apiCode
     * @param requestDateObj 日期
     * @return {@link Map }<{@link String }, {@link SyncUserValidityPeriodsBO }>
     * @author senyang.zheng
     * @date 2023/10/07
     */
    Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCustNum(Set<String> custNumSet, String apiCode, Object requestDateObj);


    /**
     * 根据上传数据custNum+userType获取多组有效期范围 Tips：仅支持新版有效期规则，有效期配置valid_start_date和valid_end_date字段都非空
     *
     * @param custNumSet     custNum集合
     * @param userType       场景
     * @param apiCode        apiCode
     * @param requestDateObj 日期
     * @return {@link Map }<{@link String }, {@link SyncUserValidityPeriodsBO }>
     * @author senyang.zheng
     * @date 2023/12/08
     */
    Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCustNumAndUserType(Set<String> custNumSet,
                                                                                  String userType,
                                                                                  String apiCode,
                                                                                  Object requestDateObj);

    /**
     * 新版本 获取场景有效期的原始数据（上传数据）
     * @author Allen·lee
     * @date 2024/10/18 14:46
     * @param transferSyncUserList
     * @param apiCode
     */
    Map<String, Map<String, SyncUserValidityPeriodsBO>> newCustomerSyncUserValidityPeriodAndUserType(
            List<MarketingTransferUserEntity> transferSyncUserList, String apiCode, String requestDateObj);


    /**
     * 根据上传数据cell+userType获取多组有效期范围 Tips：仅支持新版有效期规则，有效期配置valid_start_date和valid_end_date字段都非空
     *
     * @param cellSet        cell集合
     * @param userType       场景
     * @param apiCode        apiCode
     * @param requestDateObj 日期
     * @return {@link Map }<{@link String }, {@link SyncUserValidityPeriodsBO }>
     * @author senyang.zheng
     * @date 2023/12/08
     */
    Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCellAndUserType(Set<String> cellSet,
                                                                               String userType,
                                                                               String apiCode,
                                                                               Object requestDateObj);

    /**
    * 根据cell获取有效的上传数据结合（cell类型）
    * @param cellSet cell集合
    * @param userType
    * @param apiCode
    * @param requestDateObj
    * @param cellType cell类型
    * @return
    */
    Map<String, SyncUserValidityPeriodsBO> getValidityPeriodsByCellAndUserType(Set<String> cellSet,
                                                                               String userType,
                                                                               String apiCode,
                                                                               Object requestDateObj,
                                                                               Integer cellType);

    /**
     * 获取有效期范围
     */
    MarketingDataValidConfigEntity getValidity(String apiCode, String requestDate, Set<String> userType);


    default Map<String, DataValidSimpleUserEntity> transferSimpleValidUser(Map<String, SyncUserValidityPeriodsBO> maps){
        if (CollectionUtils.isEmpty(maps)) {
            return new ConcurrentHashMap<>();
        }
        Map<String, DataValidSimpleUserEntity> res = new HashMap<>();
        maps.entrySet().stream().forEach(t -> {
            SyncUserValidityPeriodsBO value = t.getValue();
            MarketingSyncUserEntity marketingSyncUserEntity = value.getSyncUsers().get(0);
            DataValidSimpleUserEntity dataValidSimpleUserEntity = new DataValidSimpleUserEntity();
            BeanUtils.copyProperties(marketingSyncUserEntity, dataValidSimpleUserEntity);
            String decodeCell = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getCell());
            String decodeName = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getName());
            String decodeIdCard = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getIdCard());
            String gender = "";
            if (ObjectUtil.isNotEmpty(marketingSyncUserEntity.getReserveField1())) {
                JSONObject jsonObject = JSON.parseObject(marketingSyncUserEntity.getReserveField1());
                gender = jsonObject.getString("gender");
            }
            dataValidSimpleUserEntity.setCellExposed(decodeCell);
            dataValidSimpleUserEntity.setCellMd5(DigestUtils.md5DigestAsHex(decodeCell.getBytes()));
            dataValidSimpleUserEntity.setCellSha256(Sha256Util.getSHA256Encrypt(decodeCell));
            dataValidSimpleUserEntity.setNameExposed(decodeName);
            dataValidSimpleUserEntity.setIdCard(decodeIdCard);
            dataValidSimpleUserEntity.setGender(gender);
            PeriodOfValidityBO.Builder builder = value.getBuilders().get(0);
            dataValidSimpleUserEntity.setValidStartDate(new SimpleDateFormat("yyyy-MM-dd").format(builder.builder().getBeginDate()));
            dataValidSimpleUserEntity.setValidEndDate(new SimpleDateFormat("yyyy-MM-dd").format(builder.builder().getEnDate()));
            res.put(t.getKey(), dataValidSimpleUserEntity);
        });
        return res;
    };

    default Map<String, DataValidSimpleUserEntity> transferSimpleValidUserTwo(
            Map<String, Map<String, SyncUserValidityPeriodsBO>> maps){
        if (CollectionUtils.isEmpty(maps)) {
            return new ConcurrentHashMap<>();
        }
        Map<String, DataValidSimpleUserEntity> res = new HashMap<>();
        
        // 遍历外层Map,userType
        for (Map.Entry<String, Map<String, SyncUserValidityPeriodsBO>> userTypeEntry : maps.entrySet()) {
            String userType = userTypeEntry.getKey();
            Map<String, SyncUserValidityPeriodsBO> custNumMap = userTypeEntry.getValue();
            
            if (CollectionUtils.isEmpty(custNumMap)) {
                continue;
            }
            
            // 遍历内层Map,custNum
            for (Map.Entry<String, SyncUserValidityPeriodsBO> custNumEntry : custNumMap.entrySet()) {
                String custNum = custNumEntry.getKey();
                SyncUserValidityPeriodsBO value = custNumEntry.getValue();
                
                if (value == null || CollectionUtils.isEmpty(value.getSyncUsers()) || CollectionUtils.isEmpty(value.getBuilders())) {
                    continue;
                }
                
                MarketingSyncUserEntity marketingSyncUserEntity = value.getSyncUsers().get(0);
                DataValidSimpleUserEntity dataValidSimpleUserEntity = new DataValidSimpleUserEntity();
                BeanUtils.copyProperties(marketingSyncUserEntity, dataValidSimpleUserEntity);
                
                // 解密手机号
                String decodeCell = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getCell());
                String decodeName = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getName());
                String decodeIdCard = BrCipherMaker.getInstance().decode(marketingSyncUserEntity.getIdCard());
                
                // 获取性别信息
                String gender = "";
                if (ObjectUtil.isNotEmpty(marketingSyncUserEntity.getReserveField1())) {
                    JSONObject jsonObject = JSON.parseObject(marketingSyncUserEntity.getReserveField1());
                    gender = jsonObject.getString("gender");
                }
                
                // 设置解密后的数据
                dataValidSimpleUserEntity.setCellExposed(decodeCell);
                dataValidSimpleUserEntity.setCellMd5(DigestUtils.md5DigestAsHex(decodeCell.getBytes()));
                dataValidSimpleUserEntity.setCellSha256(Sha256Util.getSHA256Encrypt(decodeCell));
                dataValidSimpleUserEntity.setNameExposed(decodeName);
                dataValidSimpleUserEntity.setIdCard(decodeIdCard);
                dataValidSimpleUserEntity.setGender(gender);
                
                // 设置有效期信息
                PeriodOfValidityBO.Builder builder = value.getBuilders().get(0);
                dataValidSimpleUserEntity.setValidStartDate(new SimpleDateFormat("yyyy-MM-dd").format(builder.builder().getBeginDate()));
                dataValidSimpleUserEntity.setValidEndDate(new SimpleDateFormat("yyyy-MM-dd").format(builder.builder().getEnDate()));
                
                // userType_custNum
                String compositeKey = userType + custNum;
                res.put(compositeKey, dataValidSimpleUserEntity);
            }
        }
        return res;
    };

}
