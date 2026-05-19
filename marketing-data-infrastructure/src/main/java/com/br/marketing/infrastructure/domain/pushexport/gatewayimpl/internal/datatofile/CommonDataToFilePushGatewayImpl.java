package com.br.marketing.infrastructure.domain.pushexport.gatewayimpl.internal.datatofile;

import cn.hutool.core.util.ObjectUtil;
import com.br.marketing.common.constants.context.RomaContextConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.extraction.model.entity.config.DataExtraFileConfig;
import com.br.marketing.domain.extraction.model.entity.config.DynaRangeDataExtraFileConfig;
import com.br.marketing.domain.pushexport.gateway.AbstractFilePushGateway;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Description commonDataToFilePushGateway
 * @Author
 * @CreateTime 2024-08-22
 */
@Service("commonDataToFilePushGateway")
@Slf4j
public class CommonDataToFilePushGatewayImpl extends AbstractFilePushGateway<Map<String, Object>, Map<String, Object>> {

    private static final String TITLE = "【CommonExtraDataToFileFlow】";

    @Override
    public Result mappingPush(List<Map<String, Object>> pushInDataList, PushMappingRule pushMappingRule) throws Exception {
//        Result mappingResult = pushDataMappingFactory.mappingPushData((PushInData) pushInData, pushMappingRule);
//        if(mappingResult == null || !mappingResult.getCode().equals(ResultCode.SUCCESS) || mappingResult.getData()==null){
//            return new Result().setCode(ResultCode.FAIL.getValue());
//        }
//        return mappingResult;
        return new Result().success().setDate(pushInDataList);
    }

    @Override
    public Result push(List<Map<String, Object>> pushOutDataList, PushContext pushContext) throws Exception {
        Result result = new Result().failure();
        AtomicLong totalSize = new AtomicLong(0);
        try {
            if(CollectionUtils.isEmpty(pushOutDataList)) {
                return result;
            }
            Writer fileWriter = (Writer) pushContext.get(RomaContextConstants.FILE_WRITER);
            Object configObj = pushContext.get(RomaContextConstants.DATA_EXTRA_FILE_CONFIG);
            List<Map<String, String>> tableHeaderList;
            
            if (configObj instanceof DynaRangeDataExtraFileConfig) {
                DynaRangeDataExtraFileConfig dynaRangeConfig = (DynaRangeDataExtraFileConfig) configObj;
                tableHeaderList = dynaRangeConfig.getTableHeader();
            } else if (configObj instanceof DataExtraFileConfig) {
                DataExtraFileConfig dataExtraFileConfig = (DataExtraFileConfig) configObj;
                tableHeaderList = dataExtraFileConfig.getTableHeader();
            } else {
                log.error(TITLE + "不支持的配置类型: " + (configObj != null ? configObj.getClass().getName() : "null"));
                return result;
            }

            //
            for (Map<String, Object> data : pushOutDataList) {
                StringBuilder buf = new StringBuilder();
                for(Map<String, String> tableHeaderMap:  tableHeaderList) {
                    Set<String> keySet = tableHeaderMap.keySet();
                    for(String key : keySet){
                        String dataKey = tableHeaderMap.get(key);
                        String dataValue = processDateValue(data.get(dataKey));
                        buf.append(dataValue);
                    }
                    buf.append(",");
                }
                String str = buf.toString();
                str = str.substring(0, str.length()-1)+"\r\n";
                fileWriter.append(str);
                totalSize.incrementAndGet();
            }
        } catch (Exception e) {
            log.error(TITLE+"数据写入文件错误！");
            return result;
        }
        return new Result().success().setDate(totalSize.longValue());
    }

    @Override
    public Result beforeCall(List<Map<String, Object>> pushInData) throws Exception {
        return new Result().success();
    }

    @Override
    public Result afterCall(List<Map<String, Object>> pushInData, List<Map<String, Object>> pushOutData, Result pushResult) {
        return new Result().success();
    }


    public static String processDateValue(Object dateValue) {
        if (ObjectUtil.isEmpty(dateValue)) {
            return "";
        }
        String valueString = dateValue.toString();
        String regex = "^(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}):\\d{3}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(valueString);

        if (matcher.matches()) {
            return matcher.group(1);
        }

        return valueString;
    }
}
