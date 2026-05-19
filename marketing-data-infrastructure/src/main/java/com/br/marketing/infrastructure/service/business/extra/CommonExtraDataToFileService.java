package com.br.marketing.infrastructure.service.business.extra;

import com.br.marketing.infrastructure.db.mapper.TransferFileTaskMapper;
import com.br.marketing.infrastructure.db.po.DataExportTaskPO;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskActionPO;
import com.br.marketing.infrastructure.db.po.TransferFileTaskPO;
import com.br.marketing.infrastructure.enums.DataSourceEnum;
import com.br.marketing.infrastructure.enums.FileTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Service
@Slf4j
public class CommonExtraDataToFileService {

    private static final String TITLE = "【CommonExtraDataToFileService】";

    @Resource
    private TransferFileTaskMapper transferFileTaskMapper;


    public TransferFileTaskPO addTransferFileTask(ExtraFileTaskActionPO extraFileTaskActionPO, Long dataExtraFileTotal){
        TransferFileTaskPO po = new TransferFileTaskPO();
        po.setApiCode(extraFileTaskActionPO.getApiCode());
        po.setFileType(extraFileTaskActionPO.getFileType());
        po.setBatchNumber("");
        po.setFileName(extraFileTaskActionPO.getFileName());
        po.setFilePath(extraFileTaskActionPO.getFilePath());
        po.setStatus(2);
        po.setTaskNumber(dataExtraFileTotal.intValue());
        String actionDate = extraFileTaskActionPO.getActionDate();
        po.setStartDate(actionDate.replace("-", ""));
        po.setContextId(0L);
        po.setCreateTime(new Date());
        Long mrpExtraTaskId = extraFileTaskActionPO.getTaskId();
        po.setExtend("{\"mrpExtraTaskId\":\""+mrpExtraTaskId+"\"}");
        po.setFileChildDir("");
        transferFileTaskMapper.insert(po);
        return po;
    }

    public TransferFileTaskPO saveTransferFileTask(DataExportTaskPO extraFileTaskActionPO,
                                                   Long dataExtraFileTotal, String dataSource, String apiCode,
                                                   String filePath){
        TransferFileTaskPO po = new TransferFileTaskPO();
        po.setApiCode(apiCode);
        if (DataSourceEnum.MARKETING_LINK.getSourceCode().equals(dataSource)) {
            po.setFileType(FileTypeEnum.SHORK_LINK_DATA.getValue());
        } else {
            po.setFileType(FileTypeEnum.CAR_DATA.getValue());
        }
        po.setBatchNumber("");
        po.setFileName(extraFileTaskActionPO.getFileNameTemplate());

        po.setFilePath(filePath);
        po.setStatus(2);
        po.setTaskNumber(dataExtraFileTotal.intValue());
        // 创建格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // 转换为字符串
        String actionDate = extraFileTaskActionPO.getCreateTime().format(formatter);
        po.setStartDate(actionDate.replace("-", ""));
        po.setContextId(0L);
        po.setCreateTime(new Date());
        Long mrpExtraTaskId = extraFileTaskActionPO.getId();
        po.setExtend("{\"mrpExtraTaskId\":\""+mrpExtraTaskId+"\"}");
        po.setFileChildDir("");
        transferFileTaskMapper.insert(po);
        return po;
    }
}
