package com.br.marketing.scheduler.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.br.marketing.infrastructure.db.mapper.ReportTaskMapper;
import com.br.marketing.infrastructure.db.po.ReportTaskPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

@Service
@Slf4j
public class ReportTaskManager {

    private final static String TITLE = "【ReportTaskManager】";

    @Resource
    private ReportTaskMapper reportTaskMapper;

    public ReportTaskPO findTask(Long reportTaskId) {
        LambdaQueryWrapper<ReportTaskPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(ReportTaskPO::getId, reportTaskId)
                .eq(ReportTaskPO::getIsDel, 1);
        ReportTaskPO reportTaskPO = reportTaskMapper.selectOne(wrapper);
        return reportTaskPO;
    }

    public void updateStatus(Long id, Integer actionStatus) {
        LambdaUpdateWrapper<ReportTaskPO> wrapper = new LambdaUpdateWrapper<ReportTaskPO>()
                .eq(ReportTaskPO::getId, id);
        ReportTaskPO updatePO = new ReportTaskPO();
        updatePO.setStatus(actionStatus);
        updatePO.setUpdateTime(new Date());
        reportTaskMapper.update(updatePO, wrapper);
    }
}
