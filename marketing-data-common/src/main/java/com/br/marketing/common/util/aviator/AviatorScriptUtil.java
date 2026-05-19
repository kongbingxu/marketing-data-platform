package com.br.marketing.common.util.aviator;

import com.alibaba.fastjson.JSONObject;
import com.googlecode.aviator.AviatorEvaluator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AviatorScriptUtil {

    public static String fileToContent(String filePath) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            StringBuffer buffer = new StringBuffer();
            String line;
            while ((line = reader.readLine()) != null) {
                String appendLine = line;
                buffer.append(appendLine).append("\n");
            }
            String scriptContent = buffer.toString();
            System.out.println("scriptContent: \n" + scriptContent);
            String scriptJson = JSONObject.toJSONString(scriptContent);
            System.out.println("scriptJson: \n" + scriptJson);
            reader.close();
            return scriptContent;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String compressToLine(String filePath) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            StringBuffer buffer = new StringBuffer();
            String line;
            while ((line = reader.readLine()) != null) {
                String appendLine;
                if(line.contains("\t")){
                    appendLine = line.replace("\t", "");
                }else {
                    appendLine = line;
                }
                buffer.append(appendLine).append("\n");
            }
            String scriptContent = buffer.toString();
            String jsonString = JSONObject.toJSONString(scriptContent);
            System.out.println(jsonString);
            reader.close();
            return scriptContent;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static boolean validate(String scriptString){
        AviatorEvaluator.validate(scriptString);
        return true;
    }

    public static String debug(String scriptString){
        String[] scriptList = scriptString.split("\\n");
        StringBuffer buf = new StringBuffer();
        for(int i=0; i< scriptList.length-1; i++){
            String line = scriptList[i];
            String enhanceLine = line.replace("'", "*");
            enhanceLine = enhanceLine.replace("\"", "*");
            String appendLine = line.concat("\nprintln('line: "+(i+1)+": "+enhanceLine+"');\n");
            buf.append(appendLine);
        }
        buf.append(scriptList[scriptList.length-1]);
        return buf.toString();
    }

    public static void main(String[] args) {
        String fileToContent = fileToContent("E:\\temp\\TestScript.txt");
        String compressToLine = compressToLine("E:\\temp\\TestScript.txt");
        boolean validateFileToContent = validate(fileToContent);
        boolean validateCompressToLine = validate(compressToLine);
        System.out.println(validateFileToContent);
        System.out.println(validateCompressToLine);
    }
}