package com.br.marketing.domain.marketingsyncuser.model.aggregate;

import com.br.marketing.domain.marketingsyncuser.model.entity.MarketingSyncUserEntity;
import com.br.marketing.domain.validdate.model.entity.DataValidEntity;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 客户上传数据明细表基表
 * </p>
 *
 * @author WJM
 * @since 2024-02-20
 */

@Data
public class MarketingSyncUserByValidEntity extends MarketingSyncUserEntity {

    private List<DataValidEntity> dataValidEntityList;
}
