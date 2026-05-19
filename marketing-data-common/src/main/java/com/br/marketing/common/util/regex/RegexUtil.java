package com.br.marketing.common.util.regex;

import com.br.marketing.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
public class RegexUtil {

    public static String regexFromWord(String word){
        StringBuilder builder = new StringBuilder();
        if(StringUtils.isBlank(word)){
            return "";
        }
        builder.append("\\b");
        char[] chars = word.toCharArray();
        for(char c : chars){
            String upperCase = String.valueOf(c).toUpperCase();
            String lowerCase = String.valueOf(c).toLowerCase();
            builder.append("["+upperCase+lowerCase+"]");
        }
        builder.append("\\b");
        return builder.toString();
    }

    public static Matcher matchWord(String input, String word){
        String regex = regexFromWord(word);

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        return matcher;
    }
}