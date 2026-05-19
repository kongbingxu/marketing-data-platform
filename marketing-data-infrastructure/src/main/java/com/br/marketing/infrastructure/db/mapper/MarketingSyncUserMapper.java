package com.br.marketing.infrastructure.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.infrastructure.db.po.MarketingCustomizeDataValidConfigPO;
import com.br.marketing.infrastructure.db.po.MarketingSyncUserPO;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingDataValidConfigEntity;
import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

@Mapper
public interface MarketingSyncUserMapper extends BaseMapper<MarketingSyncUserPO> {

    /**
     * 根据案件编号+有效期配置获取上传数据
     *
     * @param apiCode    apiCode
     * @param configList 有效配置
     * @param custNumSet custNum集合
     * @return {@link List }<{@link MarketingSyncUserPO }>
     * @author senyang.zheng
     * @date 2023/10/07
     */
    List<MarketingSyncUserEntity> getSyncUserByCustNumAndAppletDateList(@Param("apiCode") String apiCode,
                                                                  @Param("configList") List<MarketingDataValidConfigEntity> configList,
                                                                  @Param("custNumSet") Set<String> custNumSet);

    /**
     * 根据手机号+有效期配置获取上传数据
     *
     * @param apiCode    apiCode
     * @param configList 有效配置
     * @param cellSet    cell集合
     * @return {@link List }<{@link MarketingSyncUserPO }>
     * @author senyang.zheng
     * @date 2023/12/08
     */
    List<MarketingSyncUserEntity> getSyncUserByCellAndAppletDateList(@Param("apiCode") String apiCode,
                                                               @Param("configList") List<MarketingDataValidConfigEntity> configList,
                                                               @Param("cellSet") Set<String> cellSet);

    List<MarketingSyncUserEntity> getSyncUserByCellAndAppletDateListByMd5(@Param("apiCode") String apiCode,
    @Param("configList") List<MarketingDataValidConfigEntity> configList,
    @Param("cellSet") Set<String> cellSet);

    List<MarketingSyncUserEntity> getSyncUserByCellAndAppletDateListBySha(@Param("apiCode") String apiCode,
    @Param("configList") List<MarketingDataValidConfigEntity> configList,
    @Param("cellSet") Set<String> cellSet);
    /**
     * 根据案件编号+定制化 有效期配置获取上传数据
     *
     * @param apiCode    api代码
     * @param configList 有效期配置
     * @param custNumSet custNum集合
     * @return {@link List }<{@link MarketingSyncUserPO }>
     * @author senyang.zheng
     * @date 2024/01/13
     */
    List<MarketingSyncUserEntity> getSyncUserByCustNumAndTaskIdsList(@Param("apiCode") String apiCode,
                                                                     @Param("configList") List<MarketingCustomizeDataValidConfigPO> configList,
                                                                     @Param("custNumSet") Set<String> custNumSet);


    /**
     * 根据客户编号修改上传详情表数据为剔除状态
     *
     * @param apiCode
     * @param uIds
     * @return
     */
    int updateSyncUserCaseEffective(@Param("apiCode") String apiCode, @Param("uIds") Set<String> uIds);

    /**
     * 根据 custNum 找最新的一条cell
     * @param apiCode:
     * @param custNumSet:
     * return String
     * @author guangxiu.li
     * @date 2025/1/8
     */
    List<MarketingSyncUserEntity> getCellLatestByCustNum(@Param("apiCode") String apiCode, @Param("custNumSet") Set<String> custNumSet);

    List<MarketingSyncUserEntity> getCellLatestByCell(@Param("apiCode") String apiCode, @Param("cellSet") Set<String> cellSet);

    List<MarketingSyncUserEntity> getCellLatestByCellMd5(@Param("apiCode") String apiCode, @Param("cellMd5Set") Set<String> cellMd5Set);

    List<MarketingSyncUserEntity> getCellLatestByCellSha(@Param("apiCode") String apiCode, @Param("cellShaSet") Set<String> cellShaSet);
}
