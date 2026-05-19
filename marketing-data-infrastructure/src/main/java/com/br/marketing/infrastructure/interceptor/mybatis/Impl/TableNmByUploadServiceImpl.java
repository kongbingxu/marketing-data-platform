package com.br.marketing.infrastructure.interceptor.mybatis.Impl;

import com.br.marketing.infrastructure.enums.TableNmSplitPrefixEnum;
import com.br.marketing.infrastructure.context.DynamicTableNmContext;
import com.br.marketing.infrastructure.interceptor.mybatis.ITableNmDynamicService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
public class TableNmByUploadServiceImpl implements ITableNmDynamicService {

    @Override
    public TableNmSplitPrefixEnum getTableNmSuffixEnum() {
        return TableNmSplitPrefixEnum.UPLOAD_SYNC;
    }

    @Override
    public String getDynamicTableNm() {
        if(ObjectUtils.isEmpty(DynamicTableNmContext.getRequestData())){
            return null;
        }
        return TableNmSplitPrefixEnum.UPLOAD_SYNC.getTableNm().concat("_").concat(DynamicTableNmContext.getRequestData().getApiCode());
    }
}
