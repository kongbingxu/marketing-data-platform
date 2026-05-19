package com.br.marketing.datanexus;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.util.aviator.AviatorScriptUtil;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.googlecode.aviator.AviatorEvaluator;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
@Slf4j
public class TestAviatorScript {

    @Test
    public void testScript01(){
        Map<String, Object> env = new HashMap<>();

        List sourceList = new ArrayList();

        MarketingTransferUserEntity entity1= new MarketingTransferUserEntity();
        entity1.setIfLogin("1");
        entity1.setLoginTime("2024-08-13 19:00:00");
        sourceList.add(entity1);

        MarketingTransferUserEntity entity2= new MarketingTransferUserEntity();
        entity2.setIfLogin("1");
        entity2.setLoginTime("2024-08-13 19:00:00");
        sourceList.add(entity2);



        List mapList = new ArrayList();

        Map<String, Object> map1= new HashMap<>();
        map1.put("k1", "v1");
        map1.put("k2", "v2");
        mapList.add(map1);

        Map<String, Object> map2= new HashMap<>();
        map2.put("k1", "v1");
        map2.put("k3", "v3");
        mapList.add(map2);

        env.put("sourceList", sourceList);
        env.put("mapList", mapList);

        String script= "use java.util.*;\n" +
                "\n" +
                "for map in mapList {\n" +
                "  println(m);\n" +
                "  for m in map {\n" +
                "    println(m.key + m.value);\n" +
                "  }\n" +
                "}\n" +
                "return sourceList[0];";
        Object execute = AviatorEvaluator.execute(script, env);


    }

    @Test
    public static void testScript02(){
        Map<String, Object> env = new HashMap<>();
        List mapList = new ArrayList();

        Map<String, Object> map1= new HashMap<>();
        map1.put("k1", "v1");
        map1.put("k2", "v2");
        mapList.add(map1);

        Map<String, Object> map2= new HashMap<>();
        map2.put("k1", "v1");
        map2.put("k3", "v3");
        mapList.add(map2);

        env.put("mapList", mapList);

        String script= "use java.util.*;\n" +
                "\n" +
                "for map in mapList {\n" +
                "  println(m);\n" +
                "  for m in map {\n" +
                "    println(m.key + ' ' + m.value);\n" +
                "  }\n" +
                "}\n" +
                "return mapList;";
        List<Map<String, Object>> execute = (List<Map<String, Object>>) AviatorEvaluator.execute(script, env);

        env.put("dataList", mapList);
        String script2= "use java.util.*;\n for dataMap in dataList {\n  for e in dataMap {\n    println(e.key + ' ' + e.value);\n  }\n}\nlet resMap = seq.map(\"insertDataList\",dataList);\nreturn resMap;";
        Map<String, Object> execute2 = (Map<String, Object>) AviatorEvaluator.execute(script2, env);

    }

    @Test
    public static void testScript03(){
        Map<String, Object> env = new HashMap<>();
        List mapList = new ArrayList();

        Map<String, Object> map1= new HashMap<>();
        map1.put("k1", "v1");
        map1.put("k2", "v2");
        mapList.add(map1);

        Map<String, Object> map2= new HashMap<>();
        map2.put("k1", "v1");
        map2.put("k3", "v3");
        mapList.add(map2);

        env.put("mapList", mapList);

        String script= "use java.util.*;\n" +
                "\n" +
                "for map in mapList {\n" +
                "  println(m);\n" +
                "  for m in map {\n" +
                "    println(m.key + ' ' + m.value);\n" +
                "  }\n" +
                "}\n" +
                "return mapList;";
        List<Map<String, Object>> execute = (List<Map<String, Object>>) AviatorEvaluator.execute(script, env);

        env.put("dataList", mapList);
        String script2= "use java.util.*;\n for dataMap in dataList {\n  for e in dataMap {\n    println(e.key + ' ' + e.value);\n  }\n}\nlet resMap = seq.map(\"insertDataList\",dataList);\nreturn resMap;";
        Map<String, Object> execute2 = (Map<String, Object>) AviatorEvaluator.execute(script2, env);

    }


    @Test
    public static void testScript04(){
        Map<String, Object> env = new HashMap<>();

        List dataList = new ArrayList();

        Map<String, Object> map1= new HashMap<>();
        map1.put("cus_num", "108");
        map1.put("request_time", "2024-09-05");
        dataList.add(map1);

        env.put("dataList", dataList);

        String transfer = AviatorScriptUtil.compressToLine("E:\\temp\\TestScript.txt");
        // String debug = AviatorScriptUtil.debug(transfer);
        Map<String, Object> executeMap = (Map<String, Object>) AviatorEvaluator.execute(transfer, env);
        String jo = JSONObject.toJSONString(executeMap);
        System.out.println(jo);
    }

    @Test
    public static void testScript05() {
        Map<String, Object> env = new HashMap<>();

        List<Map<String, Object>> dataList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            if (i == 2) {
                dataList.add(null);
                continue;
            }
            Map<String, Object> map1 = new HashMap<>();
            map1.put("k1", "v1");
            map1.put("k2", "v2");
            dataList.add(map1);
        }

        env.put("dataList", dataList);

        String transfer = AviatorScriptUtil.fileToContent("E:\\temp\\TestScript.txt");
        System.out.println("execute script: ");
        AviatorEvaluator.execute(transfer, env);
    }

    @Test
    public static void testScript06(){
        Map<String, Object> env = new HashMap<>();
        List mapList = new ArrayList();

        Map<String, Object> map1= new HashMap<>();
        map1.put("k1", "v1");
        map1.put("k2", "v2");
        mapList.add(map1);

        Map<String, Object> map2= new HashMap<>();
        map2.put("k1", "v1");
        map2.put("k3", "v3");
        mapList.add(map2);

        env.put("mapList", mapList);

        String script= "mapList[0]['k1']";
        String execute = (String)AviatorEvaluator.execute(script, env);
        log.warn(execute);
    }

    public static void main(String[] args) {
        testScript06();
    }

}
