package com.br.marketing.infrastructure.dingding.template;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description DingDingContentTemplate
 * @Author lixiang
 * @Date 2024-07-10
 */
@Service
@Slf4j
public class DingDingContentTemplate {

    public static String getTemplateByName(String templateName){
        switch (templateName){
            case "template01":
                return template01;
            case "template02":
                return template02;
            case "template03":
                return template03;
            case "template04":
                return template04;
            case "template05":
                return template05;
            default:
                return template01;
        }
    }

    private static String template01 =""
            +"##### 【MRP 量级统计】\n"
            +"######  统计项： \n"
            +"${statisticData}"
            +"";

    private static String template02 =""
            +"##### 【MRP-MESSAGE】\n"
            +"${content}";

    private static String template03 =""
            +"##### 【MRP-文件上传】\n"
            +"> ###### **文件名：${fileName}**\n"
            +"> ###### **上传文件结果: ${content}**";

    private static String template04 =""
            +"##### 【MRP-文件提取】\n"
            +"> ###### **apiCode: ${apiCode}**\n"
            +"> ###### **提取日期: ${actionDate}**\n"
            +"> ###### **文件名: ${fileName}**\n"
            +"> ###### **文件提取量级: ${content}**";

    private static String template05 ="" +
            "##### <font color = #0099ff>【${title}】</font>\n" +
            "> ###### **<font color = #cc99ff>开始啦</font>**"
            +"##### <font color = red>【${title}】</font>\n"
            +"${content}"
            ;
}
