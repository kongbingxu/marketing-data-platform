package com.br.marketing.infrastructure.service.ftp;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.domain.extraction.model.entity.config.PushInnerFileToFtpConfig;
import com.br.marketing.infrastructure.db.mapper.SyncLogMapper;
import com.br.marketing.infrastructure.db.po.SyncLogPO;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class SynFileService {

    private static final String TITLE = "【SynFileService】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private SyncLogMapper syncLogMapper;

    public void deleteSynLog(String apiCode, PushInnerFileToFtpConfig pushInnerFileToFtpConfig) {
        Map<String, String> mrpInnerSftpConfig = mrpCommonConfig.getMrpInnerSftpConfig();
        String sftpHost = mrpInnerSftpConfig.get("sftpHost");

        String fileName = pushInnerFileToFtpConfig.getFileName();
        String successFileName = fileName.concat(".success");
        String targetPath = pushInnerFileToFtpConfig.getTargetPath();
        String ftpUploadPathPrefix = mrpCommonConfig.getMrpExtraDataToFileFtpUploadPathPrefix();
        String uploadPath = ftpUploadPathPrefix.concat(targetPath);
        String actionDateFormat = LocalDate.now().toString().replace("-", "");
        uploadPath = uploadPath.replace("yyyyMMdd", actionDateFormat);

        String srcPath = sftpHost.concat(":").concat(uploadPath);
        log.warn(TITLE + "srcPath: {}", srcPath);

        LambdaQueryWrapper<SyncLogPO> queryWrapper = new LambdaQueryWrapper();
        queryWrapper.eq(SyncLogPO::getApiCode, apiCode)
                .eq(SyncLogPO::getSrcPath, srcPath)
                .eq(SyncLogPO::getFileName, fileName);
        List<SyncLogPO> syncLogList = syncLogMapper.selectList(queryWrapper);
        if(CollectionUtils.isEmpty(syncLogList)){
            return;
        }

        LambdaQueryWrapper<SyncLogPO> deleteWrapper = new LambdaQueryWrapper();
        deleteWrapper.eq(SyncLogPO::getApiCode, apiCode)
                .eq(SyncLogPO::getSrcPath, srcPath)
                .in(SyncLogPO::getFileName, fileName, successFileName);
        syncLogMapper.delete(deleteWrapper);
    }
}
