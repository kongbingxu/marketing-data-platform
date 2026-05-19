package com.br.marketing.infrastructure.service.email;

import com.br.marketing.infrastructure.db.po.MarketingEmailTaskPO;
import com.br.marketing.infrastructure.db.po.MarketingEmailTaskRecordPO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmailTaskService {

    List<MarketingEmailTaskPO> getEmailTasks();

    MarketingEmailTaskRecordPO getRecord(Long emailTaskId, String sendDate);

    MarketingEmailTaskRecordPO saveRecord(Long emailTaskId, String sendDate);

    void updateRecordStatus(Long recordId, Integer sendStatus);

}
