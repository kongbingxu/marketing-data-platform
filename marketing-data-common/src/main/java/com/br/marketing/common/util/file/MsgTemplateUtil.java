package com.br.marketing.common.util.file;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@Slf4j
public class MsgTemplateUtil {

    public static String transfer(String filePath) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            StringBuffer buffer = new StringBuffer();
            String line;
            while ((line = reader.readLine()) != null) {
                String appendLine = line;
                buffer.append(appendLine).append("\n");
            }
            String scriptContent = buffer.toString();
            String jsonString = JSONObject.toJSONString(scriptContent);
            log.warn(jsonString);
            reader.close();
            return scriptContent;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static void main(String[] args) {
        String transfer = transfer("E:\\temp\\template.txt");
        log.warn(transfer);
    }
}