package com.br.marketing.infrastructure.service.business.report.assembler;

import com.br.marketing.common.constants.context.ReportHolderConstants;
import com.br.marketing.common.util.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * CustomerPlaceHolderAssembler
 * @author LiXiang
 * @since 2024-09-14
 */
@Service
public class CustomerPlaceHolderAssembler {

    public List<String> assemble(List<String> sqlList, Map<String, Object> context) {
        List<String> resList = new ArrayList<>();
        // customPlaceHolderList
        List<Map<String, Object>> customPlaceHolderList = (List<Map<String, Object>>) context.get(ReportHolderConstants.CUSTOM_PLACE_HOLDER);
        if (CollectionUtils.isEmpty(customPlaceHolderList)) {
            resList.addAll(sqlList);
            return resList;
        }
        // traverse customPlaceHolderList
        List assembleSqlList = new ArrayList();
        assembleSqlList.addAll(sqlList);
        for (Map<String, Object> customPlaceHolderMap : customPlaceHolderList) {
            String holderKey = (String) customPlaceHolderMap.get("holderKey");
            List<String> holderValueList = (List<String>) customPlaceHolderMap.get("holderValueList");
            assembleSqlList = assemble(assembleSqlList, holderKey, holderValueList);
        }
        resList.addAll(assembleSqlList);
        return resList;
    }

    public List<String> assemble(List<String> sqlList, String holderKey, List<String> holderValueList) {
        List<String> resList = new ArrayList<>();
        // holderKey
        if(StringUtils.isBlank(holderKey)){
            resList.addAll(sqlList);
            return resList;
        }
        // holderValueList
        if (CollectionUtils.isEmpty(holderValueList)) {
            resList.addAll(sqlList);
            return resList;
        }
        // fill value
        for (String sql : sqlList) {
            if(!sql.contains("${" + holderKey + "}")){
                resList.add(sql);
                continue;
            }
            for (String holderValue : holderValueList) {
                String sqlLevel1 = sql.replace("${" + holderKey + "}", holderValue);
                resList.add(sqlLevel1);
            }
        }
        return resList;
    }
}

