package com.br.marketing.app.rule.flow.business.call;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.app.service.mqfactadapt.constanst.AutoRuleConstants;
import com.br.marketing.app.service.mqfactadapt.entity.MqFactAdapt;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.call.model.entity.CallDetailsEntity;
import com.br.marketing.domain.call.repository.ICallDetailsRepository;
import com.br.marketing.infrastructure.db.bo.CallRecordBO;
import com.br.marketing.infrastructure.db.bo.CallRecordDetailBO;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @ClassName CallDetailsFlow
 * @Description 通话明细查询
 * @Author kongbx
 * @Date 2024/5/14 19:28
 */
@Data
@Slf4j
@EqualsAndHashCode(callSuper = true)
public class CallDetailsFlow extends BaseLeafRoamFlow {

    @Resource
    @IceIgnore
    private ICallDetailsRepository callDetailsRepository;

    private String condition;

    @Override
    protected boolean doRoamFlow(IceRoam roam) {
        MqFactAdapt mqFactAdapt = (MqFactAdapt) roam.get(AutoRuleConstants.AUTO_RULE_ORIGIN);
        CallDetailsEntity callRecord = callDetailsRepository.getCallDetailsById(mqFactAdapt.getId());
        if (callRecord == null) {
            return false;
        }

        CallRecordBO bo = new CallRecordBO();
        CallRecordDetailBO callRecordDetailBO = new CallRecordDetailBO();
        BeanUtils.copyProperties(callRecord, bo);
        BeanUtils.copyProperties(callRecord, callRecordDetailBO);
        bo.setDetail(callRecordDetailBO);
        try {
            Map map = (Map) JSONObject.parse(bo.getDetail().getUserProperties());
            if (StringUtils.isNotEmpty(map) && StringUtils.isNotEmpty(map.get("groupType"))) {
                String groupType = map.get("groupType").toString().trim();
                bo.setUserType(groupType);
            }
        } catch (Exception ignored) {

        }
//        if (mqFact.getIsDelay() != null && mqFact.getIsDelay() == 1) {
//            bo.setDataSource(1);
//        } else {
//            bo.setDataSource(0);
//        }
        bo.setDataSource(1);
        roam.put(ContextItemConstants.API_CODE, bo.getApiCode());
        roam.put(AutoRuleConstants.AUTO_RULE_ORIGIN, mqFactAdapt);
        roam.put(ContextItemConstants.CALL_RECORD, callRecord);
        roam.put(ContextItemConstants.CALL_RECORD_BO, bo);
        List<CallRecordBO> callRecordBoList = new ArrayList<>();
        callRecordBoList.add(bo);
        roam.put(ContextItemConstants.CALL_RECORD_BO_List, callRecordBoList);
        return true;
    }

}
