package com.br.marketing.infrastructure.service.business.processaction.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.rulescene.model.entity.ActionContext;
import com.br.marketing.infrastructure.db.po.MrpProcessActionPO;
import com.br.marketing.infrastructure.db.mapper.MrpProcessActionMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.br.marketing.infrastructure.service.business.processaction.IMrpProcessActionService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 规则中心流程记录表 服务实现类
 * </p>
 *
 * @author LiXiang
 * @since 2024-07-08
 */
@Service
public class MrpProcessActionServiceImpl extends ServiceImpl<MrpProcessActionMapper, MrpProcessActionPO> implements IMrpProcessActionService {

    @Override
    public Result checkMqParam(ActionContext actionContext) {
        Result result = new Result().failure();
        String scene = actionContext.getScene();
        if(StringUtils.isEmpty(scene)){
            return result;
        }
        String content = actionContext.getContent();
        if(StringUtils.isEmpty(content)){
            return result;
        }
        return result.success();
    }

    @Override
    public Result saveAction(ActionContext actionContext) {
        Result result = new Result().failure();
        Result checkResult = checkMqParam(actionContext);
        if(checkResult == null || !checkResult.isSuccess()){
            return checkResult;
        }
        boolean save = save(actionContext);
        if(!save){
            return result;
        }
        return result.success();
    }

    @Override
    public boolean save(ActionContext actionContext) {
        MrpProcessActionPO processActionPO = new MrpProcessActionPO();
        processActionPO.setTraceId(actionContext.getTraceId());
        processActionPO.setSourceCode(actionContext.getSourceCode());
        processActionPO.setStrategyClassify(actionContext.getStrategyCode());
        processActionPO.setScene(actionContext.getScene());
        processActionPO.setContent(actionContext.getContent());
        processActionPO.setActionStatus(1);
        processActionPO.setRequestTime(actionContext.getRequestTime());
        boolean res = this.save(processActionPO);
        return res;
    }

    @Override
    public boolean updateStatus(String traceId, Integer actionStatus) {
        LambdaUpdateWrapper<MrpProcessActionPO> wrapper = new LambdaUpdateWrapper<MrpProcessActionPO>()
                .eq(MrpProcessActionPO::getTraceId, traceId);
        MrpProcessActionPO updatePO = new MrpProcessActionPO();
        updatePO.setActionStatus(actionStatus);
        boolean res = this.update(updatePO, wrapper);
        return res;
    }
}
