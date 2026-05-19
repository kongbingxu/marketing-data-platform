package com.br.marketing.infrastructure.service.email.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.br.common.util.StringUtils;
import com.br.marketing.infrastructure.db.mapper.MarketingEmailTaskMapper;
import com.br.marketing.infrastructure.db.mapper.MarketingEmailTaskRecordMapper;
import com.br.marketing.infrastructure.db.po.MarketingEmailTaskPO;
import com.br.marketing.infrastructure.db.po.MarketingEmailTaskRecordPO;
import com.br.marketing.infrastructure.service.email.EmailTaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 * @ClassName EmailTaskServiceImpl
 * @Author hang.zhou
 * @Date 2025/12/9
 */
@Service
@Slf4j
public class EmailTaskServiceImpl implements EmailTaskService {

    private static final String TITLE = "【ReportEmailService】";

    @Resource
    private MarketingEmailTaskMapper marketingEmailTaskMapper;

    @Resource
    private MarketingEmailTaskRecordMapper marketingEmailTaskRecordMapper;

    /**
     * 获取邮件任务列表
     */
    public List<MarketingEmailTaskPO> getEmailTasks() {
        String currentTime = LocalTime.now().toString();
        LambdaQueryWrapper<MarketingEmailTaskPO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.le(MarketingEmailTaskPO::getScheduleTime, currentTime)
                .eq(MarketingEmailTaskPO::getIsDel, 1);
        return marketingEmailTaskMapper.selectList(queryWrapper);
    }

    /**
     * 获取邮件发送记录
     */
    public MarketingEmailTaskRecordPO getRecord(Long emailTaskId, String sendDate) {
        if (emailTaskId == null || StringUtils.isEmpty(sendDate)) {
            return null;
        }

        LambdaQueryWrapper<MarketingEmailTaskRecordPO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MarketingEmailTaskRecordPO::getEmailTaskId, emailTaskId)
                .eq(MarketingEmailTaskRecordPO::getSendDate, sendDate);

        List<MarketingEmailTaskRecordPO> recordList = marketingEmailTaskRecordMapper.selectList(queryWrapper);

        if (CollectionUtils.isEmpty(recordList)) {
            return null;
        }

        if (recordList.size() > 1) {
            log.error("{}emailTaskId: {}, sendDate:{} 当前执行日志有{}条记录！",
                    TITLE, emailTaskId, sendDate, recordList.size());
        }

        return recordList.get(0);
    }

    /**
     * 保存邮件发送记录
     */
    public MarketingEmailTaskRecordPO saveRecord(Long emailTaskId, String sendDate) {
        MarketingEmailTaskRecordPO record = new MarketingEmailTaskRecordPO();
        record.setEmailTaskId(emailTaskId);
        record.setSendStatus(0);
        record.setSendDate(sendDate);
        record.setCreateTime(new Date());
        record.setUpdateTime(new Date());

        marketingEmailTaskRecordMapper.insert(record);

        return record;
    }

    /**
     * 更新记录状态
     */
    public void updateRecordStatus(Long recordId, Integer sendStatus) {
        if (recordId == null) {
            log.warn("{}记录ID为空，无法更新状态", TITLE);
            return;
        }

        LambdaUpdateWrapper<MarketingEmailTaskRecordPO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(MarketingEmailTaskRecordPO::getId, recordId);

        MarketingEmailTaskRecordPO updatePO = new MarketingEmailTaskRecordPO();
        updatePO.setSendStatus(sendStatus);
        updatePO.setUpdateTime(new Date());

        marketingEmailTaskRecordMapper.update(updatePO, wrapper);
        log.debug("{}更新记录状态: recordId={}, status={}",
                TITLE, recordId, sendStatus);
    }

}
