package com.br.marketing.infrastructure.dingding.service;

import com.br.common.log.AlertLog;
import com.br.marketing.common.enums.AlarmSendCodeEnum;
import com.br.marketing.infrastructure.dingding.msgtype.DingDingMarkdownMessage;
import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Description DingDingAlertService
 * @Author lixiang
 * @Date 2024-07-10
 */
@Service
@Slf4j
public class DingDingAlertService {

    private static final String TITLE = "【DingDingAlertService】";

    @Value("${otherConfig.proxy.isProxy}")
    private Boolean isProxy;

    @Resource
    private MrpCommonConfig mrpCommonConfig;

    @Resource
    private DingDingRobotHookService dingDingRobotHookService;

    public void sendAlert(String title, String text){
        try {
            String accessToken = mrpCommonConfig.getMrpDingDingAccessToken();
            String secret = mrpCommonConfig.getMrpDingDingSecret();
            sendAlert(title, text, accessToken, secret);
            log.warn(TITLE+"\n"
                    + "title: " + title+"\n"
                    + "text: \n"
                    + text);
        }catch (Exception e) {
            log.warn(AlertLog.buildWarnMessage(AlarmSendCodeEnum.ERROR_UNKNOWN.getCode(), e.getMessage()));
        }
    }

    public void sendAlert(String title, String text, String accessToken, String secret){
        // DingDingAlert
        DingDingMarkdownMessage.Markdown markdown = new DingDingMarkdownMessage.Markdown();
        markdown.setTitle(title);
        markdown.setText(text);
        DingDingMarkdownMessage dingDingMarkdownMessage = new DingDingMarkdownMessage();
        dingDingMarkdownMessage.setMarkdown(markdown);

        dingDingRobotHookService.sendMessageGroup(accessToken, secret, dingDingMarkdownMessage, isProxy);
    }
}
