package com.br.marketing.datanexus;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.infrastructure.db.po.MrpScriptPO;
import com.br.marketing.infrastructure.service.aviator.AviatorScriptConverter;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import javax.annotation.Resource;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
@Slf4j
public class AviatorScriptUpload {

    @Resource
    private AviatorScriptConverter aviatorScriptConverter;

    @Test
    public void upload() throws ParamsCheckException {
        String filePath = "E:\\temp\\TestScript.txt";
        MrpScriptPO mrpScript = aviatorScriptConverter.saveScriptToDb(filePath, "自动化规则_你我贷(3710170)_转化数据_inversionStatus");
        log.warn(JSONObject.toJSONString(mrpScript));
    }

    public static void main(String[] args) {
        String str = "use java.util.*;\nuse java.math.BigDecimal;\nuse cn.hutool.core.util.NumberUtil;\nuse java.math.RoundingMode;\nuse org.springframework.util.CollectionUtils;\n\n##最终结果集\nlet list = seq.list();\nprintln(\"开始脚本：: \"+actualOutboundNumResultList);\n##循环组装每一天数据\nfor i in range(0,count(actualOutboundNumResultList)){\n\nlet userType = 0;\nlet actual_outbound_num = 0;\nlet throughput_num = 0;\nlet duration_total = 0;\nlet sms_triggers_num = 0;\nlet sms_suc_send_num = 0;\n\nlet dateMap = reportDateList[0];\nlet coefficient = seq.get(coefficientList[0],'coefficient');\n\nprintln(\"进入判断\");\nif(!CollectionUtils.isEmpty(actualOutboundNumResultList[i])){\nprintln(\"actualOutboundNumResultList1111: \"+actualOutboundNumResultList[i]);\nuserType = seq.get(actualOutboundNumResultList[i],'userType');\nactual_outbound_num = seq.get(actualOutboundNumResultList[i],'actual_outbound_num');\n}\n\nif(!CollectionUtils.isEmpty(throughputNumResultList[i])){\nprintln(\"throughputNumResultList1111: \"+throughputNumResultList[i]);\nthroughput_num = seq.get(throughputNumResultList[i],'throughput_num');\n}\n\nif(!CollectionUtils.isEmpty(durationTotalResultList[i])){\nprintln(\"durationTotalResultList1111: \"+durationTotalResultList[i]);\nduration_total = seq.get(durationTotalResultList[i],'duration_total');\n}\n\nif(!CollectionUtils.isEmpty(smsTriggersNumResultList[i])){\nprintln(\"smsTriggersNumResultList1111: \"+smsTriggersNumResultList[i]);\nsms_triggers_num = seq.get(smsTriggersNumResultList[i],'sms_triggers_num');\n}\n\nif(!CollectionUtils.isEmpty(smsSucSendNumResultList[i])){\nprintln(\"smsSucSendNumResultList1111: \"+smsSucSendNumResultList[i]);\nsms_suc_send_num = seq.get(smsSucSendNumResultList[i],'sms_suc_send_num');\n}\n\nprintln(\"actual_outbound_num: \"+actual_outbound_num);\nprintln(\"throughput_num: \"+throughput_num);\nprintln(\"duration_total: \"+duration_total);\nprintln(\"sms_triggers_num: \"+sms_triggers_num);\nprintln(\"sms_suc_send_num: \"+sms_suc_send_num);\n\nlet continuity_ratio = 0;\nlet sms_trigger_ratio = 0;\nlet sms_suc_send_ratio = 0;\nlet cost = 0;\n##接通率:接通量/实际外呼量\nif(actual_outbound_num>0){\n    continuity_ratio = NumberUtil.div(throughput_num, actual_outbound_num, 6, RoundingMode.FLOOR);\n}\nprintln(\"actual_outbound_num: \"+actual_outbound_num);\n##接通短信触发率:短信触发量/接通量\nif(throughput_num>0){\n    sms_trigger_ratio = NumberUtil.div(sms_triggers_num, throughput_num, 6, RoundingMode.FLOOR);\n}\nprintln(\"throughput_num: \"+throughput_num);\n##短信成功发送率:短信成功发送量/短信触发量\nif(sms_triggers_num>0){\n    sms_suc_send_ratio = NumberUtil.div(sms_suc_send_num, sms_triggers_num, 6, RoundingMode.FLOOR);\n}\nprintln(\"sms_triggers_num: \"+sms_triggers_num);\n##成本:累计通话时长*X\nprintln(\"coefficient: \"+coefficient);\nif(actual_outbound_num>0){\nlet duration_totalStr = str(duration_total);\nprintln(\"duration_totalStr: \"+duration_totalStr);\nlet decimalcoefficientStr = str(coefficient);\nprintln(\"decimalcoefficientStr: \"+decimalcoefficientStr);\ncost = NumberUtil.mul(new BigDecimal(duration_totalStr), new BigDecimal(decimalcoefficientStr));\n}\nprintln(\"cost: \"+cost);\n\nlet result = seq.map(\n'report_date',dateMap.report_date,\n'user_type',userType,\n'actual_outbound_num',actual_outbound_num,\n'throughput_num',throughput_num,\n'duration_total',duration_total,\n'sms_triggers_num',sms_triggers_num,\n'sms_suc_send_num',sms_suc_send_num,\n'continuity_ratio',continuity_ratio,\n'sms_trigger_ratio',sms_trigger_ratio,\n'sms_suc_send_ratio',sms_suc_send_ratio,\n'cost',cost,\n'create_time',dateMap.now,\n'update_time',dateMap.now\n);\nprintln(\"result: \"+result);\nseq.add(list,result);\nprintln(\"list: \"+list);\n}\nlet resMap = seq.map(\"insertDataList\",list);\nprintln(\"resMap: \"+resMap);\nreturn resMap;\n";
        log.warn(str);
    }

}
