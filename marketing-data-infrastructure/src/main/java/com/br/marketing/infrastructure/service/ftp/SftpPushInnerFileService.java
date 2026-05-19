package com.br.marketing.infrastructure.service.ftp;

import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.PushInnerFileToFtpConfig;
import com.br.marketing.infrastructure.db.mapper.FileSyncTaskMapper;
import com.br.marketing.infrastructure.db.po.FileSyncTaskPO;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

@Service
@Slf4j
public class SftpPushInnerFileService {

    private static final String TITLE = "【SftpPushInnerFileService】";

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private FileSyncTaskMapper fileSyncTaskMapper;

    public Result pushInnerSftp(PushInnerFileToFtpConfig pushInnerFileToFtpConfig){
        Result result = new Result().failure();
        Map<String, String> mrpInnerSftpConfig = mrpCommonConfig.getMrpInnerSftpConfig();
        String sftpHost = mrpInnerSftpConfig.get("sftpHost");
        Integer sftpPort = Integer.parseInt(mrpInnerSftpConfig.get("sftpPort"));
        String sftpUser = mrpInnerSftpConfig.get("sftpUser");
        String sftpPwd = mrpInnerSftpConfig.get("sftpPwd");

        SftpClient sftpClient = new SftpClient(sftpHost,sftpPort,sftpUser,sftpPwd);
        try {
            sftpClient.connect();
            String filePath = pushInnerFileToFtpConfig.getFilePath();
            String fileName = pushInnerFileToFtpConfig.getFileName();
            String fileFullPath = filePath.concat(fileName);
            String targetPath = pushInnerFileToFtpConfig.getTargetPath();

            String ftpUploadPathPrefix = mrpCommonConfig.getMrpExtraDataToFileFtpUploadPathPrefix();
            String uploadPath = ftpUploadPathPrefix.concat(targetPath);
            String actionDateFormat = LocalDate.now().toString().replace("-", "");
            uploadPath = uploadPath.replace("yyyyMMdd", actionDateFormat);
            String successFileFullPath = fileFullPath.concat(".success");
            String successFileName = fileName.concat(".success");

            File successFile = new File(successFileFullPath);
            if(!successFile.exists()){
                successFile.createNewFile();
            }

            boolean b = sftpClient.uploadFile(uploadPath, fileName, fileFullPath);
            if(!b){
                log.error(TITLE+"上传文件异常 文件id：{}", fileFullPath);
                return result;
            }
            boolean b1 = sftpClient.uploadFile(uploadPath, successFileName, successFileFullPath);
            if(!b1){
                log.error(TITLE+"上传success文件有问题 文件id：{}", successFileFullPath);
                return result;
            }
        } catch (Exception e) {
            log.error(TITLE+"推送转化文件到内部sftp错误", e);
            return result;
        }finally {
            try {
                sftpClient.disconnect();
            } catch (Exception e) {
                try {
                    sftpClient.disconnect();
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        log.warn(TITLE+"上传文件成功");
        return result.success();
    }


    public Result insertSftpUploadTask(String apiCode, String localPath, String fileName,
                                       Integer dataType, String postSqlProcess) {
        Result result = new Result().failure();
        try {
            FileSyncTaskPO task = new FileSyncTaskPO();
            task.setApiCode(apiCode);
            task.setLocalPath(localPath);
            task.setFileName(fileName);
            task.setDataType(dataType);
            task.setPostSqlProcess(postSqlProcess);
            task.setStatus(0); // 默认状态：0-待上传
            task.setCreateTime(LocalDateTime.now());
            // 插入记录
            int insertResult = fileSyncTaskMapper.insert(task);
            if (insertResult > 0) {
                log.warn("成功插入SFTP上传任务，ID: {}, apiCode: {}, fileName: {}",
                        task.getId(), apiCode, fileName);
                return result.success();
            } else {
                log.error("插入SFTP上传任务失败，apiCode: {}, fileName: {}", apiCode, fileName);
                return result;
            }

        } catch (Exception e) {
            log.error("插入SFTP上传任务异常，apiCode: {}, fileName: {}, error: {}",
                    apiCode, fileName, e.getMessage(), e);
            return result;
        }
    }





}
