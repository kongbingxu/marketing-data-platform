package com.br.marketing.domain.pushexport.repository;

import com.br.marketing.domain.pushexport.model.entity.push.MrpProcessPushData;

/**
 * IPushDataRepository
 */
public interface IPushDataRepository {

    int savePushData(MrpProcessPushData entity);
}
