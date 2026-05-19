package com.br.marketing.scheduler;

import com.br.marketing.common.util.regex.RegexUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataSchedulerEngineMain.class)
@Slf4j
public class TestRegex {

    public static void main(String[] args){
        test05();
    }

    public static void test01() {
        String input = "select Select select SelEct Select selECT select SELECT";
        String regex = "\\b[Ss][Ee][Ll][Ee][Cc][Tt]\\b";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            System.out.println("Matched substring: " + matcher.group());
            System.out.println("Start index: " + matcher.start());
            System.out.println("End index: " + matcher.end());
        }
    }

    public static void test02() {
        String[] words = {"Word", "word", "WORD", "wOrD", "WORd", "woRd"};

        for (String word : words) {
            if (word.matches("\\b[Ww][Oo][Rr][Dd]\\b")) {
                System.out.println(word + " matches.");
            } else {
                System.out.println(word + " does not match.");
            }
        }
    }

    public static void test03(){
        String text = "The rain in Spain stays mainly in the plain.";
        String regex = "ain";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            System.out.println("Matched substring: " + matcher.group());
            System.out.println("Start index: " + matcher.start());
            System.out.println("End index: " + matcher.end());
        }
    }

    public static void test04(){
        String input = "select Select select SelEct Select selECT select SELECT";
        Matcher matcher = RegexUtil.matchWord(input, "select");

        while (matcher.find()) {
            System.out.println("Matched substring: " + matcher.group());
            System.out.println("Start index: " + matcher.start());
            System.out.println("End index: " + matcher.end());
        }
    }

    public static void test05(){
        String text = "select a from b select c from";
        Matcher matcher = RegexUtil.matchWord(text, "select");

        while (matcher.find()) {
//            System.out.println("group: " + matcher.group());
            System.out.println("start: " + matcher.start());
            System.out.println("end: " + matcher.end());

//            System.out.println("group 0: " + matcher.group(0));
            System.out.println("start 0: " + matcher.start(0));
            System.out.println("end 0: " + matcher.end(0));

//            System.out.println("group 0: " + matcher.group(1));
//            System.out.println("start 1: " + matcher.start(1));
//            System.out.println("end 1: " + matcher.end(1));
        }
    }

}
