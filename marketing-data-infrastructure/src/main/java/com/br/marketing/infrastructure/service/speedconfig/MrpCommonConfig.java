package com.br.marketing.infrastructure.service.speedconfig;

import com.br.speed.client.common.annotations.SpeedFile;
import lombok.Data;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
@SpeedFile(filename = "mrpcommon.properties", topic = "marketing")
@Data
public class MrpCommonConfig {

    /**
     * 规则中心nexus服务
     */

    /**
     * 规则中心nexus服务-消费开关配置
     */
    private Map<String, String> mrpConsumerSwitch;

    /**
     * 规则中心nexus服务-消费香味记录
     */
    private Map<String, String> mrpConsumerAction;

    /**
     * 规则中心nexus服务-消费香味记录
     */
    private Map<String, String> mrpConsumerDelay;


    /**
     * 规则中心scheduler服务
     */

    /**
     * 规则中心scheduler服务-报表统计Job-开关，1-开，0-关
     */
    private String mrpReportStatisticJobSwitch;

    /**
     * 规则中心scheduler服务-报表统计Job-参数
     */
    private List<Map<String, String>> mrpReportStatisticJobParams;

    /**
     * 规则中心scheduler服务-报表统计Job-报表类型
     */
    private List<Integer> mrpReportStatisticReportType;


    /**
     * 规则中心scheduler服务-报表统计-实时Job-开关，1-开，0-关
     */
    private String mrpReportStatisticRealTimeJobSwitch;

    /**
     * 规则中心scheduler服务-报表统计-实时Job-参数
     */
    private List<Map<String, String>> mrpReportStatisticRealTimeJobParams;

    /**
     * 规则中心scheduler服务-报表统计-实时Job-报表类型
     */
    private List<Integer> mrpReportStatisticRealTimeReportType;


    /**
     * 规则中心scheduler服务-文件提取Job-开关，1-开，0-关
     */
    private String mrpExtraDataToFileJobSwitch;

    /**
     * 规则中心scheduler服务-文件提取Job-参数
     */
    private List<Map<String, String>> mrpExtraDataToFileJobParams;

    /**
     * 规则中心scheduler服务-文件提取Job-Ftp上传路径前缀
     */
    private String mrpExtraDataToFileFtpUploadPathPrefix;

    /**
     * 规则中心scheduler服务-文件提取Job-服务器路径前缀
     */
    private String mrpExtraDataToFileLocalPathPrefix;


    /**
     * 规则中心-发送钉钉消息-AccessToken
     */
    private String mrpDingDingAccessToken = "a733e2b7a37ff94b833faaf2ee3506d4cde19129ba5fe6a378974b6e9776ef34";

    /**
     * 规则中心-发送钉钉消息-Secret
     */
    private String mrpDingDingSecret = "SEC9f0c544ef245b4886138fde6dbe87827245fe14caaf8ff498b51e0b92f7cffe7";


    /**
     * 规则中心-sftp地址配置
     */
    private Map<String, String> mrpInnerSftpConfig;

    /**
     * schedulerEngine的上线开关
     */
    private Boolean schedulerEngineJobOnlineSwitch;

    /**
     * 模拟daas单条人工接口
     */
    private Boolean mockRealDassSingle;

    /**
     * 模拟外呼转化接口
     */
    private Boolean mockRobotAiTransfer;

    /**
     * 模拟智能客服黑名单推送（true 时不调 HTTP，返回失败，配合 {@code @Retryable} 验证立即/落库重试）
     */
    private Boolean mockRobotAiBlackListPush;

    /**
     * 众安经营分析报表场景集合
     */
    private List<String> mrpReportZhongAnReportType;

    /**
     * 规则中心scheduler服务-文件导出Job-开关，1-开，0-关
     */
    private String mrpDataExportJobSwitch;

    /**
     * nfs路径
     */
    private String nfsPath;

    /**
     * 规则中心scheduler服务-邮件发送Job参数
     */
    private String mrpEmailSendJobParams;

}

