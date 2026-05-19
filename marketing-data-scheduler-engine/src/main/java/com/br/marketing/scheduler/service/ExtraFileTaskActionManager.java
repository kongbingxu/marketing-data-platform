package com.br.marketing.scheduler.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.br.marketing.infrastructure.db.mapper.ExtraFileTaskActionMapper;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskActionPO;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskPO;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class ExtraFileTaskActionManager {

    private final static String TITLE = "【ExtraFileTaskActionManager】";

    @Resource
    private ExtraFileTaskActionMapper extraFileTaskActionMapper;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    public ExtraFileTaskActionPO saveAction(ExtraFileTaskPO extraFileTaskPO, String actionDate) {
        ExtraFileTaskActionPO action = new ExtraFileTaskActionPO();
        action.setTaskId(extraFileTaskPO.getId());
        action.setApiCode(extraFileTaskPO.getApiCode());
        action.setFileType(extraFileTaskPO.getFileType());

        String actionDateFormat = actionDate.replace("-", "");

        String fileNameFormat = extraFileTaskPO.getFileNameFormat();
        String fileName = fileNameFormat.replace("yyyyMMdd", actionDateFormat);
        action.setFileName(fileName);

        String localPathPrefix = mrpCommonConfig.getMrpExtraDataToFileLocalPathPrefix();
        String filePathFormat = extraFileTaskPO.getFilePathFormat();
        String filePath = localPathPrefix.concat(filePathFormat.replace("yyyyMMdd", actionDateFormat));
        action.setFilePath(filePath);

        action.setActionDate(actionDate);
        action.setActionStatus(1);
        action.setCreateTime(new Date());
        action.setUpdateTime(new Date());
        extraFileTaskActionMapper.insert(action);
        return action;
    }

    public ExtraFileTaskActionPO getAction(Long taskId, String actionDate) {
        LambdaQueryWrapper<ExtraFileTaskActionPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(ExtraFileTaskActionPO::getTaskId, taskId)
                .eq(ExtraFileTaskActionPO::getActionDate, actionDate)
                .eq(ExtraFileTaskActionPO::getDeleteFlag, 0)
                .orderByDesc(ExtraFileTaskActionPO::getCreateTime);

        List<ExtraFileTaskActionPO> actionList = extraFileTaskActionMapper.selectList(wrapper);
        if(CollectionUtils.isEmpty(actionList)){
            return null;
        }
        if(actionList.size()>1){
            log.error(TITLE+"请检查taskId: {}, actionDate:{} 当前执行日志有{}条记录！", taskId, actionDate, actionList.size());
        }
        return actionList.get(0);
    }

    public void updateActionStatus(Long id, Integer actionStatus) {
        LambdaUpdateWrapper<ExtraFileTaskActionPO> wrapper = new LambdaUpdateWrapper<ExtraFileTaskActionPO>()
                .eq(ExtraFileTaskActionPO::getId, id);
        ExtraFileTaskActionPO updatePO = new ExtraFileTaskActionPO();
        updatePO.setActionStatus(actionStatus);
        updatePO.setUpdateTime(new Date());
        extraFileTaskActionMapper.update(updatePO, wrapper);
    }
}
