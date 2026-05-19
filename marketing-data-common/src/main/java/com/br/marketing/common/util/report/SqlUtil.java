package com.br.marketing.common.util.report;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@Slf4j
public class SqlUtil {

    public static String compress(String filePath) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            StringBuffer buffer = new StringBuffer();
            String line;
            while ((line = reader.readLine()) != null) {
                String appendLine = line;
                if(appendLine.contains("\t")){
                    appendLine = appendLine.replace("\t", " ");
                }
                if(appendLine.contains("\n")){
                    appendLine = appendLine.replace("\n", " ");
                }
                buffer.append(appendLine).append(" ");
            }
            String content = buffer.toString();
            content = content.replaceAll("\\s+", " ");
            String jsonString = JSONObject.toJSONString(content);
            log.warn(jsonString);
            reader.close();
            return content;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String compressMulti(String filePath) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            StringBuffer buffer = new StringBuffer();
            String line;
            buffer.append("\"");
            while ((line = reader.readLine()) != null) {
                String appendLine = line;
                if(appendLine.contains("\t")){
                    appendLine = appendLine.replace("\t", " ");
                }
                if(appendLine.contains("\n")){
                    appendLine = appendLine.replace("\n", " ");
                }
                if(appendLine.contains(";")){
                    String[] split = appendLine.split(";");
                    if(split.length>0){
                        buffer.append(split[0]);
                    }
                    buffer.append("\",\n\"");
                    continue;
                }
                buffer.append(appendLine).append(" ");
            }
            String content = buffer.toString();
            content = content.replaceAll("\\s+", " ");
            String jsonString = JSONObject.toJSONString(content);
            log.warn(jsonString);
            reader.close();
            return content;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }


    public static void main(String[] args) {
        String compress = compressMulti("E:\\temp\\sqlScript.txt");
        log.warn(compress);
    }
}