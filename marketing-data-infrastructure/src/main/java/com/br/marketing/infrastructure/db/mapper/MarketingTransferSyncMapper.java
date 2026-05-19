package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.infrastructure.db.po.MarketingTransferSyncPO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 客户转化数据明细表基表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface MarketingTransferSyncMapper extends BaseMapper<MarketingTransferSyncPO> {


    /**
     * 根据获取分页数据
     *
     * @param transferSyncUser pojo
     * @param startTime        开始时间
     * @param endTime          结束
     * @param rowCount         行数
     * @param offset           步长
     * @return List
     * @author Guo Zeqiang
     * @dateTime 2022/5/27 11:43
     */
    List<MarketingTransferSyncPO> findTransferByApiCodeAndCreateTimePage(
            @Param("transferSyncUser") MarketingTransferSyncPO transferSyncUser
            , @Param("startTime") String startTime
            , @Param("endTime") String endTime
            , @Param("orderByClause") String orderByClause
            , @Param("rowCount") int rowCount
            , @Param("offset") int offset);


    /**
     * 查询
     * @param transferSyncUser transferSyncUser
     * @param startDate startDate
     * @param endDate endDate
     * @param orderByClause orderByClause
     * @param rowCount rowCount
     * @param offset offset
     * @return java.util.List<com.br.marketing.entity.MarketingTransferSyncUser> 查询到的MarketingTransferSyncUser集合
     */
    List<MarketingTransferSyncPO> getTransferByStartAndEndDate(@Param("transferSyncUser") MarketingTransferSyncPO transferSyncUser,
                                                                 @Param("startDate") String startDate,
                                                                 @Param("endDate") String endDate,
                                                                 @Param("orderByClause") String orderByClause,
                                                                 @Param("rowCount") int rowCount,
                                                                 @Param("offset") int offset);

    List<MarketingTransferSyncPO> getTransferByCustNumOrderDatatikv_(@Param("tCid") String tcId, @Param("custNums") List<String> custNums);

    /**
     *
     * @author guangxiu.li
     * @date 2024/9/19 17:48
     * @param transferSyncUser
     * @return java.util.List<com.br.marketing.entity.MarketingTransferSyncUser>
     */
    List<MarketingTransferUserEntity> getTransferBySyncUserAndTime(
            @Param("transferSyncUser") MarketingTransferUserEntity transferSyncUser
            , @Param("startDate") String startDate
            , @Param("endDate") String endDate
            , @Param("expression") String expression
            , @Param("custNumList") List<String> custNumList);

}
