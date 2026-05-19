package com.br.marketing.domain.validdate.repository;

import com.br.marketing.domain.validdate.model.entity.DataValidEntity;

import java.util.List;

public interface IDataValidRepository {

    /**
     * 根据当前日期获取该apiCode有效的有效期配置
     * @param apiCode
     * @return
     */
    List<DataValidEntity> getDataValidToday(String apiCode);
}
