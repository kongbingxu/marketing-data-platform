package com.br.marketing.infrastructure.service.business.processaction;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import com.br.marketing.infrastructure.db.po.MrpProcessActionPO;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 规则中心流程记录表 服务类
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
public interface IMrpProcessActionService extends IService<MrpProcessActionPO> {

    Result checkMqParam(ActionContext actionContext);

    Result saveAction(ActionContext actionContext);

    boolean save(ActionContext actionContext);

    boolean updateStatus(String traceId, Integer actionStatus);
}
