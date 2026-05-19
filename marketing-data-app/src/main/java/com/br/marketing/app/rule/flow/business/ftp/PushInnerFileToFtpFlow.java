package com.br.marketing.app.rule.flow.business.ftp;

import com.br.common.log.AlertLog;
import com.br.marketing.app.factory.ConditionFactory;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.domain.extraction.model.entity.config.PushInnerFileToFtpConfig;
import com.br.marketing.infrastructure.db.po.TransferFileTaskPO;
import com.br.marketing.infrastructure.service.ftp.SftpPushInnerFileService;
import com.ice.core.annotation.IceIgnore;
import com.ice.core.context.IceRoam;
import com.ice.core.leaf.roam.BaseLeafRoamFlow;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;

@Data
@Slf4j
public class PushInnerFileToFtpFlow extends BaseLeafRoamFlow {

    @IceIgnore
    private static final String TITLE = "【PushInnerFileToFtpFlow】";
    @IceIgnore
    private static final Integer DEFAULT_DATA_TYPE = 5;

    private String condition;

    @Resource
    @IceIgnore
    private ConditionFactory conditionFactory;

    @Resource
    @IceIgnore
    private SftpPushInnerFileService sftpPushInnerFileService;

    @Override
    public boolean doRoamFlow(IceRoam roam) {
        try {
            log.warn(TITLE + "开始");
            PushInnerFileToFtpConfig config = conditionFactory.applyAndValidate(condition, PushInnerFileToFtpConfig.class);

            // enhanceParams
            if (!enhanceParams(config, roam)) {
                return false;
            }

            String apiCode = (String) roam.get(ContextItemConstants.API_CODE);
            TransferFileTaskPO transferFileTaskPO = (TransferFileTaskPO) roam.get("transferFileTaskPO");

            Integer dataType = resolveDataType(config, roam);
            Result pushResult = sftpPushInnerFileService.insertSftpUploadTask(apiCode, config.getFilePath(),
                    config.getFileName(), dataType,
                    "update b_transfer_file_task set status = 4 where id =" + transferFileTaskPO.getId());
            if(pushResult == null || !pushResult.isSuccess()){
                roam.put(config.getResultName(), "fail");
                return false;
            }

            roam.put(config.getResultName(), "success");
        } catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.DATA_PLATFORM_ERROR.getCode(),
                    TITLE + "节点错误！错误信息：" + e.getMessage()), e);
            return false;
        }
        log.warn(TITLE + "结束");
        return true;
    }

    private Integer resolveDataType(PushInnerFileToFtpConfig config, IceRoam roam) {
        if (config.getDataType() != null) {
            return config.getDataType();
        }

        Object dataTypeFromRoam = roam.get("dataType");
        if (dataTypeFromRoam == null) {
            return DEFAULT_DATA_TYPE;
        }

        try {
            return Integer.valueOf(String.valueOf(dataTypeFromRoam));
        } catch (NumberFormatException e) {
            log.warn(TITLE + "dataType格式不正确，使用默认dataType: {}, dataTypeFromRoam: {}",
                    DEFAULT_DATA_TYPE, dataTypeFromRoam);
            return DEFAULT_DATA_TYPE;
        }
    }

    private boolean enhanceParams(PushInnerFileToFtpConfig config, IceRoam roam) {
        String filePathConfig = config.getFilePath();
        if(StringUtils.isBlank(filePathConfig)){
            if(StringUtils.isEmpty(roam.get("filePath"))){
                log.warn(TITLE + "filePath不能为空");
                return false;
            }
            config.setFilePath(String.valueOf(roam.get("filePath")));
        }else {
            roam.put("filePath", filePathConfig);
        }
        String fileNameConfig = config.getFileName();
        if(StringUtils.isBlank(fileNameConfig)){
            if(StringUtils.isEmpty(roam.get("fileName"))){
                log.warn(TITLE + "fileName不能为空");
                return false;
            }
            config.setFileName(String.valueOf(roam.get("fileName")));
        } else{
            roam.put("fileName", fileNameConfig);
        }
        return true;
    }

}
