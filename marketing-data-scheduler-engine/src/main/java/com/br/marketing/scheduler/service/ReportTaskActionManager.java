package com.br.marketing.scheduler.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.br.marketing.infrastructure.db.mapper.ReportTaskActionMapper;
import com.br.marketing.infrastructure.db.po.ReportTaskActionPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class ReportTaskActionManager {

    private final static String TITLE = "【ReportTaskActionManager】";

    @Resource
    private ReportTaskActionMapper reportTaskActionMapper;

    public ReportTaskActionPO saveAction(Long reportTaskId, String actionDate) {
        ReportTaskActionPO action = new ReportTaskActionPO();
        action.setReportTaskId(reportTaskId);
        action.setActionStatus(1);
        action.setActionDate(actionDate);
        action.setCreateTime(new Date());
        action.setUpdateTime(new Date());
        reportTaskActionMapper.insert(action);
        return action;
    }

    public ReportTaskActionPO getAction(Long reportTaskId, String actionDate) {
        LambdaQueryWrapper<ReportTaskActionPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(ReportTaskActionPO::getReportTaskId, reportTaskId)
                .eq(ReportTaskActionPO::getActionDate, actionDate)
                .eq(ReportTaskActionPO::getDeleteFlag, 0)
                .orderByDesc(ReportTaskActionPO::getCreateTime);

        List<ReportTaskActionPO> actionList = reportTaskActionMapper.selectList(wrapper);
        if(CollectionUtils.isEmpty(actionList)){
            return null;
        }
        if(actionList.size()>1){
            log.error(TITLE+"请检查reportTaskId: {}, actionDate:{} 当前执行日志有{}条记录！", reportTaskId, actionDate, actionList.size());
        }
        return actionList.get(0);
    }

    public void updateActionStatus(Long id, Integer actionStatus) {
        LambdaUpdateWrapper<ReportTaskActionPO> wrapper = new LambdaUpdateWrapper<ReportTaskActionPO>()
                .eq(ReportTaskActionPO::getId, id);
        ReportTaskActionPO updatePO = new ReportTaskActionPO();
        updatePO.setActionStatus(actionStatus);
        updatePO.setUpdateTime(new Date());
        reportTaskActionMapper.update(updatePO, wrapper);
    }
}
